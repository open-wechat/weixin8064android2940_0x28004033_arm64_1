package qz0;

import android.content.Intent;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes7.dex */
public final /* synthetic */ class b2$$d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340976d;

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = BindMobilePolicyUI.D;
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) BindMobilePolicyUI.class);
        intent.addFlags(67108864);
        intent.putExtra("key_upload_scene", 9);
        intent.putExtra("key_wording_cfg", this.f340976d);
        MMWizardActivity.O6(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
        rz0.d1.f350911i = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMobilePolicyUI", "realStartBindPhoneGuidanceUI", null);
    }
}
