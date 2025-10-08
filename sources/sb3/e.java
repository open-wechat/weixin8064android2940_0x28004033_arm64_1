package sb3;

import bv4.n0;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import nt0.g9;
import p90.j;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public enum e {
    /* JADX INFO: Fake field, exist only in values array */
    INSTANCE;


    /* renamed from: EF5 */
    e INSTANCE;

    public static void a(int i16) {
        String str = (String) j1.u().d().l(143873, "");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals("")) {
            return;
        }
        if (x8.H1(x8.r1((Long) j1.u().d().l(143874, 0L))) < 7200) {
            c(str, i16);
        } else {
            b(str);
        }
    }

    public static void b(String str) {
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        if (o3VarFa.j0(str)) {
            o3VarFa.k(str);
        }
        g9.h(str, new d());
        ((o90.e) ((j) n0.c(j.class))).getClass();
        h1.L(str, 15);
        j1.u().d().w(143873, "");
        j1.u().d().w(143874, 0L);
        j1.u().d().w(143875, 0);
    }

    public static void c(String str, int i16) {
        j1.d().g(new g(2, str, (int) x8.H1(x8.r1((Long) j1.u().d().l(143874, 0L))), i16));
    }
}
