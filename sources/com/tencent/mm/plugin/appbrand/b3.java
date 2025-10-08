package com.tencent.mm.plugin.appbrand;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class b3 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f72348d;

    /* renamed from: e */
    public final /* synthetic */ ue.x f72349e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandRuntime f72350f;

    public b3(AppBrandRuntime appBrandRuntime, View view, ue.x xVar) {
        this.f72350f = appBrandRuntime;
        this.f72348d = view;
        this.f72349e = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChildViewAdded(android.view.View r7, android.view.View r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/appbrand/AppBrandRuntime$8"
            java.lang.String r1 = "android/view/ViewGroup$OnHierarchyChangeListener"
            java.lang.String r2 = "onChildViewAdded"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r7 = r6.f72350f
            boolean r0 = r7.f70482t
            r1 = 0
            ue.x r2 = r6.f72349e
            if (r0 == 0) goto L4a
            com.tencent.mm.plugin.appbrand.widget.q r0 = r7.f70478r
            int r0 = r0.getChildCount()
            android.view.View r3 = r6.f72348d
            if (r0 > 0) goto L32
            goto L3d
        L32:
            r4 = 1
            int r0 = r0 - r4
            com.tencent.mm.plugin.appbrand.widget.q r5 = r7.f70478r
            android.view.View r0 = r5.getChildAt(r0)
            if (r0 != r3) goto L3d
            goto L3e
        L3d:
            r4 = r1
        L3e:
            if (r4 == 0) goto L4a
            r2.run()
            if (r8 == r3) goto L55
            r7 = 4
            r8.setImportantForAccessibility(r7)
            goto L55
        L4a:
            boolean[] r8 = r2.f372554d
            r8[r1] = r1
            com.tencent.mm.plugin.appbrand.widget.q r7 = r7.f70478r
            r7.f86601g = r1
            r8 = 0
            r7.f86602h = r8
        L55:
            java.lang.String r7 = "com/tencent/mm/plugin/appbrand/AppBrandRuntime$8"
            java.lang.String r8 = "android/view/ViewGroup$OnHierarchyChangeListener"
            java.lang.String r0 = "onChildViewAdded"
            java.lang.String r1 = "(Landroid/view/View;Landroid/view/View;)V"
            ie0.a.h(r6, r7, r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.b3.onChildViewAdded(android.view.View, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003e  */
    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChildViewRemoved(android.view.View r7, android.view.View r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/appbrand/AppBrandRuntime$8"
            java.lang.String r1 = "android/view/ViewGroup$OnHierarchyChangeListener"
            java.lang.String r2 = "onChildViewRemoved"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r7 = r6.f72350f
            boolean r0 = r7.f70482t
            android.view.View r1 = r6.f72348d
            r2 = 0
            if (r0 == 0) goto L41
            com.tencent.mm.plugin.appbrand.widget.q r0 = r7.f70478r
            int r0 = r0.getChildCount()
            if (r0 > 0) goto L30
            goto L3b
        L30:
            com.tencent.mm.plugin.appbrand.widget.q r3 = r7.f70478r
            r4 = 1
            int r0 = r0 - r4
            android.view.View r0 = r3.getChildAt(r0)
            if (r0 != r1) goto L3b
            goto L3c
        L3b:
            r4 = r2
        L3c:
            if (r4 == 0) goto L41
            r8.setImportantForAccessibility(r2)
        L41:
            if (r8 != r1) goto L78
            r7.f70482t = r2
            com.tencent.mm.plugin.appbrand.widget.q r8 = r7.f70478r
            r8.f86601g = r2
            r0 = 0
            r8.f86602h = r0
            r0 = r2
        L4d:
            int r1 = r8.getChildCount()
            if (r0 >= r1) goto L5d
            android.view.View r1 = r8.getChildAt(r0)
            r1.setImportantForAccessibility(r2)
            int r0 = r0 + 1
            goto L4d
        L5d:
            boolean r8 = r7.q0()
            if (r8 != 0) goto L78
            com.tencent.mm.plugin.appbrand.a3 r8 = new com.tencent.mm.plugin.appbrand.a3
            r8.<init>(r6)
            r7.U0()
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r7.d0()
            if (r0 != 0) goto L75
            r7.e1(r8)
            goto L78
        L75:
            r8.run()
        L78:
            java.lang.String r7 = "com/tencent/mm/plugin/appbrand/AppBrandRuntime$8"
            java.lang.String r8 = "android/view/ViewGroup$OnHierarchyChangeListener"
            java.lang.String r0 = "onChildViewRemoved"
            java.lang.String r1 = "(Landroid/view/View;Landroid/view/View;)V"
            ie0.a.h(r6, r7, r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.b3.onChildViewRemoved(android.view.View, android.view.View):void");
    }
}
