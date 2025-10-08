package com.tencent.mm.plugin.wallet_core.ui;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import dl.rn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class q7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenFingerPrintAuthEvent f170554d;

    /* renamed from: e */
    public final /* synthetic */ v7 f170555e;

    public q7(v7 v7Var, OpenFingerPrintAuthEvent openFingerPrintAuthEvent) {
        this.f170555e = v7Var;
        this.f170554d = openFingerPrintAuthEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: FingerPrintAuthEvent callback", null);
        rn rnVar = this.f170554d.f51944h;
        v7 v7Var = this.f170555e;
        if (rnVar == null) {
            v7Var.K = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: FingerPrintAuthEvent callback, result == null", null);
            return;
        }
        int i16 = rnVar.f213998a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: payInfo soterAuthReq: %s", rnVar.f214002e);
            v7Var.K = 1;
            v7Var.L = rnVar.f214002e;
            try {
                JSONObject jSONObject = new JSONObject(v7Var.L);
                jSONObject.put("soter_type", "1");
                v7Var.L = jSONObject.toString();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletPwdCustomDialog", e16, "", new Object[0]);
            }
            v7Var.M++;
            v7Var.C.setText("");
            v7Var.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 1, 0, 2);
            i14.n.f(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: FingerPrintAuthEvent callback, encrypted_pay_info & encrypted_rsa_sign is empty, idetify fail!", null);
        v7Var.K = 0;
        v7Var.L = "";
        View view = v7Var.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        v7Var.C.setTextColor(v7Var.getContext().getResources().getColor(R.color.a2y));
        v7Var.C.setText(R.string.klt);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i17 = iCurrentTimeMillis - v7Var.H;
        if (i17 > 1) {
            v7Var.H = iCurrentTimeMillis;
            v7Var.G++;
            v7Var.M++;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 1, 0, 2);
        boolean z16 = i16 == 2 || i16 == 10308;
        boolean z17 = rnVar.f214003f == 2;
        int i18 = v7Var.G;
        if ((z17 || (i18 < 3 && i17 > 1)) && !z16) {
            if (v7Var.I == null) {
                v7Var.I = fw4.e.a(v7Var.getContext());
            }
            v7Var.D.setVisibility(8);
            v7Var.C.setVisibility(4);
            v7Var.I.reset();
            v7Var.I.setAnimationListener(new p7(this));
            v7Var.C.startAnimation(v7Var.I);
            i14.n.f(1);
            return;
        }
        if (i18 >= 3 || z16) {
            v7Var.h();
            v7Var.E = 0;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            v7Var.f170638J = SystemClock.elapsedRealtime();
            v7Var.A.setVisibility(8);
            View view2 = v7Var.B;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v7Var.C.setVisibility(0);
            v7Var.C.setText(R.string.klu);
            v7Var.C.setTextColor(v7Var.getContext().getResources().getColor(R.color.aa5));
            v7Var.f170645m.setText(R.string.kwv);
            v7Var.f170649q.setVisibility(0);
            if (!v7Var.f170643h.isShown()) {
                View view3 = v7Var.f170643h;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$5", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i14.n.f(2);
            v7.k(true);
        }
    }
}
