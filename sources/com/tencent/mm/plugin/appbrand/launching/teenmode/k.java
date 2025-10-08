package com.tencent.mm.plugin.appbrand.launching.teenmode;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.m3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l44.a0;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f80342a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f80343b = new HashMap();

    public static final void c(String str) {
        if (!(str == null || str.length() == 0) && ((a0) n0.c(a0.class)).isTeenMode()) {
            ((m3) ((z4) n0.c(z4.class))).fa(str, new b(new i(str)));
        }
    }

    public static final void d(String str) {
        if (!(str == null || str.length() == 0) && ((a0) n0.c(a0.class)).isTeenMode()) {
            ((m3) ((z4) n0.c(z4.class))).fa(str, new b(new j(str)));
        }
    }

    public final void a(String str, int i16) {
        if (str == null || str.length() == 0) {
            return;
        }
        HashMap map = f80343b;
        String strB = b(str, i16);
        a aVar = new a();
        o.g(str, "<set-?>");
        aVar.f80332a = str;
        map.put(strB, aVar);
        m2.j("MicroMsg.AppBrandTeenModeReporter", "addCollection %s, %d, %d", str, Integer.valueOf(i16), Integer.valueOf(map.size()));
    }

    public final String b(String str, int i16) {
        return str + ',' + i16;
    }

    public final void e(ArrayList arrayList) {
        f80343b.clear();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) it.next();
                if (appBrandRecentTaskInfo != null) {
                    String str = appBrandRecentTaskInfo.f71954d;
                    if (!(str == null || str.length() == 0)) {
                        int i16 = appBrandRecentTaskInfo.f71956f;
                        m2.j("MicroMsg.AppBrandTeenModeReporter", "getAllCollectionList info: %s, %d", str, Integer.valueOf(i16));
                        f80342a.a(str, i16);
                    }
                }
            }
        }
    }
}
