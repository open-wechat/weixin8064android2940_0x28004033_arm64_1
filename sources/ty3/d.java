package ty3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f368113e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f368114f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f368115g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f368116h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f368117i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f368118m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f368119n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f368120o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f368121p;

    public d(FlexibleVideoView flexibleVideoView, float f16, boolean z16, int i16, int i17, View view, g gVar, int i18, int i19, boolean z17) {
        this.f368112d = flexibleVideoView;
        this.f368113e = f16;
        this.f368114f = z16;
        this.f368115g = i16;
        this.f368116h = i17;
        this.f368117i = view;
        this.f368118m = gVar;
        this.f368119n = i18;
        this.f368120o = i19;
        this.f368121p = z17;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1");
        FlexibleVideoView flexibleVideoView = this.f368112d;
        flexibleVideoView.getViewTreeObserver().removeOnPreDrawListener(this);
        int width = flexibleVideoView.getWidth() / 2;
        int height = flexibleVideoView.getHeight() / 2;
        flexibleVideoView.setPivotX(flexibleVideoView.getWidth() / 2.0f);
        flexibleVideoView.setPivotY(flexibleVideoView.getHeight() / 2.0f);
        int width2 = flexibleVideoView.getWidth();
        int height2 = flexibleVideoView.getHeight();
        float width3 = this.f368114f ? (this.f368115g * 1.0f) / (flexibleVideoView.getWidth() / this.f368113e) : (this.f368116h * 1.0f) / width2;
        if (Float.isInfinite(width3)) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1");
            return true;
        }
        View view = this.f368117i;
        view.clearAnimation();
        view.animate().setDuration(300L).setInterpolator(new DecelerateInterpolator(1.2f)).alpha(1.0f).setListener(new b(this.f368118m, view, flexibleVideoView)).setUpdateListener(new c(width3, this.f368112d, this.f368119n, width, this.f368120o, height, this.f368121p, width2, this.f368116h, height2, this.f368115g, this.f368118m));
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1");
        return true;
    }
}
