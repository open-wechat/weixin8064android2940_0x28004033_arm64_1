package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.tabbar.AppBrandTabBarItem;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class t extends nd {

    /* renamed from: a */
    public final Class[] f81998a = {rd1.b.class, rd1.n.class, qe1.t.class, AppBrandTabBarItem.class};

    /* renamed from: b */
    public final Class[] f81999b = {cb1.h.class, rd1.l.class, com.tencent.mm.plugin.appbrand.ui.b9.class};

    /* renamed from: c */
    public final s f82000c = new s();

    @Override // com.tencent.mm.plugin.appbrand.page.od
    public View a(Context context, Class clazz) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(clazz, "clazz");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        System.currentTimeMillis();
        View viewA = this.f82000c.a(clazz, b(context, clazz));
        if (viewA == null) {
            viewA = super.a(b(context, clazz), clazz);
        }
        System.currentTimeMillis();
        return viewA;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0064  */
    @Override // com.tencent.mm.plugin.appbrand.page.od
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.Context b(android.content.Context r4, java.lang.Class r5) {
        /*
            r3 = this;
            java.lang.String r0 = "originalContext"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.Class<cb1.i> r0 = cb1.i.class
            boolean r0 = kotlin.jvm.internal.o.b(r0, r5)
            r1 = 0
            if (r0 == 0) goto L23
            java.lang.ThreadLocal r4 = com.tencent.mm.plugin.appbrand.ui.cd.f84403e
            java.lang.Object r4 = r4.get()
            com.tencent.mm.plugin.appbrand.ui.cd r4 = (com.tencent.mm.plugin.appbrand.ui.cd) r4
            int r5 = com.tencent.mm.plugin.appbrand.ui.ia.a(r1)
            r4.setTheme(r5)
            return r4
        L23:
            java.lang.ThreadLocal r0 = com.tencent.mm.plugin.appbrand.ui.r5.f84754a
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 == 0) goto L2d
            r0 = r1
            goto L39
        L2d:
            java.lang.ThreadLocal r0 = com.tencent.mm.plugin.appbrand.ui.r5.f84754a
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L39:
            java.lang.Class[] r2 = r3.f81998a
            if (r0 == 0) goto L48
            boolean r0 = r3.c(r2, r5)
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.appbrand.ui.ha r0 = com.tencent.mm.plugin.appbrand.page.u.b(r4, r1)
            goto L65
        L48:
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 == 0) goto L59
            boolean r0 = r3.c(r2, r5)
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.appbrand.ui.y6 r0 = com.tencent.mm.plugin.appbrand.page.u.a(r4)
            goto L65
        L59:
            boolean r0 = r3.c(r2, r5)
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.appbrand.ui.y6 r0 = com.tencent.mm.plugin.appbrand.page.u.a(r4)
            goto L65
        L64:
            r0 = r4
        L65:
            java.lang.Class[] r1 = r3.f81999b
            boolean r1 = r3.c(r1, r5)
            if (r1 == 0) goto L71
            com.tencent.mm.plugin.appbrand.ui.y6 r0 = com.tencent.mm.plugin.appbrand.page.u.a(r0)
        L71:
            java.lang.String r5 = r5.getCanonicalName()
            android.content.res.Resources r1 = r0.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r1, r4}
            java.lang.String r5 = "MicroMsg.AppBrandDecorWidgetFactoryWC"
            java.lang.String r1 = "getFactoryContextForWidget: clazz [%s] adapted density [%f] original density [%f]"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.t.b(android.content.Context, java.lang.Class):android.content.Context");
    }

    public final boolean c(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (kotlin.jvm.internal.o.b(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public final void d(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewA = super.a(b(context, clazz), clazz);
        if (viewA == null) {
            return;
        }
        s sVar = this.f82000c;
        sVar.getClass();
        HashMap map = sVar.f81978a;
        if (((LinkedList) map.get(clazz)) == null) {
            map.put(clazz, new LinkedList());
        }
        Object obj = map.get(clazz);
        kotlin.jvm.internal.o.d(obj);
        ((LinkedList) obj).addLast(viewA);
    }
}
