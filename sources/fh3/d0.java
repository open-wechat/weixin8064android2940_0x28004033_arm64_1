package fh3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.List;
import nt0.ba;
import nt0.da;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class d0 extends bv4.w {

    /* renamed from: d */
    public da f229353d;

    public static void aa(c0 c0Var) {
        ga().e0(20);
        ((u1) ((i3) j1.s(i3.class))).ga().k("newsapp");
        if (j1.a()) {
            j1.e().j(new a0(c0Var, 20));
        } else {
            da(c0Var);
        }
    }

    public static void da(c0 c0Var) {
        x3.h(new z(c0Var));
    }

    public static void fa(List list, int i16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i17 = 0; i17 < list.size(); i17++) {
            String strB = au.a.b(((ba) list.get(i17)).c());
            if (!x8.K0(strB)) {
                r6 r6Var = new r6(z7.a(strB));
                if (r6Var.m() && !r6Var.w()) {
                    r6Var.l();
                }
            }
        }
    }

    public static da ga() {
        j1.b().c();
        if (((d0) n0.c(d0.class)).f229353d == null) {
            ((d0) n0.c(d0.class)).f229353d = new da(j1.u().f345459f);
        }
        return ((d0) n0.c(d0.class)).f229353d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        j1.e().j(new b0(this));
    }
}
