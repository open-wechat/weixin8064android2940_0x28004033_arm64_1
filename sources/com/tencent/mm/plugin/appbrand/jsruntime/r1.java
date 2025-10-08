package com.tencent.mm.plugin.appbrand.jsruntime;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class r1 {

    /* renamed from: a */
    public static final r1 f79122a = new r1();

    /* renamed from: b */
    public static final String[] f79123b = {"page_scripts"};

    public static final SQLiteStatement a(r1 r1Var, xu4.a0 a0Var, String str) {
        r1Var.getClass();
        try {
            return a0Var.r().compileStatement(str);
        } catch (SQLiteException e16) {
            m2.e("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "compileStatement with sql:" + str + ", get exception:" + e16, null);
            return null;
        } catch (IllegalStateException e17) {
            m2.e("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "compileStatement with sql:" + str + ", get exception:" + e17, null);
            return null;
        }
    }

    public static final void b(kotlin.jvm.internal.f0 f0Var, q1 q1Var, kotlin.jvm.internal.f0 f0Var2, String str) {
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(str, false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var.f199922f) {
                    String[] strArr = f79123b;
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    if (!ph5.z.E(strArr, name)) {
                        f0Var.f292775d++;
                        kotlin.jvm.internal.o.f(name, "name");
                        q1 q1Var2 = wk5.i0.w(name, "WA", false) ? q1Var : null;
                        if (q1Var2 != null) {
                            f0Var2.f292775d += q1Var2.invoke(str, x1Var).intValue();
                            if (f79122a.f(x1Var, str)) {
                                m2.j("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "delete relPath %s", x1Var.f199917a);
                                x1Var.a();
                            }
                        }
                    }
                }
            }
        }
    }

    public static final void c(String str, String str2) {
        LinkedList linkedList = new LinkedList();
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(str2, false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                if (wk5.i0.l(name, str, false)) {
                    linkedList.add(x1Var);
                }
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            w6.g(str2 + '/' + ((com.tencent.mm.vfs.x1) it.next()).f199918b, true);
        }
    }

    public static final void d() {
        StringBuilder sb6;
        long jElapsedRealtime;
        yy0.k0 k0VarSa = h9.sa();
        if (k0VarSa == null) {
            return;
        }
        p1 p1Var = new p1(k0VarSa);
        o1 o1Var = new o1(k0VarSa);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        try {
            try {
                String strA = u1.a();
                kotlin.jvm.internal.o.f(strA, "retrieve(...)");
                e(f0Var, o1Var, p1Var, f0Var2, strA);
                String strC = u1.c();
                kotlin.jvm.internal.o.f(strC, "retrieveSnapshot(...)");
                e(f0Var, o1Var, p1Var, f0Var2, strC);
                sb6 = new StringBuilder("doCleanup() cost:");
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", e16, "doCleanup() get exception, db.isClose=" + k0VarSa.m(), new Object[0]);
                sb6 = new StringBuilder("doCleanup() cost:");
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            sb6.append(jElapsedRealtime - jElapsedRealtime2);
            sb6.append("ms, dirVisitedCount:");
            sb6.append(f0Var.f292775d);
            sb6.append(", fileDeletedCount:");
            sb6.append(f0Var2.f292775d);
            m2.j("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", sb6.toString(), null);
        } catch (Throwable th6) {
            m2.j("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "doCleanup() cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + "ms, dirVisitedCount:" + f0Var.f292775d + ", fileDeletedCount:" + f0Var2.f292775d, null);
            throw th6;
        }
    }

    public static final void e(kotlin.jvm.internal.f0 f0Var, o1 o1Var, p1 p1Var, kotlin.jvm.internal.f0 f0Var2, String str) {
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(str, false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var.f199922f) {
                    String[] strArr = f79123b;
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    if (!ph5.z.E(strArr, name)) {
                        f0Var.f292775d++;
                        kotlin.jvm.internal.o.f(name, "name");
                        f0Var2.f292775d += ((Number) (wk5.i0.w(name, "WA", false) ? o1Var : p1Var).invoke(str, x1Var)).intValue();
                        if (f79122a.f(x1Var, str)) {
                            m2.j("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "delete relPath %s", x1Var.f199917a);
                            x1Var.a();
                        }
                    }
                }
            }
        }
    }

    public final boolean f(com.tencent.mm.vfs.x1 x1Var, String str) {
        if (!x1Var.f199922f) {
            return false;
        }
        Iterable iterableT = w6.t(str + '/' + x1Var.f199918b, false);
        List listQ0 = iterableT != null ? ph5.n0.Q0(iterableT) : null;
        return listQ0 == null || listQ0.isEmpty();
    }
}
