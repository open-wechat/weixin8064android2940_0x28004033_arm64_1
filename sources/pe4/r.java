package pe4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class r extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326778c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326778c = uVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getString(R.string.kzs);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str;
        z0 z0Var = (z0) objArr[0];
        Orders orders = (Orders) this.f326778c.f200444c.getParcelable("key_orders");
        n1 aVar = null;
        if (z0Var == null || orders == null) {
            m2.e("MicroMsg.CgiManager", "empty verify or orders", null);
        } else {
            PayInfo payInfo = z0Var.f345206n;
            if (payInfo != null) {
                m2.j("MicroMsg.CgiManager", "get reqKey from payInfo", null);
                str = payInfo.f181654m;
            } else {
                str = "";
            }
            if (x8.K0(str)) {
                m2.j("MicroMsg.CgiManager", "get reqKey from orders", null);
                str = orders.f169643e;
            }
            if (x8.K0(str)) {
                m2.j("MicroMsg.CgiManager", "empty reqKey!", null);
                aVar = new ve4.j(z0Var, orders);
            } else {
                m2.j("MicroMsg.CgiManager", "verifyreg reqKey: %s", str);
                m2.j("MicroMsg.CgiManager", "verifyreg go new split cgi", null);
                aVar = str.startsWith("sns_aa_") ? new ve4.a(z0Var, orders) : str.startsWith("sns_tf_") ? new ve4.h(z0Var, orders) : str.startsWith("sns_ff_") ? new ve4.c(z0Var, orders) : str.startsWith("ts_") ? new ve4.d(z0Var, orders) : str.startsWith("sns_") ? new ve4.f(z0Var, orders) : str.startsWith("up_") ? new ve4.i(z0Var, orders) : str.startsWith("seb_ff_") ? new ve4.e(z0Var, orders) : str.startsWith("tax_") ? new ve4.g(z0Var, orders) : str.startsWith("dc_") ? new ve4.b(z0Var, orders) : new ve4.j(z0Var, orders);
            }
        }
        if (aVar != null) {
            this.f390011b.d(aVar, true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof ve4.j) || i16 != 0 || i17 != 0) {
            return false;
        }
        ve4.j jVar = (ve4.j) n1Var;
        boolean z16 = jVar.isPaySuccess;
        u uVar = this.f326778c;
        if (z16) {
            uVar.f200444c.putParcelable("key_orders", jVar.f381301x);
        }
        RealnameGuideHelper realnameGuideHelper = jVar.f200704s;
        if (realnameGuideHelper != null) {
            uVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
        }
        uVar.o(this.f390010a, 0, uVar.f200444c);
        return true;
    }
}
