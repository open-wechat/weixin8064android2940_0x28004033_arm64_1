package we4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import rf4.z0;
import w95.b0;
import xe4.r;

/* loaded from: classes10.dex */
public class e extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f391520c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f391520c = hVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        z0 z0Var = (z0) objArr[0];
        h hVar = this.f391520c;
        boolean z16 = hVar.f200444c.getBoolean("key_is_set_pwd_after_face_action");
        b0 b0Var = this.f390011b;
        if (z16) {
            m2.j("MicroMsg.ProcessManager", "WalletPwdConfirmUI controller onNext, after face verify, reset pwd by face", null);
            b0Var.d(new xe4.m(hVar.f200444c.getString("key_face_action_result_token"), z0Var.f345194b), true);
        } else {
            m2.j("MicroMsg.ProcessManager", "WalletPwdConfirmUI controller onNext, not after face verify, reset pwd normal", null);
            b0Var.d(new r(z0Var), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || (!(n1Var instanceof r) && !(n1Var instanceof xe4.m))) {
            return false;
        }
        h hVar = this.f391520c;
        hVar.o(this.f390010a, 0, hVar.f200444c);
        return true;
    }
}
