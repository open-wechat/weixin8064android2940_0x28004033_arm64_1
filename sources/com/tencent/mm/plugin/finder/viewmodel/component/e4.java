package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class e4 extends uz2.k0 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f4 f126186g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f126187h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderMediaLayout f126188i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f126189m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f126190n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f126191o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f126192p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f126193q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f126194r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f126195s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f126196t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(BaseFinderFeed baseFinderFeed, f4 f4Var, di5.l lVar, FinderMediaLayout finderMediaLayout, float f16, float f17, float f18, float f19, int i16, float f26, float f27, float f28, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, baseFinderFeed);
        this.f126186g = f4Var;
        this.f126187h = lVar;
        this.f126188i = finderMediaLayout;
        this.f126189m = f16;
        this.f126190n = f17;
        this.f126191o = f18;
        this.f126192p = f19;
        this.f126193q = i16;
        this.f126194r = f26;
        this.f126195s = f27;
        this.f126196t = f28;
    }

    @Override // w65.d
    public void a(float f16) {
        float f17 = f16;
        if (Float.isNaN(f16)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerTranslation isNaN percent:" + f17, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerTranslation percent:" + f17, null);
        if (Float.isNaN(f16) || f17 > 1.0f) {
            f17 = 1.0f;
        } else if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        FinderMediaLayout mediaLayout = this.f126188i;
        kotlin.jvm.internal.o.f(mediaLayout, "$mediaLayout");
        float f18 = 1;
        float f19 = f18 - f17;
        float f26 = this.f126193q;
        float f27 = this.f126191o;
        float f28 = f27 > 1.0f ? ((f27 - 1.0f) * f19) + 1.0f : f27 < 1.0f ? 1.0f - ((1.0f - f27) * f19) : 1.0f;
        float f29 = this.f126192p;
        float f36 = f29 > 1.0f ? ((f29 - 1.0f) * f19) + 1.0f : f29 < 1.0f ? 1.0f - ((1.0f - f29) * f19) : 1.0f;
        float f37 = this.f126195s + (f26 * f19);
        float f38 = this.f126196t + (this.f126194r * f19);
        f4 f4Var = this.f126186g;
        f4Var.getClass();
        float f39 = this.f126189m;
        mediaLayout.setPivotX(f39);
        float f46 = this.f126190n;
        mediaLayout.setPivotY(f46);
        mediaLayout.setScaleX(f28);
        mediaLayout.setScaleY(f36);
        mediaLayout.setTranslationX(f37);
        mediaLayout.setTranslationY(f38);
        View view = f4Var.f126302v;
        if (view != null) {
            view.setPivotX(f39);
            view.setPivotY(f46);
            view.setScaleX(f28);
            view.setScaleY(f36);
            view.setTranslationX(f37);
            view.setTranslationY(f38);
        }
        jb0 jb0Var = f4Var.f126294n;
        if (jb0Var != null) {
            jb0Var.f126759f = f19;
            jb0Var.invalidate();
        }
        float f47 = f18 - f19;
        View view2 = f4Var.f126293m;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f47));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view3 = f4Var.f126297q;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f47));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view4 = f4Var.f126298r;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(f47));
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view5 = f4Var.f126299s;
        if (view5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(Float.valueOf(f47));
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view6 = f4Var.f126300t;
        if (view6 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(Float.valueOf(f47));
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view6.setAlpha(((Float) arrayList5.get(0)).floatValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view7 = f4Var.f126301u;
        if (view7 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(Float.valueOf(f47));
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view7.setAlpha(((Float) arrayList6.get(0)).floatValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAnimateVideoviewUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        AppCompatActivity activity = f4Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderBulletUIC) d05.z.f207384a.a(activity).a(FinderBulletUIC.class)).V3(f47);
        if (f17 == 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerTranslation end", null);
            return;
        }
        if (f17 == 1.0f) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerTranslation start", null);
        }
    }

    @Override // uz2.k0, w65.d
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerDetach", null);
        this.f126187h.invoke(this);
        this.f126186g.f126304x = false;
        super.b();
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        boolean z18;
        com.tencent.mm.sdk.platformtools.m2.j("FinderDrawerAnimateListener", "startAnimateToTopAreaWithView workListener onDrawerOpen isOpen:" + z16 + " isBegin:" + z17, null);
        if (z16 || z17) {
            z18 = true;
        } else {
            this.f126187h.invoke(this);
            z18 = false;
        }
        this.f126186g.f126304x = z18;
    }
}
