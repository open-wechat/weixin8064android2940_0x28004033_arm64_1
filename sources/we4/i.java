package we4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import jf4.x;
import w95.b0;

/* loaded from: classes10.dex */
public class i extends w95.g {
    public i(m mVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0) {
            return mMActivity.getString(R.string.f49262kk2);
        }
        if (i16 != 1) {
            return null;
        }
        return mMActivity.getString(R.string.kuk);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.d(new x((String) objArr[0], 3, (String) objArr[1]), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
