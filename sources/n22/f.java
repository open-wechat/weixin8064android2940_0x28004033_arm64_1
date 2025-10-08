package n22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.pigeon.finder.POIFlutterAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f extends co2.h {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f308274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308275c;

    public f(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        this.f308275c = finderFlutterPOIActivity;
        this.f308274b = new WeakReference(finderFlutterPOIActivity);
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        WeakReference weakReference;
        kotlin.jvm.internal.o.g(layout, "layout");
        VASCommonFragment vASCommonFragment = null;
        m2.j("MicroMsg.FinderFlutterPOIActivity", "onDrawerClose", null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) this.f308274b.get();
        if (finderFlutterPOIActivity != null && (weakReference = finderFlutterPOIActivity.f96073q) != null) {
            vASCommonFragment = (VASCommonFragment) weakReference.get();
        }
        ((kq1.a) vVar).t4(vASCommonFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    @Override // co2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(bo2.q r14) {
        /*
            r13 = this;
            java.lang.String r0 = "layout"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = "MicroMsg.FinderFlutterPOIActivity"
            java.lang.String r1 = "onDrawerExpand"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.ref.WeakReference r0 = r13.f308274b
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity r0 = (com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity) r0
            if (r0 != 0) goto L18
            return
        L18:
            n22.l0 r1 = r0.f96077s
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3a
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r1 = r1.f308309n
            if (r1 == 0) goto L2a
            wq4.bh2 r1 = r1.f101686u
            if (r1 == 0) goto L2a
            java.util.LinkedList r2 = r1.getList(r4)
        L2a:
            if (r2 == 0) goto L35
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L33
            goto L35
        L33:
            r1 = r4
            goto L36
        L35:
            r1 = r3
        L36:
            if (r1 != r3) goto L3a
            r1 = r3
            goto L3b
        L3a:
            r1 = r4
        L3b:
            if (r1 == 0) goto L44
            boolean r1 = r0.T
            if (r1 != 0) goto L44
            com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity.T6(r0)
        L44:
            com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity r1 = r13.f308275c
            n22.l0 r2 = r1.f96077s
            if (r2 == 0) goto L51
            boolean r2 = r0.f96089z
            if (r2 != 0) goto L51
            r0.d7(r3)
        L51:
            android.view.View r0 = r1.G
            if (r0 != 0) goto L56
            goto L99
        L56:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r6 = r2.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent"
            java.lang.String r8 = "onDrawerExpand"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setAlpha"
            java.lang.String r12 = "(F)V"
            r5 = r0
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r2 = r2.get(r4)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            r0.setAlpha(r2)
            java.lang.String r6 = "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent"
            java.lang.String r7 = "onDrawerExpand"
            java.lang.String r8 = "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setAlpha"
            java.lang.String r11 = "(F)V"
            r5 = r0
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
        L99:
            di5.q r0 = r1.L
            if (r0 == 0) goto Lbc
            float r2 = r14.getBorderPeek()
            float r14 = r14.getBorderExpand()
            float r2 = r2 - r14
            java.lang.Float r14 = java.lang.Float.valueOf(r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            boolean r1 = r1.f96087y
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object r14 = r0.invoke(r14, r2, r1)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n22.f.c(bo2.q):void");
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        bo2.q qVar;
        WeakReference weakReference;
        kotlin.jvm.internal.o.g(layout, "layout");
        VASCommonFragment vASCommonFragment = null;
        m2.j("MicroMsg.FinderFlutterPOIActivity", "onDrawerOpen", null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        WeakReference weakReference2 = this.f308274b;
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) weakReference2.get();
        if (finderFlutterPOIActivity != null && (weakReference = finderFlutterPOIActivity.f96073q) != null) {
            vASCommonFragment = (VASCommonFragment) weakReference.get();
        }
        ((kq1.a) vVar).d1(vASCommonFragment);
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = (FinderFlutterPOIActivity) weakReference2.get();
        if (finderFlutterPOIActivity2 == null || (qVar = finderFlutterPOIActivity2.F) == null) {
            return;
        }
        qVar.u(false);
    }

    @Override // co2.i
    public void e(bo2.q layout) {
        POIFlutterAPI pOIFlutterAPI;
        kotlin.jvm.internal.o.g(layout, "layout");
        m2.j("MicroMsg.FinderFlutterPOIActivity", "onDrawerPeek", null);
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) this.f308274b.get();
        if (finderFlutterPOIActivity == null) {
            return;
        }
        int i16 = FinderFlutterPOIActivity.f96068v1;
        l0 l0Var = finderFlutterPOIActivity.f96077s;
        if (l0Var != null && (pOIFlutterAPI = l0Var.f308304f) != null) {
            pOIFlutterAPI.scrollToTop(o0.a("scrollToTop"));
        }
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = this.f308275c;
        if (finderFlutterPOIActivity2.f96077s != null && !finderFlutterPOIActivity.f96089z) {
            finderFlutterPOIActivity.d7(false);
        }
        View view = finderFlutterPOIActivity2.G;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent", "onDrawerPeek", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent", "onDrawerPeek", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        di5.q qVar = finderFlutterPOIActivity2.L;
        if (qVar != null) {
        }
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        boolean zB = kotlin.jvm.internal.o.b(source, "onScroll");
        boolean zB2 = kotlin.jvm.internal.o.b(source, "resetTranslation");
        float borderPeek = layout.getBorderPeek() - f16;
        float borderPeek2 = layout.getBorderPeek();
        int i16 = FinderFlutterPOIActivity.f96068v1;
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308275c;
        finderFlutterPOIActivity.getClass();
        float borderExpand = borderPeek2 - layout.getBorderExpand();
        if (borderPeek > 0.0d) {
            float f17 = borderPeek / borderExpand;
            f = f17 >= 0.0f ? f17 : 0.0f;
            if (f > 1.0f) {
                f = 1.0f;
            }
        }
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = (FinderFlutterPOIActivity) this.f308274b.get();
        if (finderFlutterPOIActivity2 != null) {
            FinderFlutterPOIActivity.V6(finderFlutterPOIActivity2, f, zB, zB2);
        }
        if (zB) {
            View view = finderFlutterPOIActivity.G;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1 - f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$CallbackComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            di5.q qVar = finderFlutterPOIActivity.L;
            if (qVar != null) {
            }
        }
    }
}
