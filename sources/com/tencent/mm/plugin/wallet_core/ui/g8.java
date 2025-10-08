package com.tencent.mm.plugin.wallet_core.ui;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import dl.rn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenFingerPrintAuthEvent f170258d;

    /* renamed from: e */
    public final /* synthetic */ n8 f170259e;

    public g8(n8 n8Var, OpenFingerPrintAuthEvent openFingerPrintAuthEvent) {
        this.f170259e = n8Var;
        this.f170258d = openFingerPrintAuthEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: FingerPrintAuthEvent callback", null);
        rn rnVar = this.f170258d.f51944h;
        n8 n8Var = this.f170259e;
        if (rnVar == null) {
            n8Var.X.f181665x = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: FingerPrintAuthEvent callback, result == null", null);
            return;
        }
        int i16 = rnVar.f213998a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: payInfo soterAuthReq: %s", rnVar.f214002e);
            PayInfo payInfo = n8Var.X;
            com.tencent.mm.wallet_core.model.a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 22, "");
            PayInfo payInfo2 = n8Var.X;
            payInfo2.f181665x = 1;
            payInfo2.A = rnVar.f213999b;
            payInfo2.B = rnVar.f214000c;
            try {
                JSONObject jSONObject = new JSONObject(((fq2.a) rg0.j1.s(fq2.a.class)).x9());
                jSONObject.put("soter_type", ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().G());
                n8Var.X.G = jSONObject.toString();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletPwdDialog", e16, "", new Object[0]);
            }
            PayInfo payInfo3 = n8Var.X;
            payInfo3.C = rnVar.f214001d;
            payInfo3.D++;
            n8Var.P.setText("");
            n8Var.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 1, 0, 2);
            i14.n.f(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: FingerPrintAuthEvent callback, encrypted_pay_info & encrypted_rsa_sign is empty, idetify fail!", null);
        PayInfo payInfo4 = n8Var.X;
        com.tencent.mm.wallet_core.model.a2.a(payInfo4 == null ? 0 : payInfo4.f181649e, payInfo4 == null ? "" : payInfo4.f181654m, 23, "");
        n8Var.X.f181665x = 0;
        View view = n8Var.N;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n8Var.P.setTextColor(n8Var.getContext().getResources().getColor(R.color.a2y));
        n8Var.P.setText(R.string.klt);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i17 = iCurrentTimeMillis - n8Var.V;
        if (i17 > 1) {
            n8Var.V = iCurrentTimeMillis;
            n8Var.U++;
            n8Var.X.D++;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 1, 0, 1, 0, 2);
        boolean z16 = i16 == 2 || i16 == 10308;
        boolean z17 = rnVar.f214003f == 2;
        int i18 = n8Var.U;
        if ((z17 || (i18 < 3 && i17 > 1)) && !z16) {
            if (n8Var.W == null) {
                n8Var.W = fw4.e.a(n8Var.getContext());
            }
            n8Var.Q.setVisibility(8);
            n8Var.P.setVisibility(4);
            n8Var.W.reset();
            n8Var.W.setAnimationListener(new f8(this));
            n8Var.P.startAnimation(n8Var.W);
            i14.n.f(1);
            return;
        }
        if (i18 >= 3 || z16) {
            n8Var.h();
            n8Var.R = 0;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            n8Var.Y = SystemClock.elapsedRealtime();
            n8Var.M.setVisibility(8);
            View view2 = n8Var.N;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            n8Var.P.setVisibility(0);
            n8Var.P.setText(R.string.klu);
            n8Var.P.setTextColor(n8Var.getContext().getResources().getColor(R.color.aa5));
            n8Var.f170492i.setText(R.string.kwv);
            n8Var.f170501t.setVisibility(0);
            if (!n8Var.f170490g.isShown()) {
                View view3 = n8Var.f170490g;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i14.n.f(2);
            n8.t(true);
        }
    }
}
