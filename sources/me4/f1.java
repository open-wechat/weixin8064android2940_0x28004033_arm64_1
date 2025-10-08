package me4;

import android.content.Context;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rf4.x1;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class f1 extends bv4.w {

    /* renamed from: d */
    public int f304516d = 0;

    /* renamed from: e */
    public int f304517e = 0;

    static {
        com.tencent.mm.wallet_core.a.h("ForgotPwdProcess", we4.h.class);
        com.tencent.mm.wallet_core.a.h("BindCardProcess", hf4.j.class);
    }

    public f1() {
        z7 z7VarA = z7.a(uf4.b.f372634a);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
        if (z2VarO2.a()) {
            z2VarO2.f199952a.t(z2VarO2.f199953b);
        }
    }

    public static f1 aa() {
        return (f1) bv4.n0.c(f1.class);
    }

    public x1 da() {
        return ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        j1.i();
        this.f304516d = ((Integer) j1.u().d().l(339975, 0)).intValue();
        j1.i();
        this.f304517e = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        j1.i();
        j1.u().d().x(y2.USERINFO_WALLET_AGREE_PAY_BOOLEAN_SYNC, Boolean.FALSE);
    }
}
