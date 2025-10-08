package he4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class d extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260940c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260940c = hVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Authen authen = (Authen) objArr[0];
        Orders orders = (Orders) objArr[1];
        h hVar = this.f260940c;
        int i16 = hVar.f200444c.getInt("key_pay_flag", 0);
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    return false;
                }
                if (hVar.r()) {
                    authen.f169523d = 6;
                } else {
                    authen.f169523d = 3;
                }
            } else if (hVar.r()) {
                authen.f169523d = 5;
            } else {
                authen.f169523d = 2;
            }
        } else if (hVar.r()) {
            authen.f169523d = 4;
        } else {
            authen.f169523d = 1;
        }
        hVar.f200444c.putParcelable("key_authen", authen);
        this.f390011b.d(new re4.b(authen, orders, false), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof re4.b;
        h hVar = this.f260940c;
        if (z16) {
            re4.b bVar = (re4.b) n1Var;
            hVar.f200444c.putString("kreq_token", bVar.C);
            if (bVar.isPaySuccess) {
                hVar.f200444c.putParcelable("key_orders", bVar.A);
            }
        }
        hVar.getClass();
        hVar.o(this.f390010a, 0, hVar.f200444c);
        return true;
    }
}
