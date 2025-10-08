package bg0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import r53.i3;

/* loaded from: classes9.dex */
public class a0 extends uf0.c {

    /* renamed from: e */
    public static final a0 f15205e = new a0();

    public boolean b(String str) {
        return ((Boolean) a("isChatAlbert" + str, new y(this, str))).booleanValue();
    }

    public boolean c(d3 d3Var) {
        return ((u1) ((i3) rg0.j1.s(i3.class))).ga().M(d3Var.h1());
    }

    public boolean d(String str) {
        return ((Boolean) a("seeHisSns" + str, new z(this, str))).booleanValue();
    }

    public int e(String str) {
        return ((Integer) a("withSomeoneMessageAll" + str, new v(this, str))).intValue();
    }

    public int f(String str) {
        return ((Integer) a("withSomeoneMessageTo" + str, new w(this, str))).intValue();
    }
}
