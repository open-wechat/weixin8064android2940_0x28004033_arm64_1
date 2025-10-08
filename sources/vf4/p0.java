package vf4;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.wallet_core.model.a2;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;

/* loaded from: classes10.dex */
public class p0 implements dq2.d {

    /* renamed from: a */
    public final /* synthetic */ q0 f381453a;

    public p0(q0 q0Var) {
        this.f381453a = q0Var;
    }

    @Override // dq2.d
    public void onFail(dq2.e eVar) throws Resources.NotFoundException {
        q0 q0Var;
        int i16 = eVar.f215472b;
        q0 q0Var2 = this.f381453a;
        q0Var2.f381458d = i16;
        i14.n.f(2);
        int i17 = eVar.f215473c.f215465a;
        if (i17 == 2005 || i17 == 2007) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 36);
        }
        q0Var2.f381459e.dismiss();
        r0 r0Var = q0Var2.f381459e.f170196m;
        if (r0Var != null) {
            boolean z16 = eVar.f215474d;
            u uVar = (u) r0Var;
            uVar.getClass();
            m2.j("MicroMsg.WcPayCashierDialog", "verify failed", null);
            int i18 = WcPayCashierDialog.f170166y0;
            WcPayCashierDialog wcPayCashierDialog = uVar.f381464a;
            wcPayCashierDialog.C(true);
            wcPayCashierDialog.f170180r.setText(R.string.klu);
            wcPayCashierDialog.f170180r.setVisibility(0);
            PayInfo payInfo = wcPayCashierDialog.L;
            payInfo.f181665x = 0;
            WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog = wcPayCashierDialog.E;
            payInfo.D = (wcPayCashierFingerprintDialog == null || (q0Var = wcPayCashierFingerprintDialog.f170195i) == null) ? 0 : q0Var.f381458d;
            payInfo.f181667z = z16 | payInfo.f181667z;
            wcPayCashierDialog.f170168d.setVisibility(0);
            wcPayCashierDialog.E = null;
            PayInfo payInfo2 = wcPayCashierDialog.L;
            a2.a(payInfo2 == null ? 0 : payInfo2.f181649e, payInfo2 == null ? "" : payInfo2.f181654m, 23, "");
            PayInfo payInfo3 = wcPayCashierDialog.L;
            a2.a(payInfo3 != null ? payInfo3.f181649e : 0, payInfo3 == null ? "" : payInfo3.f181654m, 25, "");
            q0Var2.f381459e.f170196m = null;
        }
    }

    @Override // dq2.d
    public void onRetry(dq2.e eVar) {
        q0 q0Var = this.f381453a;
        WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog = q0Var.f381459e;
        wcPayCashierFingerprintDialog.f170193g.setImageDrawable(gk.e(wcPayCashierFingerprintDialog.getContext(), R.raw.icons_outlined_pay_fingerprint_android, wcPayCashierFingerprintDialog.getContext().getResources().getColor(R.color.ac)));
        wcPayCashierFingerprintDialog.f170194h.setTextColor(wcPayCashierFingerprintDialog.getContext().getResources().getColor(R.color.ac));
        wcPayCashierFingerprintDialog.f170192f.setVisibility(0);
        wcPayCashierFingerprintDialog.f170192f.setOnClickListener(new n0(wcPayCashierFingerprintDialog));
        x3.i(new o0(wcPayCashierFingerprintDialog), 500L);
        q0Var.f381458d = eVar.f215472b;
        i14.n.f(1);
    }

    @Override // dq2.d
    public void onSuccess(dq2.e eVar) throws JSONException {
        q0 q0Var = this.f381453a;
        q0Var.f381459e.e();
        q0Var.f381458d = eVar.f215472b;
        q0Var.f381459e.dismiss();
        r0 r0Var = q0Var.f381459e.f170196m;
        if (r0Var != null) {
            WcPayCashierDialog wcPayCashierDialog = ((u) r0Var).f381464a;
            m2.j("MicroMsg.WcPayCashierDialog", "verify succeeded: %s", Boolean.valueOf(wcPayCashierDialog.Q));
            if (!wcPayCashierDialog.Q) {
                PayInfo payInfo = wcPayCashierDialog.L;
                a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 22, "");
                PayInfo payInfo2 = wcPayCashierDialog.L;
                payInfo2.f181665x = 1;
                dq2.c cVar = eVar.f215473c;
                payInfo2.A = cVar.f215467c;
                payInfo2.B = cVar.f215468d;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("json", eVar.f215473c.f215469e);
                    jSONObject.put("signature", eVar.f215473c.f215470f);
                    jSONObject.put("soter_type", ((a3) bv4.n0.c(a3.class)).Ma().G());
                    wcPayCashierDialog.L.G = jSONObject.toString();
                } catch (JSONException e16) {
                    m2.n("MicroMsg.WcPayCashierDialog", e16, "", new Object[0]);
                }
                PayInfo payInfo3 = wcPayCashierDialog.L;
                payInfo3.C = eVar.f215473c.f215466b;
                payInfo3.D = eVar.f215472b;
                wcPayCashierDialog.f170168d.setVisibility(0);
                wcPayCashierDialog.E = null;
                WcPayCashierDialog.e(wcPayCashierDialog, "", wcPayCashierDialog.L, wcPayCashierDialog.N);
            }
            q0Var.f381459e.f170196m = null;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 37);
        i14.n.f(0);
    }
}
