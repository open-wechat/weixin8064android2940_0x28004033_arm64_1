package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import wq4.d17;
import wq4.l07;

/* loaded from: classes8.dex */
public final class l0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f72094e = {ht4.l0.getCreateSQLs(gl.v.f253004x, "AppBrandCommonUseApp")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f72095d;

    public l0(ht4.i0 i0Var) {
        super(i0Var, gl.v.f253004x, "AppBrandCommonUseApp", gl.v.f252995o);
        this.f72095d = i0Var;
    }

    public final String G0(String str, int i16) {
        return String.format(Locale.US, "%s_%d", str, Integer.valueOf(i16));
    }

    public final AppBrandRecentTaskInfo O0(g0 g0Var, d17 d17Var) {
        w2 w2Var = (w2) h9.Ma(w2.class);
        String strG0 = G0(g0Var.field_username, g0Var.field_versionType);
        String str = g0Var.field_username;
        String str2 = d17Var.f396972g;
        String str3 = d17Var.f396973h;
        String str4 = d17Var.f396974i;
        int i16 = g0Var.field_versionType;
        return new AppBrandRecentTaskInfo(strG0, str, str2, str3, str3, str4, 0, i16, 0, 0L, 0L, w2Var != null && w2Var.G0(str, i16), -1L, 0, 0, 0, false, "", false);
    }

    public boolean R0(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "remove username:%s, versionType:%d", str, Integer.valueOf(i16));
        if (x8.K0(str)) {
            return false;
        }
        g0 g0Var = new g0();
        g0Var.field_recordId = G0(str, i16).hashCode();
        g0Var.field_username = str;
        g0Var.field_versionType = i16;
        if (!delete((ht4.f0) g0Var, false, new String[0])) {
            return true;
        }
        boolean z16 = super.get(g0Var, new String[0]);
        if (!z16) {
            int count = getCount();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "do deleteCommUseRecord cgi, listCount:%d", Integer.valueOf(count));
            new n3(1001, false, i16, 3, 2, str, 1, null, count == 0 ? 1 : 0).j();
            doNotify("single", 5, null);
        }
        return !z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.os.Bundle, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public void x0(LinkedList linkedList, Long l16, boolean z16, int i16, Runnable runnable) {
        Iterator it;
        int i17;
        int i18;
        ?? r66 = 0;
        r66 = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "flushCommonUseList", null);
        long id6 = Thread.currentThread().getId();
        ht4.i0 i0Var = this.f72095d;
        long jB = i0Var.b(id6);
        i0Var.delete("AppBrandCommonUseApp", "", null);
        if (x8.L0(linkedList)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCommonUsedAppStorage", "flushCommonUseList commonUseList is null or 0 size", null);
        } else {
            g0 g0Var = new g0();
            Iterator it5 = linkedList.iterator();
            int i19 = 0;
            while (it5.hasNext()) {
                l07 l07Var = (l07) it5.next();
                if (x8.K0(l07Var.f403640d)) {
                    r66 = 0;
                } else {
                    g0Var.field_recordId = G0(l07Var.f403640d, l07Var.f403642f).hashCode();
                    g0Var.field_username = l07Var.f403640d;
                    g0Var.field_versionType = l07Var.f403642f;
                    Iterator it6 = it5;
                    g0Var.field_updateTime = System.currentTimeMillis();
                    int i26 = i19 + 1;
                    g0Var.field_saveIndex = i19;
                    g0Var.field_appPath = l07Var.f403647n;
                    try {
                        d17 d17Var = l07Var.f403646m;
                        if (d17Var != null) {
                            g0Var.field_commonUseInfo = d17Var.toByteArray();
                            i18 = l07Var.f403646m.f396969d;
                        } else {
                            i18 = -1;
                        }
                        it = it6;
                        i17 = i18;
                    } catch (IOException e16) {
                        it = it6;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandCommonUsedAppStorage", e16, "", new Object[0]);
                        i17 = -1;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "username:%s, version_type:%d, referId:%d, app_path:%s", l07Var.f403640d, Integer.valueOf(l07Var.f403642f), Integer.valueOf(i17), l07Var.f403647n);
                    r66 = 0;
                    i0Var.c("AppBrandCommonUseApp", null, g0Var.convertTo());
                    i19 = i26;
                    it5 = it;
                }
            }
        }
        i0Var.h(jB);
        if (!x8.L0(linkedList)) {
            a3.a(i16, r66, linkedList, new k0(this, z16, l16, runnable));
            return;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "ljd doNotify db clear list", r66);
            doNotify("batch", 3, l16);
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
