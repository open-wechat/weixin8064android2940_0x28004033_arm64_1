package vf4;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rg0.j1;

/* loaded from: classes10.dex */
public class v implements bq2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381465a;

    public v(WcPayCashierDialog wcPayCashierDialog) {
        this.f381465a = wcPayCashierDialog;
    }

    @Override // bq2.a
    public void onAuthCancel() {
        WcPayCashierDialog wcPayCashierDialog = this.f381465a;
        wcPayCashierDialog.Q = true;
        wcPayCashierDialog.f170168d.setVisibility(0);
    }

    @Override // bq2.a
    public void onAuthFail(int i16) throws Resources.NotFoundException {
        Integer numValueOf = Integer.valueOf(i16);
        WcPayCashierDialog wcPayCashierDialog = this.f381465a;
        m2.j("MicroMsg.WcPayCashierDialog", "face id auth fail: %s, %s", numValueOf, Integer.valueOf(wcPayCashierDialog.L.D));
        wcPayCashierDialog.Q = true;
        wcPayCashierDialog.f170168d.setVisibility(0);
        wcPayCashierDialog.C(true);
        wcPayCashierDialog.f170180r.setText(R.string.klu);
        wcPayCashierDialog.f170180r.setVisibility(0);
        wcPayCashierDialog.L.D++;
    }

    @Override // bq2.a
    public void onAuthSuccess(int i16, int i17) throws JSONException {
        m2.j("MicroMsg.WcPayCashierDialog", "face id auth success", null);
        WcPayCashierDialog wcPayCashierDialog = this.f381465a;
        if (wcPayCashierDialog.Q) {
            return;
        }
        PayInfo payInfo = wcPayCashierDialog.L;
        payInfo.f181665x = 1;
        payInfo.A = "";
        payInfo.B = "";
        try {
            JSONObject jSONObject = new JSONObject(((fq2.a) j1.s(fq2.a.class)).x9());
            jSONObject.put("soter_type", ((a3) bv4.n0.c(a3.class)).Ma().G());
            wcPayCashierDialog.L.G = jSONObject.toString();
        } catch (JSONException e16) {
            m2.n("MicroMsg.WcPayCashierDialog", e16, "", new Object[0]);
        }
        PayInfo payInfo2 = wcPayCashierDialog.L;
        payInfo2.C = i16;
        payInfo2.D = i17;
        WcPayCashierDialog.e(wcPayCashierDialog, "", payInfo2, wcPayCashierDialog.N);
    }
}
