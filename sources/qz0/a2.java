package qz0;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactStatusUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dl.wz;
import nt0.l8;
import nt0.wb;

/* loaded from: classes7.dex */
public class a2 implements sz0.k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindMContactVerifyUI f340965a;

    public a2(BindMContactVerifyUI bindMContactVerifyUI) {
        this.f340965a = bindMContactVerifyUI;
    }

    @Override // sz0.k1
    public void a(int i16, Bundle bundle) {
        boolean z16;
        BindMContactVerifyUI bindMContactVerifyUI = this.f340965a;
        if (i16 != 2) {
            if (i16 == 3) {
                bindMContactVerifyUI.f68779r = bundle.getString("setpwd_ticket");
                return;
            }
            return;
        }
        int i17 = bindMContactVerifyUI.f68777p;
        if (i17 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "to startMySafedeviceListUI", null);
            if (!((nt0.w1.p() & 16384) != 0)) {
                UpdateLocalVerifySwitchEvent updateLocalVerifySwitchEvent = new UpdateLocalVerifySwitchEvent();
                wz wzVar = updateLocalVerifySwitchEvent.f52259g;
                wzVar.f214512a = true;
                wzVar.f214513b = true;
                updateLocalVerifySwitchEvent.e();
            }
            bindMContactVerifyUI.N6(1);
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
            oq4.l.j(bindMContactVerifyUI, "account", ".security.ui.MySafeDeviceListUI", intent, null);
            return;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "to RegByMobileSetPwdUI for reset pwd", null);
                bindMContactVerifyUI.finish();
                Intent intent2 = new Intent();
                intent2.addFlags(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
                intent2.addFlags(603979776);
                intent2.putExtra("setpwd_ticket_type", 4);
                intent2.putExtra("setpwd_ticket", bundle.getString("setpwd_ticket", ""));
                oq4.l.j(bindMContactVerifyUI, "account", ".ui.RegByMobileSetPwdUI", intent2, null);
                return;
            }
            if (i17 == 5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "to finish  finishWizard for get phone number", null);
                bindMContactVerifyUI.N6(-1);
                return;
            }
            if (bindMContactVerifyUI.f68774m) {
                if (i17 == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 3, 3);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 1, 2);
                }
            }
            if (bindMContactVerifyUI.f68777p == 0 && bundle.getBoolean("restart_wechat", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "restart after bind mobile!", null);
                tw4.e1.F(bindMContactVerifyUI, bindMContactVerifyUI.getString(R.string.f46795ax0), bindMContactVerifyUI.getString(R.string.f46545yv), false, new z1(this));
                return;
            }
            Intent intent3 = new Intent(bindMContactVerifyUI, (Class<?>) BindMContactStatusUI.class);
            if (rz0.d1.f350911i == 1) {
                int i18 = BindMContactStatusUI.f68750m;
                intent3.putExtra("intent_back_launcherui", true);
            }
            if (bindMContactVerifyUI.f68775n) {
                intent3.putExtra("WizardRootClass", BindMContactIntroUI.class.getCanonicalName());
            }
            MMWizardActivity.O6(bindMContactVerifyUI, intent3);
            bindMContactVerifyUI.finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "to BindMContactStatusUI for change mobile", null);
        if (qy1.d.g().i("clicfg_update_login_mobile_number_flag", 1, true, true) == 1 && rg0.j1.b().n()) {
            String str = (String) rg0.j1.u().d().l(2, null);
            l8 l8Var = l8.f314322c;
            String strA = l8Var.a("login_user_name", "");
            String strA2 = l8Var.a("last_login_bind_mobile", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "updateMobile userId:%s lastLoginUserName:%s lastLoginBindMobile:%s", str, strA, strA2);
            boolean zStartsWith = strA.startsWith("+");
            boolean z17 = !x8.K0(strA2);
            boolean z18 = zStartsWith && z17 && strA.contains(strA2);
            if (z18) {
                String str2 = bindMContactVerifyUI.f68771g;
                com.tencent.mm.sdk.platformtools.g5 g5Var = new com.tencent.mm.sdk.platformtools.g5();
                String strReplace = str2.replace("+", "");
                String strC = com.tencent.mm.sdk.platformtools.g5.c(strReplace);
                if (strC != null) {
                    strReplace = strReplace.substring(strC.length());
                }
                String strF = g5Var.f(strC, strReplace);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "try to update last login mobile mobile:%s formatMobile:%s", bindMContactVerifyUI.f68771g, strF);
                l8Var.d("last_login_bind_mobile", strF);
                l8Var.d("login_user_name", bindMContactVerifyUI.f68771g);
                wb wbVar = wb.f314525c;
                if (wbVar.f314527a.contains(str)) {
                    wbVar.i(str, "last_login_bind_mobile", strF);
                    wbVar.i(str, "login_user_name", bindMContactVerifyUI.f68771g);
                }
                rg0.j1.u().d().w(6, strF);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LAST_LOGIN_USERNAME_STRING, bindMContactVerifyUI.f68771g);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "login not by mobile isUseMobileLogin:%s isBindMobile:%s isLoginWithBindMobile:%s", Boolean.valueOf(zStartsWith), Boolean.valueOf(z17), Boolean.valueOf(z18));
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (bundle.getBoolean("restart_wechat", z16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMContactVerifyUI", "restart after change mobile!", null);
            tw4.e1.F(bindMContactVerifyUI, bindMContactVerifyUI.getString(R.string.f46795ax0), bindMContactVerifyUI.getString(R.string.f46545yv), z16, new y1(this));
        } else {
            tw4.e1.U(bindMContactVerifyUI, bindMContactVerifyUI.getString(R.string.f46412v5), R.string.afx, null);
            MMWizardActivity.O6(bindMContactVerifyUI, new Intent(bindMContactVerifyUI, (Class<?>) BindMContactStatusUI.class));
        }
    }
}
