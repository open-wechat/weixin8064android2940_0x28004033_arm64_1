package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.FinderVideoBanner;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sm implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f127777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderVideoBanner f127778f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f127779g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f127780h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f127781i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f127782m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f127783n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f127784o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f127785p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f127786q;

    public sm(c75.s0 s0Var, FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC, FinderVideoBanner finderVideoBanner, float f16, float f17, float f18, float f19, int i16, float f26, float f27, float f28) {
        this.f127776d = s0Var;
        this.f127777e = finderHorizontalVideoDrawerUIC;
        this.f127778f = finderVideoBanner;
        this.f127779g = f16;
        this.f127780h = f17;
        this.f127781i = f18;
        this.f127782m = f19;
        this.f127783n = i16;
        this.f127784o = f26;
        this.f127785p = f27;
        this.f127786q = f28;
    }

    @Override // w65.d
    public void a(float f16) {
        if (Float.isNaN(f16)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "onDrawerTranslation isNaN percent:" + f16, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "onDrawerTranslation percent:" + f16, null);
        FinderVideoBanner banner = this.f127778f;
        kotlin.jvm.internal.o.f(banner, "$banner");
        float f17 = 1 - f16;
        float f18 = this.f127783n;
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = this.f127777e;
        finderHorizontalVideoDrawerUIC.getClass();
        float f19 = this.f127781i;
        float f26 = f19 > 1.0f ? ((f19 - 1.0f) * f17) + 1.0f : f19 < 1.0f ? 1.0f - ((1.0f - f19) * f17) : 1.0f;
        float f27 = this.f127782m;
        float f28 = f27 > 1.0f ? ((f27 - 1.0f) * f17) + 1.0f : f27 < 1.0f ? 1.0f - ((1.0f - f27) * f17) : 1.0f;
        float f29 = this.f127785p + (f18 * f17);
        float f36 = this.f127786q + (this.f127784o * f17);
        banner.setPivotX(this.f127779g);
        banner.setPivotY(this.f127780h);
        banner.setScaleX(f26);
        banner.setScaleY(f28);
        banner.setTranslationX(f29);
        banner.setTranslationY(f36);
        if (0.0f <= f17 && f17 <= 0.6f) {
            AppCompatActivity activity = finderHorizontalVideoDrawerUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            float f37 = 1.0f - (f17 / 0.6f);
            ((FinderBulletUIC) d05.z.f207384a.a(activity).a(FinderBulletUIC.class)).V3(f37);
            c75.s0 s0Var = finderHorizontalVideoDrawerUIC.f125555i;
            if (s0Var != null) {
                float borderClose = (finderHorizontalVideoDrawerUIC.D3().getBorderClose() - finderHorizontalVideoDrawerUIC.D3().getF124081f()) - finderHorizontalVideoDrawerUIC.D3().getTranslation();
                View viewN = s0Var.n(R.id.kp7);
                if (viewN != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(f37));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewN.setTranslationY(-borderClose);
                }
                View viewN2 = s0Var.n(R.id.f41053ee3);
                if (viewN2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(f37));
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewN2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewN2.setTranslationY(-borderClose);
                }
            }
        }
        if (0.6f <= f17 && f17 <= 1.0f) {
            float f38 = (f17 - 0.6f) / 0.4f;
            View viewE3 = finderHorizontalVideoDrawerUIC.E3();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(f38));
            Collections.reverse(arrayList3);
            ie0.a.d(viewE3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewE3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            finderHorizontalVideoDrawerUIC.F3().setAlpha(f38);
            View view = (View) ((oh5.n) finderHorizontalVideoDrawerUIC.f125559p).getValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(f38));
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "handleDrawerTranslation", "(Landroid/view/View;FFFFFFFFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) throws JSONException {
        if (z16) {
            return;
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) this.f127776d.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.v("horizontalVideoAnimClose");
        }
        this.f127777e.K3();
    }
}
