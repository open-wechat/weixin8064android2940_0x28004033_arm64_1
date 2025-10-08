package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.yd;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n6 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public View f110150h;

    /* renamed from: i, reason: collision with root package name */
    public View f110151i;

    /* renamed from: m, reason: collision with root package name */
    public View f110152m;

    /* renamed from: n, reason: collision with root package name */
    public View f110153n;

    /* renamed from: o, reason: collision with root package name */
    public View f110154o;

    /* renamed from: p, reason: collision with root package name */
    public View f110155p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f110156q;

    /* renamed from: r, reason: collision with root package name */
    public View f110157r;

    /* renamed from: s, reason: collision with root package name */
    public View f110158s;

    /* renamed from: t, reason: collision with root package name */
    public View f110159t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f110160u;

    /* renamed from: v, reason: collision with root package name */
    public yd f110161v;

    /* renamed from: w, reason: collision with root package name */
    public int f110162w;

    /* renamed from: x, reason: collision with root package name */
    public int f110163x;

    /* renamed from: y, reason: collision with root package name */
    public di5.p f110164y;

    /* renamed from: z, reason: collision with root package name */
    public di5.a f110165z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(Context context) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f110162w = 1;
        this.f110163x = 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dir;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        Context context = this.f111732d;
        int iA = is4.a.a(context, 16.0f);
        rootView.setPadding(iA, iA, iA, is4.a.a(context, 64.0f));
        View viewFindViewById = rootView.findViewById(R.id.fcu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110150h = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.fcv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110151i = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.qpq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110152m = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.qps);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110153n = viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.qpp);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f110154o = viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.qp5);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f110155p = viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.qp7);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f110156q = (TextView) viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.f43381qq4);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f110157r = viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.qq5);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f110158s = viewFindViewById9;
        View viewFindViewById10 = rootView.findViewById(R.id.aa8);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f110159t = viewFindViewById10;
        View viewFindViewById11 = rootView.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f110160u = (TextView) viewFindViewById11;
        View view = this.f110150h;
        if (view == null) {
            kotlin.jvm.internal.o.o("allFansGroup");
            throw null;
        }
        view.setOnClickListener(new g6(this));
        View view2 = this.f110152m;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("superFansAndLevelGroup");
            throw null;
        }
        view2.setOnClickListener(new h6(this));
        View view3 = this.f110157r;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("superFansOnlyGroup");
            throw null;
        }
        view3.setOnClickListener(new i6(this));
        TextView textView = this.f110160u;
        if (textView == null) {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
        textView.setOnClickListener(new j6(this));
        View view4 = this.f110159t;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        view4.setOnClickListener(new k6(this));
        View view5 = this.f110155p;
        if (view5 != null) {
            view5.setOnClickListener(new l6(this));
        } else {
            kotlin.jvm.internal.o.o("selectLevelGroup");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        di5.a aVar = this.f110165z;
        if (aVar != null) {
            aVar.invoke();
        }
        super.r();
    }

    public final void w(boolean z16) {
        if (!z16) {
            View view = this.f110151i;
            if (view == null) {
                kotlin.jvm.internal.o.o("allFansTick");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectAllFans", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectAllFans", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f110162w = 1;
        View view2 = this.f110151i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("allFansTick");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectAllFans", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectAllFans", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        x(false);
        y(false);
    }

    public final void x(boolean z16) {
        if (!z16) {
            View view = this.f110153n;
            if (view == null) {
                kotlin.jvm.internal.o.o("superFansAndLevelTick");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f110154o;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("superFansAndLevelArrow");
                throw null;
            }
            view2.setRotation(-90.0f);
            View view3 = this.f110155p;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("selectLevelGroup");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f110162w = 0;
        View view4 = this.f110153n;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("superFansAndLevelTick");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f110154o;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("superFansAndLevelArrow");
            throw null;
        }
        view5.setRotation(90.0f);
        View view6 = this.f110155p;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("selectLevelGroup");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansAndLevel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f110156q;
        if (textView == null) {
            kotlin.jvm.internal.o.o("selectedLevelDesc");
            throw null;
        }
        textView.setText(this.f110163x + "\u7ea7\u53ca\u4ee5\u4e0a");
        w(false);
        y(false);
    }

    public final void y(boolean z16) {
        if (!z16) {
            View view = this.f110158s;
            if (view == null) {
                kotlin.jvm.internal.o.o("superFansOnlyTick");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansOnly", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansOnly", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f110162w = 2;
        View view2 = this.f110158s;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("superFansOnlyTick");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansOnly", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel", "selectSuperFansOnly", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        x(false);
        w(false);
    }
}
