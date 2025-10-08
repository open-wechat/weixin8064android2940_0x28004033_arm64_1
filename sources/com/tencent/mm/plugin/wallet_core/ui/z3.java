package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import dl.rn;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenFingerPrintAuthEvent f170787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170788e;

    public z3(WalletCheckPwdUI walletCheckPwdUI, OpenFingerPrintAuthEvent openFingerPrintAuthEvent) {
        this.f170788e = walletCheckPwdUI;
        this.f170787d = openFingerPrintAuthEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "hy: FingerPrintAuthEvent callback", null);
        rn rnVar = this.f170787d.f51944h;
        if (rnVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "hy: FingerPrintAuthEvent callback, result == null", null);
            return;
        }
        int i16 = rnVar.f213998a;
        WalletCheckPwdUI walletCheckPwdUI = this.f170788e;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "hy: payInfo soterAuthReq: %s", rnVar.f214002e);
            walletCheckPwdUI.f169949g.setVisibility(8);
            String string = rnVar.f214002e;
            walletCheckPwdUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "do check pwd by fp", null);
            try {
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.put("soter_type", "1");
                string = jSONObject.toString();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Micromsg.WalletCheckPwdUI", e16, "", new Object[0]);
            }
            walletCheckPwdUI.doSceneProgress(new jf4.y(walletCheckPwdUI.f169956q, 1, string), true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15021, 2);
            i14.n.f(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletCheckPwdUI", "hy: FingerPrintAuthEvent callback, encrypted_pay_info & encrypted_rsa_sign is empty, idetify fail!", null);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i17 = iCurrentTimeMillis - walletCheckPwdUI.f169960u;
        if (i17 > 1) {
            walletCheckPwdUI.f169960u = iCurrentTimeMillis;
            walletCheckPwdUI.f169959t++;
        }
        boolean z16 = i16 == 2 || i16 == 10308;
        boolean z17 = rnVar.f214003f == 2;
        int i18 = walletCheckPwdUI.f169959t;
        if ((z17 || (walletCheckPwdUI.f169959t < 3 && i17 > 1)) && !z16) {
            if (walletCheckPwdUI.f169965z == null) {
                walletCheckPwdUI.f169965z = fw4.e.a(walletCheckPwdUI.getContext());
            }
            walletCheckPwdUI.f169949g.setVisibility(0);
            walletCheckPwdUI.f169949g.startAnimation(walletCheckPwdUI.f169965z);
            walletCheckPwdUI.f169965z.setFillAfter(true);
            i14.n.f(1);
            return;
        }
        if (walletCheckPwdUI.f169959t >= 3 || z16) {
            walletCheckPwdUI.L6();
            walletCheckPwdUI.f169958s = 0;
            walletCheckPwdUI.Q6();
            walletCheckPwdUI.f169952m.setVisibility(8);
            i14.n.f(2);
        }
    }
}
