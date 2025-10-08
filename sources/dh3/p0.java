package dh3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarSpecialGridView;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.n65;

/* loaded from: classes13.dex */
public final class p0 extends b {

    /* renamed from: d, reason: collision with root package name */
    public final Context f211557d;

    /* renamed from: e, reason: collision with root package name */
    public final n65[] f211558e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f211559f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f211560g;

    /* renamed from: h, reason: collision with root package name */
    public final n0 f211561h;

    /* renamed from: i, reason: collision with root package name */
    public int f211562i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f211563j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211564k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(RadarViewController radarViewController, RadarSpecialGridView radarGridView, Context context) {
        super(radarGridView, context);
        kotlin.jvm.internal.o.g(radarGridView, "radarGridView");
        kotlin.jvm.internal.o.g(context, "context");
        this.f211564k = radarViewController;
        this.f211557d = context;
        this.f211558e = new n65[12];
        this.f211559f = new HashMap();
        this.f211560g = new HashMap();
        this.f211563j = new HashMap();
        this.f211561h = new n0(radarViewController);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(wq4.n65 r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 == 0) goto L26
            java.lang.String r1 = r5.f405437d
            r2 = 0
            if (r1 == 0) goto L11
            boolean r1 = wk5.n0.K(r1)
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = r2
            goto L12
        L11:
            r1 = r0
        L12:
            if (r1 == 0) goto L25
            java.lang.String r1 = r5.f405441h
            if (r1 == 0) goto L21
            boolean r1 = wk5.n0.K(r1)
            if (r1 == 0) goto L1f
            goto L21
        L1f:
            r1 = r2
            goto L22
        L21:
            r1 = r0
        L22:
            if (r1 == 0) goto L25
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L29
            return
        L29:
            kotlin.jvm.internal.o.d(r5)
            java.lang.String r0 = r5.f405437d
            if (r0 != 0) goto L36
            java.lang.String r0 = r5.f405441h
            if (r0 != 0) goto L36
            java.lang.String r0 = ""
        L36:
            com.tencent.mm.plugin.radar.ui.RadarViewController r5 = r4.f211564k
            ch3.w r1 = r5.f145827o
            r2 = 0
            java.lang.String r3 = "radarManager"
            if (r1 == 0) goto L66
            java.util.Map r1 = r1.f23885o
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L60
            ch3.w r5 = r5.f145827o
            if (r5 == 0) goto L5c
            java.util.Map r5 = r5.f23885o
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.o.e(r5, r0)
            r0 = r5
            java.lang.String r0 = (java.lang.String) r0
            goto L60
        L5c:
            kotlin.jvm.internal.o.o(r3)
            throw r2
        L60:
            java.util.HashMap r5 = r4.f211559f
            r5.put(r0, r0)
            return
        L66:
            kotlin.jvm.internal.o.o(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dh3.p0.b(wq4.n65):void");
    }

    public final View c(View view, int i16) throws Resources.NotFoundException {
        View viewInflate;
        if (view == null) {
            viewInflate = View.inflate(this.f211557d, R.layout.cbu, null);
            kotlin.jvm.internal.o.d(viewInflate);
            RadarViewController radarViewController = this.f211564k;
            int i17 = radarViewController.f145833u;
            n0 n0Var = this.f211561h;
            int i18 = n0Var.f211546a + 1;
            n0Var.f211546a = i18;
            viewInflate.setTag(i17, Integer.valueOf(i18));
            viewInflate.setTag(radarViewController.f145834v, n0Var.a());
        } else {
            viewInflate = view;
        }
        View viewFindViewById = viewInflate.findViewById(R.id.lhh);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = viewInflate.findViewById(R.id.lhi);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = viewInflate.findViewById(R.id.lhj);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = viewInflate.findViewById(R.id.lhb);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = viewInflate.findViewById(R.id.lha);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(4);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 7 || i16 % 3 == 1) {
            View viewFindViewById6 = viewInflate.findViewById(R.id.avn);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById7 = viewInflate.findViewById(R.id.ogj);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById7, arrayList7.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById8 = viewInflate.findViewById(R.id.ogj);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById8, arrayList8.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById9 = viewInflate.findViewById(R.id.avn);
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById9, arrayList9.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/radar/ui/RadarViewController$RadarSearchAdapter", "makePlaceHolderView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }
}
