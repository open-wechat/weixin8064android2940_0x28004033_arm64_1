package pg4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class e extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f327116c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f327116c = fVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.a(new d(this.f327116c.f200444c.getString("payu_reference"), ((z0) objArr[0]).f345194b), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof d) || i16 != 0 || i17 != 0) {
            return false;
        }
        f fVar = this.f327116c;
        fVar.f200444c.putInt("key_errcode_payu", 0);
        com.tencent.mm.wallet_core.a.c(this.f390010a, fVar.f200444c, 0);
        return true;
    }
}
