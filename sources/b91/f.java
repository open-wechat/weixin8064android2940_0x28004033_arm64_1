package b91;

import gl.d4;
import h21.b5;
import h21.c5;

/* loaded from: classes8.dex */
public abstract class f {
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object b(b91.f r12, b91.g r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b91.f.b(b91.f, b91.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b5 a(g gVar) {
        String str = gVar.f13190b;
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            return c5.f258142b.b(gVar.f13190b, new String[0]);
        }
        String str2 = gVar.f13189a;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            throw new IllegalArgumentException("both username & appId is empty");
        }
        c5 c5Var = c5.f258142b;
        c5Var.getClass();
        return c5Var.c(null, String.format("%s=?", d4.COL_USERNAME), new String[]{str2});
    }
}
