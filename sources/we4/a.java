package we4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.r1;
import jf4.e0;
import pb0.a3;
import rf4.v1;
import w95.b0;

/* loaded from: classes10.dex */
public class a extends w95.g {
    public a(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0 && (n1Var instanceof e0)) {
            v1 v1VarX0 = ((a3) n0.c(a3.class)).Ka().x0();
            m2.j("MicroMsg.ProcessManager", "hy: reset_pwd_flag: %s, find_pwd_url: %s", v1VarX0.field_reset_passwd_flag, v1VarX0.field_find_passwd_url);
            v1 v1Var = ((a3) n0.c(a3.class)).Ma().f345168f;
            String str2 = v1Var != null ? v1Var.field_forget_passwd_url : "";
            if (!x8.K0(str2)) {
                m2.j("MicroMsg.ProcessManager", "jump to forget url: %s", str2);
                r1.Y(this.f390010a, str2, false);
                return true;
            }
        }
        return false;
    }
}
