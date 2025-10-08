package v83;

import ah0.v;
import android.app.Activity;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.multitask.animation.swipeahead.FloatMultiTaskIndicatorView;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final b93.e f380224a;

    /* renamed from: b, reason: collision with root package name */
    public final s83.c f380225b;

    /* renamed from: c, reason: collision with root package name */
    public final c93.g f380226c;

    /* renamed from: d, reason: collision with root package name */
    public FloatMultiTaskIndicatorView f380227d;

    /* renamed from: e, reason: collision with root package name */
    public int f380228e;

    /* renamed from: f, reason: collision with root package name */
    public int f380229f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout.LayoutParams f380230g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f380231h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f380232i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f380233j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f380234k;

    /* renamed from: l, reason: collision with root package name */
    public long f380235l;

    /* renamed from: m, reason: collision with root package name */
    public float f380236m;

    /* renamed from: n, reason: collision with root package name */
    public float f380237n;

    /* renamed from: o, reason: collision with root package name */
    public long f380238o;

    public e(b93.e pageHelper, s83.c pageAdapter, c93.g gVar) {
        o.g(pageHelper, "pageHelper");
        o.g(pageAdapter, "pageAdapter");
        this.f380224a = pageHelper;
        this.f380225b = pageAdapter;
        this.f380226c = gVar;
        this.f380235l = -1L;
        this.f380238o = -1L;
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView = new FloatMultiTaskIndicatorView(pageAdapter.getActivity(), null, 0, 6, null);
        this.f380227d = floatMultiTaskIndicatorView;
        floatMultiTaskIndicatorView.setOnOrientationChangedListener(new a(this));
        boolean z16 = is4.a.B(a3.f181960a) > is4.a.k(a3.f181960a);
        m2.j("MicroMsg.FloatMultiTaskIndicatorController", "updateOrientation, isLandscape:%b", Boolean.valueOf(z16));
        this.f380231h = z16;
        d();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        this.f380230g = layoutParams;
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = this.f380229f;
        layoutParams.rightMargin = this.f380228e;
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView2 = this.f380227d;
        if (floatMultiTaskIndicatorView2 != null) {
            floatMultiTaskIndicatorView2.setLayoutParams(layoutParams);
        }
        Object[] objArr = new Object[2];
        FrameLayout.LayoutParams layoutParams2 = this.f380230g;
        objArr[0] = layoutParams2 != null ? Integer.valueOf(layoutParams2.rightMargin) : null;
        FrameLayout.LayoutParams layoutParams3 = this.f380230g;
        objArr[1] = layoutParams3 != null ? Integer.valueOf(layoutParams3.bottomMargin) : null;
        m2.j("MicroMsg.FloatMultiTaskIndicatorController", "createFloatIndicator layoutParams, right:%s, bottom:%s", objArr);
    }

    public final int a() {
        s83.c cVar = this.f380225b;
        return cVar.b() >= 0 ? cVar.b() : q0.f141682j;
    }

    public final void b() {
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView;
        if (this.f380233j && (floatMultiTaskIndicatorView = this.f380227d) != null) {
            if (floatMultiTaskIndicatorView != null) {
                floatMultiTaskIndicatorView.setVisibility(8);
            }
            this.f380233j = false;
        }
    }

    public void c() {
        m2.j("MicroMsg.FloatMultiTaskIndicatorController", "start FloatIndicatorController", null);
        b();
        this.f380235l = -1L;
        this.f380232i = false;
        this.f380233j = false;
        this.f380234k = false;
        s83.c cVar = this.f380225b;
        if (cVar.g()) {
            cVar.h(new c(this));
            v.V(new d(this));
        }
    }

    public final void d() {
        int iC;
        Activity activity = this.f380225b.getActivity();
        if (activity != null) {
            int i16 = q0.f141673a;
            try {
                iC = nk.c(activity);
            } catch (Exception e16) {
                m2.e("MicroMsg.FloatBallViewConstants", "getNavigationBarHeight exception:%s", e16);
                iC = 0;
            }
            q0.f141682j = iC;
        }
        if (this.f380231h) {
            int i17 = q0.f141678f;
            this.f380229f = -i17;
            this.f380228e = a() - i17;
        } else {
            int i18 = q0.f141678f;
            this.f380228e = -i18;
            this.f380229f = a() - i18;
        }
    }
}
