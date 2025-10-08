package com.tencent.mm.plugin.magicbrush.fs;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f139270a = new x();

    public final long a(String bizName, String key, r6 dir) {
        long jB;
        t6 t6Var;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(dir, "dir");
        if (!dir.m() || !dir.w()) {
            m2.j("MicroMsg.MagicBrushStorageQuotaManager", "dir not exist[" + bizName + ',' + key + ',' + dir.t() + ']', null);
            d(bizName, key, 0L, true);
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (kotlin.jvm.internal.o.b(key, "temp") ? true : kotlin.jvm.internal.o.b(key, "saved_temp")) {
            if (kotlin.jvm.internal.o.b(key, "temp")) {
                d0 d0Var = e0.f139232a;
                t6Var = e0.f139234c;
            } else {
                d0 d0Var2 = e0.f139232a;
                t6Var = e0.f139235d;
            }
            r6[] r6VarArrF = dir.F(t6Var);
            if (r6VarArrF != null) {
                jB = 0;
                for (r6 r6Var : r6VarArrF) {
                    jB += r6Var.z();
                }
            } else {
                jB = 0;
            }
        } else {
            jB = b(dir);
        }
        m2.j("MicroMsg.MagicBrushStorageQuotaManager", "calculateStorageSize [" + bizName + ',' + key + ',' + dir.t() + "]->" + jB + " cost[" + (System.currentTimeMillis() - jCurrentTimeMillis) + ']', null);
        if (jB >= 0) {
            d(bizName, key, jB, true);
        }
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    public final long b(r6 r6Var) {
        if (r6Var == null) {
            return -1L;
        }
        r6[] r6VarArrE = r6Var.E();
        long jZ = 0;
        if (r6VarArrE == null) {
            return 0L;
        }
        for (r6 r6Var2 : r6VarArrE) {
            jZ += r6Var2.x() ? r6Var2.z() : b(r6Var2);
        }
        return jZ;
    }

    public final long c(String bizName, String key) {
        String str;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(key, "key");
        j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicStorageQuota", null);
        if (pVarAa != null) {
            Object[] objArrB = ((z33.e) pVarAa).b("storage_size_".concat(key));
            Object obj = objArrB[0];
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
            l23.z zVar = (l23.z) obj;
            l23.z zVar2 = l23.x.f295367a;
            if (kotlin.jvm.internal.o.b(zVar, zVar2)) {
                Object obj2 = objArrB[1];
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj2;
            } else {
                str = null;
            }
            if (kotlin.jvm.internal.o.b(zVar, zVar2) && str != null) {
                m2.j("MicroMsg.MagicBrushStorageQuotaManager", "get saved storage size:" + str + " for " + bizName + ',' + key, null);
                return Long.parseLong(str);
            }
            m2.j("MicroMsg.MagicBrushStorageQuotaManager", "get saved storage size errno:" + zVar.f295377a + ", errMsg " + zVar.f295378b, null);
        }
        return 0L;
    }

    public final void d(String bizName, String key, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(key, "key");
        if (z16) {
            m2.j("MicroMsg.MagicBrushStorageQuotaManager", "save storage size:" + j16 + " for " + bizName + ',' + key, null);
        }
        j23.p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicStorageQuota", null);
        if (pVarAa != null) {
            if (kotlin.jvm.internal.o.b(((z33.e) pVarAa).g("storage_size_".concat(key), String.valueOf(j16), "String"), l23.x.f295367a)) {
                return;
            }
            m2.j("MicroMsg.MagicBrushStorageQuotaManager", "save storage fail: " + bizName + ',' + key, null);
        }
    }
}
