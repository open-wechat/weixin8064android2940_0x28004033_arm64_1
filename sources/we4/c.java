package we4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.ui.MMActivity;
import w95.b0;
import xe4.s;

/* loaded from: classes10.dex */
public class c extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f391518c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f391518c = hVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Authen authen = (Authen) objArr[0];
        h hVar = this.f391518c;
        if (hVar.r()) {
            authen.f169523d = 4;
        } else {
            authen.f169523d = 1;
        }
        this.f390011b.d(new s(authen, hVar.f200444c.getBoolean("key_is_reset_with_new_card", false), hVar.f200444c.getBoolean("key_is_paymanager") ? 1 : 0), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof s)) {
            return false;
        }
        s sVar = (s) n1Var;
        h hVar = this.f391518c;
        hVar.f200444c.putString("kreq_token", sVar.f422934e);
        hVar.f391524e = sVar;
        if (sVar.f422935f) {
            return true;
        }
        hVar.o(this.f390010a, 0, hVar.f200444c);
        return true;
    }
}
