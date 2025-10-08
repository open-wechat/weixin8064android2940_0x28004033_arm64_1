package com.tencent.mm.plugin.appbrand.jsruntime;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.List;

/* loaded from: classes8.dex */
public final class c2 {

    /* renamed from: a */
    public static final c2 f79067a = new c2();

    public static final SQLiteStatement a(c2 c2Var, xu4.a0 a0Var, String str) {
        c2Var.getClass();
        try {
            return a0Var.r().compileStatement(str);
        } catch (SQLiteException e16) {
            m2.e("MicroMsg.AppBrand.V8WasmCacheCleanupLogic", "compileStatement with sql:" + str + ", get exception:" + e16, null);
            return null;
        } catch (IllegalStateException e17) {
            m2.e("MicroMsg.AppBrand.V8WasmCacheCleanupLogic", "compileStatement with sql:" + str + ", get exception:" + e17, null);
            return null;
        }
    }

    public static final void b() {
        int i16;
        int iIntValue;
        yy0.k0 k0VarSa = h9.sa();
        if (k0VarSa == null) {
            return;
        }
        a2 a2Var = new a2(k0VarSa);
        z1 z1Var = new z1(k0VarSa);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z17 = false;
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(d2.a(), false);
        if (iterableT != null) {
            int i17 = 0;
            iIntValue = 0;
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var.f199922f) {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    di5.q qVar = kotlin.jvm.internal.o.b(name, "@LibraryAppId") ? z1Var : null;
                    if (qVar == null) {
                        qVar = a2Var;
                    }
                    String str = d2.a() + '/' + name;
                    Iterable<com.tencent.mm.vfs.x1> iterableT2 = w6.t(str, z17);
                    c2 c2Var = f79067a;
                    if (iterableT2 != null) {
                        for (com.tencent.mm.vfs.x1 x1Var2 : iterableT2) {
                            if (x1Var2.f199922f) {
                                i17++;
                                iIntValue += ((Number) qVar.invoke(name, str, x1Var2)).intValue();
                                if (c2Var.c(x1Var2, str)) {
                                    x1Var2.a();
                                }
                            }
                        }
                    }
                    String strA = d2.a();
                    kotlin.jvm.internal.o.f(strA, "retrieve(...)");
                    if (c2Var.c(x1Var, strA)) {
                        m2.j("MicroMsg.AppBrand.V8WasmCacheCleanupLogic", "delete appID %s relPath %s", name, x1Var.f199917a);
                        x1Var.a();
                    }
                }
                z17 = false;
            }
            i16 = i17;
        } else {
            i16 = 0;
            iIntValue = 0;
        }
        m2.j("MicroMsg.AppBrand.V8WasmCacheCleanupLogic", "doCleanup() cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms, dirVisitedCount:" + i16 + ", fileDeletedCount:" + iIntValue, null);
    }

    public final boolean c(com.tencent.mm.vfs.x1 x1Var, String str) {
        if (!x1Var.f199922f) {
            return false;
        }
        Iterable iterableT = w6.t(str + '/' + x1Var.f199918b, false);
        List listQ0 = iterableT != null ? ph5.n0.Q0(iterableT) : null;
        return listQ0 == null || listQ0.isEmpty();
    }
}
