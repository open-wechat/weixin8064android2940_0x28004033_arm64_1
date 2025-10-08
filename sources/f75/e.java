package f75;

import android.animation.ValueAnimator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes14.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f227153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f227154f;

    public e(WxRefreshLayout wxRefreshLayout, int i16, boolean z16) {
        this.f227152d = wxRefreshLayout;
        this.f227153e = i16;
        this.f227154f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListenerA;
        ValueAnimator valueAnimatorB;
        WxRefreshLayout wxRefreshLayout = this.f227152d;
        if (!wxRefreshLayout.getCommonConfig().f236608j || this.f227153e >= 0) {
            animatorUpdateListenerA = null;
        } else {
            i75.b contentPlugin = wxRefreshLayout.getContentPlugin();
            animatorUpdateListenerA = contentPlugin != null ? contentPlugin.a(wxRefreshLayout.getCValues().f236617b) : null;
            if (animatorUpdateListenerA != null) {
                animatorUpdateListenerA.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
            }
        }
        boolean z16 = this.f227154f;
        d dVar = new d(wxRefreshLayout, z16);
        if (wxRefreshLayout.getCValues().f236617b > 0) {
            valueAnimatorB = wxRefreshLayout.b(0);
        } else {
            if (animatorUpdateListenerA != null || wxRefreshLayout.getCValues().f236617b == 0) {
                wxRefreshLayout.A.b();
                wxRefreshLayout.t(0, false);
                wxRefreshLayout.f200380h.e(m75.b.f303037p);
            } else if (!z16 || !wxRefreshLayout.getCommonConfig().f236606h) {
                valueAnimatorB = wxRefreshLayout.b(0);
            } else if (wxRefreshLayout.getCValues().f236617b >= (-wxRefreshLayout.getFooterConfig().f236639a)) {
                wxRefreshLayout.f200380h.c(m75.b.f303037p);
            } else {
                valueAnimatorB = wxRefreshLayout.b(-wxRefreshLayout.getFooterConfig().f236639a);
            }
            valueAnimatorB = null;
        }
        if (valueAnimatorB != null) {
            valueAnimatorB.addListener(dVar);
        } else {
            dVar.b(null);
        }
    }
}
