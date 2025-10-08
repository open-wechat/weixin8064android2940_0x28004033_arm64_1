package we4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import w95.b0;
import xe4.s;
import xe4.u;

/* loaded from: classes10.dex */
public class d extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f391519c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f391519c = hVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getString(R.string.l0n);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        z0 z0Var = (z0) objArr[1];
        z0Var.f345193a = "3";
        this.f390011b.d(new u(z0Var), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof s)) {
            return false;
        }
        this.f391519c.f200444c.putString("kreq_token", ((s) n1Var).f422934e);
        return true;
    }

    @Override // w95.g
    public boolean f(Object... objArr) {
        h hVar = this.f391519c;
        s sVar = hVar.f391524e;
        if (sVar == null) {
            return true;
        }
        sVar.resend();
        this.f390011b.a(hVar.f391524e, false);
        return true;
    }
}
