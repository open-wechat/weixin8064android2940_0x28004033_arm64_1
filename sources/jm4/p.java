package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import jf4.e0;
import w95.b0;

/* loaded from: classes10.dex */
public class p extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f281366c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281366c = qVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        q qVar = this.f281366c;
        qVar.f200444c.putBoolean("key_is_follow_bank_username", ((Boolean) objArr[0]).booleanValue());
        qVar.n();
        this.f390011b.d(new e0(null, 0), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        q qVar = this.f281366c;
        qVar.o(this.f390010a, 0, qVar.f200444c);
        return true;
    }
}
