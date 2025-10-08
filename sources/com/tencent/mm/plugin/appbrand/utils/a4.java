package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class a4 {

    /* renamed from: a, reason: collision with root package name */
    public static final a4 f85151a = new a4();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(ge.n r28, vt0.j r29) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.a4.b(ge.n, vt0.j):java.lang.String");
    }

    public final z3 a(ge.n nVar, String str, String str2) {
        if (wk5.i0.w(str, "http://", false) || wk5.i0.w(str, "https://", false)) {
            return null;
        }
        String strD = (wk5.i0.w(str2, "image", false) || wk5.i0.w(str2, "video", false)) ? "" : wm5.c.d(str);
        String strC = wm5.c.c(str);
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            return null;
        }
        int iZ = (int) r6Var.z();
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom = nVar.Z().createTempFileFrom(r6Var, strC, false, e0Var);
        kotlin.jvm.internal.o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
        if (com.tencent.mm.plugin.appbrand.appstorage.i1.OK != i1VarCreateTempFileFrom) {
            return null;
        }
        Object value = e0Var.f443487a;
        kotlin.jvm.internal.o.f(value, "value");
        kotlin.jvm.internal.o.d(strD);
        return new z3((String) value, strD, iZ);
    }
}
