package f75;

import android.animation.ValueAnimator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes14.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f227147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f227148f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f227149g;

    public c(WxRefreshLayout wxRefreshLayout, float f16, int i16, boolean z16) {
        this.f227146d = wxRefreshLayout;
        this.f227147e = f16;
        this.f227148f = i16;
        this.f227149g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRefreshLayout wxRefreshLayout = this.f227146d;
        if (wxRefreshLayout.f200380h.f309331c == m75.b.f303044w) {
            n75.f fVar = wxRefreshLayout.A;
            fVar.b();
            wxRefreshLayout.getCValues().f236626k = wxRefreshLayout.getMeasuredWidth() / 2.0f;
            wxRefreshLayout.f200380h.e(m75.b.f303039r);
            float f16 = wxRefreshLayout.getHeaderConfig().f236643a == 0 ? wxRefreshLayout.getHeaderConfig().f236646d : wxRefreshLayout.getHeaderConfig().f236643a;
            float f17 = this.f227147e;
            if (f17 < 10.0f) {
                f17 *= f16;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(wxRefreshLayout.getCValues().f236617b, (int) f17);
            valueAnimatorOfInt.setDuration(this.f227148f);
            valueAnimatorOfInt.setInterpolator(new j75.a(0));
            boolean z16 = this.f227149g;
            valueAnimatorOfInt.addUpdateListener(new a(wxRefreshLayout, z16));
            valueAnimatorOfInt.addListener(new b(wxRefreshLayout, z16));
            valueAnimatorOfInt.start();
            fVar.f309351e = valueAnimatorOfInt;
        }
    }
}
