package wu3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAnimContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class s0 {

    /* renamed from: v, reason: collision with root package name */
    public static final l0 f417476v = new l0(null);

    /* renamed from: a, reason: collision with root package name */
    public final Context f417477a;

    /* renamed from: b, reason: collision with root package name */
    public String f417478b;

    /* renamed from: c, reason: collision with root package name */
    public m f417479c;

    /* renamed from: d, reason: collision with root package name */
    public uq3.r f417480d;

    /* renamed from: e, reason: collision with root package name */
    public AdLookbookAnimContainer f417481e;

    /* renamed from: f, reason: collision with root package name */
    public MMPAGView f417482f;

    /* renamed from: g, reason: collision with root package name */
    public MMPAGView f417483g;

    /* renamed from: h, reason: collision with root package name */
    public int f417484h;

    /* renamed from: i, reason: collision with root package name */
    public int f417485i;

    /* renamed from: j, reason: collision with root package name */
    public int f417486j;

    /* renamed from: k, reason: collision with root package name */
    public double f417487k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f417488l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f417489m;

    /* renamed from: n, reason: collision with root package name */
    public int f417490n;

    /* renamed from: o, reason: collision with root package name */
    public long f417491o;

    /* renamed from: p, reason: collision with root package name */
    public int f417492p;

    /* renamed from: q, reason: collision with root package name */
    public int f417493q;

    /* renamed from: r, reason: collision with root package name */
    public final o0 f417494r;

    /* renamed from: s, reason: collision with root package name */
    public ValueAnimator f417495s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f417496t;

    /* renamed from: u, reason: collision with root package name */
    public final int f417497u;

    public s0(Context mContext, int i16) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f417477a = mContext;
        this.f417478b = "";
        this.f417488l = true;
        this.f417489m = new Handler(Looper.getMainLooper());
        this.f417492p = Integer.MAX_VALUE;
        this.f417494r = new o0(this);
        this.f417497u = 150;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("clearAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        m2.j("AdLookbookPagAnimLogic", "clearAll", null);
        this.f417489m.removeCallbacksAndMessages(null);
        b();
        e();
        this.f417478b = "";
        this.f417479c = null;
        this.f417480d = null;
        this.f417484h = 0;
        this.f417485i = 0;
        this.f417486j = 0;
        SnsMethodCalculate.markEndTimeMs("clearAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("clearPagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        m2.j("AdLookbookPagAnimLogic", "clearPagView", null);
        try {
            MMPAGView mMPAGView = this.f417482f;
            if (mMPAGView != null) {
                mMPAGView.n();
            }
            MMPAGView mMPAGView2 = this.f417483g;
            if (mMPAGView2 != null) {
                mMPAGView2.n();
            }
        } catch (Throwable th6) {
            pw3.p.c("AdLookbookPagAnimLogic", th6);
        }
        AdLookbookAnimContainer adLookbookAnimContainer = this.f417481e;
        if (adLookbookAnimContainer != null) {
            adLookbookAnimContainer.removeAllViews();
        }
        this.f417482f = null;
        this.f417483g = null;
        ValueAnimator valueAnimator = this.f417495s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f417496t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f417488l = true;
        this.f417487k = 0.0d;
        SnsMethodCalculate.markEndTimeMs("clearPagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        int i16 = this.f417492p;
        SnsMethodCalculate.markEndTimeMs("getMFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        return i16;
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("pausePlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        this.f417489m.removeCallbacksAndMessages(null);
        MMPAGView mMPAGView = this.f417482f;
        if (mMPAGView != null) {
            mMPAGView.getAlpha();
            SnsMethodCalculate.markStartTimeMs("hideThemePagView$default", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            SnsMethodCalculate.markStartTimeMs("hideThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            MMPAGView mMPAGView2 = this.f417482f;
            if (mMPAGView2 != null) {
                ValueAnimator valueAnimator = this.f417495s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.f417496t;
                boolean zIsRunning = valueAnimator2 != null ? valueAnimator2.isRunning() : false;
                m2.j("AdLookbookPagAnimLogic", "hideThemePagView, isAnimRun=" + zIsRunning + ", curAlpha=" + mMPAGView2.getAlpha(), null);
                if (mMPAGView2.getAlpha() > 0.0f && !zIsRunning) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(mMPAGView2.getAlpha(), 0.0f);
                    valueAnimatorOfFloat.setDuration((long) (mMPAGView2.getAlpha() * this.f417497u));
                    valueAnimatorOfFloat.addUpdateListener(new n0(this));
                    m2.j("AdLookbookPagAnimLogic", "do hideThemePagView, duration=" + valueAnimatorOfFloat.getDuration(), null);
                    valueAnimatorOfFloat.start();
                    this.f417496t = valueAnimatorOfFloat;
                }
            }
            SnsMethodCalculate.markEndTimeMs("hideThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            SnsMethodCalculate.markEndTimeMs("hideThemePagView$default", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            if (mMPAGView.f()) {
                m2.j("AdLookbookPagAnimLogic", "doPause themePag, progress=" + this.f417487k, null);
                mMPAGView.n();
                MMPAGView mMPAGView3 = this.f417482f;
                this.f417487k = mMPAGView3 != null ? mMPAGView3.getProgress() : 0.0d;
            }
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("resetFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        m2.j("AdLookbookPagAnimLogic", "clearFrameRate", null);
        this.f417493q = 0;
        this.f417490n = 0;
        this.f417491o = 0L;
        this.f417492p = Integer.MAX_VALUE;
        SnsMethodCalculate.markEndTimeMs("resetFrameRate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }

    public final void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        this.f417490n = i16;
        SnsMethodCalculate.markEndTimeMs("setMFrameCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }

    public final void g(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        MMPAGView mMPAGView = this.f417482f;
        if (mMPAGView != null) {
            if (!z16) {
                mMPAGView.setAlpha(1.0f);
                SnsMethodCalculate.markEndTimeMs("showThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                return;
            }
            ValueAnimator valueAnimator = this.f417496t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.f417495s;
            boolean zIsRunning = valueAnimator2 != null ? valueAnimator2.isRunning() : false;
            m2.j("AdLookbookPagAnimLogic", "showThemePagView, isAnimRun=" + zIsRunning + ", curAlpha=" + mMPAGView.getAlpha(), null);
            if (mMPAGView.getAlpha() < 1.0f && !zIsRunning) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(mMPAGView.getAlpha(), 1.0f);
                valueAnimatorOfFloat.setDuration((long) ((1 - mMPAGView.getAlpha()) * this.f417497u));
                valueAnimatorOfFloat.addUpdateListener(new q0(this));
                m2.j("AdLookbookPagAnimLogic", "do showThemePagView, duration=" + valueAnimatorOfFloat.getDuration(), null);
                valueAnimatorOfFloat.start();
                this.f417495s = valueAnimatorOfFloat;
            }
        }
        SnsMethodCalculate.markEndTimeMs("showThemePagView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
    }
}
