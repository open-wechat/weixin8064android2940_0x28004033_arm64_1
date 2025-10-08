package we4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import w95.b0;
import xe4.w;

/* loaded from: classes10.dex */
public class b extends w95.g {
    public b(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        if (objArr != null && objArr.length == 3) {
            this.f390011b.a(new w(objArr[0].toString(), ((Integer) objArr[1]).intValue(), (String) objArr[2], 1), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
