package pg4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class i extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ j f327117c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f327117c = jVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.a(new b(this.f327117c.f200444c.getString("key_pwd1"), ((z0) objArr[0]).f345194b), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof b) || i16 != 0 || i17 != 0) {
            return false;
        }
        j jVar = this.f327117c;
        jVar.f200444c.putInt("key_errcode_payu", 0);
        com.tencent.mm.wallet_core.a.c(this.f390010a, jVar.f200444c, 0);
        return true;
    }
}
