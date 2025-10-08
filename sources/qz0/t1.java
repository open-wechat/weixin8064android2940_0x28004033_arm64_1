package qz0;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactVerifyUI;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes7.dex */
public class t1 implements sz0.k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f341135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BindMContactUI f341136b;

    public t1(BindMContactUI bindMContactUI, String str) {
        this.f341136b = bindMContactUI;
        this.f341135a = str;
    }

    @Override // sz0.k1
    public void a(int i16, Bundle bundle) {
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactUI", "next to BindMContactVerifyUI for bind mobile", null);
            BindMContactUI bindMContactUI = this.f341136b;
            Intent intent = new Intent(bindMContactUI, (Class<?>) BindMContactVerifyUI.class);
            intent.putExtra("policy_ticket", bundle.getString("policyTicket", ""));
            intent.putExtra("bindmcontact_mobile", this.f341135a);
            intent.putExtra("KEnterFromBanner", bindMContactUI.f68766s);
            intent.putExtra("bind_scene", bindMContactUI.f68768u);
            intent.addFlags(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
            intent.putExtra("back_to_status", bindMContactUI.f68767t);
            MMWizardActivity.O6(bindMContactUI, intent);
            bindMContactUI.finish();
        }
    }
}
