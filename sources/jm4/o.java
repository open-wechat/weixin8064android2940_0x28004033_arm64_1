package jm4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import jf4.e0;
import pb0.a3;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class o extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f281365c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281365c = qVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        q qVar = this.f281365c;
        boolean z16 = qVar.f200444c.getBoolean("key_is_bank_user", false);
        b0 b0Var = this.f390011b;
        if (z16) {
            b0Var.d(new km4.g(qVar.f200444c.getString("key_verify_code"), qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_pwd1"), ((a3) n0.c(a3.class)).Ma().d(), qVar.f200444c.getString("key_bank_type")), true);
        } else {
            b0Var.d(new if4.b((z0) objArr[0]), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof if4.b;
            b0 b0Var = this.f390011b;
            if (z16) {
                b0Var.d(new e0(null, 0), true);
                return true;
            }
            boolean z17 = n1Var instanceof e0;
            q qVar = this.f281365c;
            if (z17) {
                b0Var.d(new km4.g(qVar.f200444c.getString("key_verify_code"), qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_pwd1"), ((a3) n0.c(a3.class)).Ma().d(), qVar.f200444c.getString("key_bank_type")), true);
                return true;
            }
            if (n1Var instanceof km4.g) {
                String str2 = ((km4.g) n1Var).f291535d;
                if (!x8.K0(str2)) {
                    qVar.f200444c.putString("key_bank_username", str2);
                }
                qVar.o(this.f390010a, 0, qVar.f200444c);
                return true;
            }
        }
        return false;
    }
}
