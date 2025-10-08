package he4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import ve4.j;
import w95.b0;

/* loaded from: classes10.dex */
public class g extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260943c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260943c = hVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getString(R.string.kzs);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.d(new j((z0) objArr[0], (Orders) this.f260943c.f200444c.getParcelable("key_orders")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof j)) {
            return false;
        }
        j jVar = (j) n1Var;
        boolean z16 = jVar.isPaySuccess;
        h hVar = this.f260943c;
        if (z16) {
            hVar.f200444c.putParcelable("key_orders", jVar.f381301x);
        }
        hVar.o(this.f390010a, 0, hVar.f200444c);
        return true;
    }
}
