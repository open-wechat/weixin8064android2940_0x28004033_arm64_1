package qz0;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactStatusUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactVerifyUI;
import com.tencent.mm.ui.MMWizardActivity;
import dl.wz;

/* loaded from: classes7.dex */
public class l1 implements sz0.k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f341064a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341065b;

    public l1(BindMContactIntroUI bindMContactIntroUI, String str) {
        this.f341065b = bindMContactIntroUI;
        this.f341064a = str;
    }

    @Override // sz0.k1
    public void a(int i16, Bundle bundle) {
        BindMContactIntroUI bindMContactIntroUI = this.f341065b;
        if (i16 != 2) {
            if (i16 == 1) {
                Intent intent = new Intent(bindMContactIntroUI, (Class<?>) BindMContactVerifyUI.class);
                intent.putExtra("bindmcontact_mobile", this.f341064a);
                intent.putExtra("bind_scene", bindMContactIntroUI.f68748v);
                intent.putExtra("KEnterFromBanner", bindMContactIntroUI.f68746t);
                MMWizardActivity.O6(bindMContactIntroUI, intent);
                return;
            }
            return;
        }
        if (bindMContactIntroUI.f68748v != 1) {
            MMWizardActivity.O6(bindMContactIntroUI, new Intent(bindMContactIntroUI, (Class<?>) BindMContactStatusUI.class).putExtra("bind_scene", bindMContactIntroUI.f68748v));
            if (bindMContactIntroUI.f68746t) {
                if (bindMContactIntroUI.f68748v == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 3, 3);
                    return;
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 1, 2);
                    return;
                }
            }
            return;
        }
        if (!((nt0.w1.p() & 16384) != 0)) {
            UpdateLocalVerifySwitchEvent updateLocalVerifySwitchEvent = new UpdateLocalVerifySwitchEvent();
            wz wzVar = updateLocalVerifySwitchEvent.f52259g;
            wzVar.f214512a = true;
            wzVar.f214513b = true;
            updateLocalVerifySwitchEvent.e();
        }
        bindMContactIntroUI.M6();
        Intent intent2 = new Intent();
        intent2.addFlags(67108864);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
        oq4.l.j(bindMContactIntroUI, "account", ".security.ui.MySafeDeviceListUI", intent2, null);
    }
}
