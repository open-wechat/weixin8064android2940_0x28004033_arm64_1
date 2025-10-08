package we4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import tw4.e1;
import w95.b0;
import xe4.t;

/* loaded from: classes10.dex */
public class k extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f391526c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f391526c = mVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        z0 z0Var = (z0) objArr[0];
        this.f391526c.f200444c.getString("key_pwd1");
        this.f390011b.d(new t(z0Var.f345194b, z0Var.f345196d), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        MMActivity mMActivity = this.f390010a;
        if (i16 != 0 || i17 != 0) {
            if (!(n1Var instanceof t)) {
                return false;
            }
            e1.F(mMActivity, str, "", false, new j(this));
            return true;
        }
        if (n1Var instanceof t) {
            m mVar = this.f391526c;
            mVar.f200444c.putInt("RESET_PWD_USER_ACTION", 1);
            mVar.o(mMActivity, 0, mVar.f200444c);
            e1.S(mMActivity, mMActivity.getString(R.string.ku6));
        }
        return true;
    }
}
