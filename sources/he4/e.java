package he4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class e extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260941c = hVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        PayInfo payInfo;
        z0 z0Var = (z0) objArr[1];
        if (z0Var != null && (payInfo = z0Var.f345206n) != null) {
            payInfo.f181649e = 21;
        }
        h hVar = this.f260941c;
        Orders orders = (Orders) hVar.f200444c.getParcelable("key_orders");
        int i16 = hVar.f200444c.getInt("key_pay_flag", 0);
        if (i16 == 1) {
            z0Var.f345193a = "1";
        } else if (i16 != 2) {
            if (i16 != 3) {
                return false;
            }
            if (hVar.r()) {
                z0Var.f345193a = "6";
            } else {
                z0Var.f345193a = "3";
            }
        } else if (hVar.r()) {
            z0Var.f345193a = "5";
        } else {
            z0Var.f345193a = "2";
        }
        this.f390011b.d(new ue4.g(z0Var, orders), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof ue4.g;
        h hVar = this.f260941c;
        if (z16) {
            ue4.g gVar = (ue4.g) n1Var;
            if (gVar.isPaySuccess) {
                hVar.f200444c.putParcelable("key_orders", gVar.f372596x);
            }
            com.tencent.mm.wallet_core.a.d(this.f390010a, hVar.f200444c);
            return true;
        }
        if (!(n1Var instanceof re4.b)) {
            return false;
        }
        re4.b bVar = (re4.b) n1Var;
        RealnameGuideHelper realnameGuideHelper = bVar.f200704s;
        if (realnameGuideHelper != null) {
            hVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
        }
        hVar.f200444c.putString("kreq_token", bVar.C);
        return true;
    }

    @Override // w95.g
    public boolean f(Object... objArr) {
        h hVar = this.f260941c;
        this.f390011b.d(new re4.b((Authen) hVar.f200444c.getParcelable("key_authen"), (Orders) hVar.f200444c.getParcelable("key_orders"), false), true);
        return true;
    }
}
