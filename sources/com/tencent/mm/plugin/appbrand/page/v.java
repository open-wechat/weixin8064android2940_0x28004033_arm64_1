package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.widget.tabbar.AppBrandTabBarItem;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a */
    public static final v f82054a = new v();

    /* renamed from: b */
    public static final ConcurrentHashMap f82055b = new ConcurrentHashMap();

    public final t a(com.tencent.mm.plugin.appbrand.task.v0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        t tVar = (t) f82055b.get(type);
        if (tVar != null) {
            return tVar;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDecorWidgetPreLoader", "obtainInstance: no preloaded, create it [%s]", type.name());
        return new t();
    }

    public final void b(com.tencent.mm.plugin.appbrand.task.v0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDecorWidgetPreLoader", "warmUpAndTryPreload type=" + type, null);
        ConcurrentHashMap concurrentHashMap = f82055b;
        if (concurrentHashMap.get(type) == null) {
            t tVar = new t();
            tVar.d(rd1.b.class);
            tVar.d(rd1.l.class);
            if (type.ordinal() == 0) {
                tVar.d(qe1.t.class);
                tVar.d(com.tencent.mm.plugin.appbrand.ui.b9.class);
                for (int i16 = 0; i16 < 5; i16++) {
                    tVar.d(AppBrandTabBarItem.class);
                }
            }
            concurrentHashMap.put(type, tVar);
        }
    }
}
