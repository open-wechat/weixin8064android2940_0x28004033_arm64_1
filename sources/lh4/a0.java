package lh4;

import wk5.i0;
import wq4.lz2;
import wq4.mz2;

/* loaded from: classes6.dex */
public abstract class a0 {
    public static final String a(String host) {
        kotlin.jvm.internal.o.g(host, "host");
        return "_manifest_" + host.hashCode();
    }

    public static final String b(a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<this>");
        mz2 mz2Var = aVar.f298191b;
        String str = mz2Var.f405270i;
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(str);
            return str;
        }
        String str2 = mz2Var.f405265d;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        lz2 lz2Var = aVar.f298190a;
        if (z16) {
            String str3 = lz2Var.f404521d;
            return str3 == null ? "" : str3;
        }
        String strConcat = mz2Var.f405265d;
        kotlin.jvm.internal.o.d(strConcat);
        if (!i0.w(strConcat, "/", false)) {
            strConcat = "/".concat(strConcat);
        }
        kotlin.jvm.internal.o.f(strConcat, "let(...)");
        String strR = i0.r(strConcat, "/", "_", false);
        String str4 = lz2Var.f404521d;
        return (str4 != null ? str4 : "").concat(strR);
    }
}
