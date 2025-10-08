package com.tencent.mm.view.refreshLayout;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import f75.i;
import g4.h0;
import g4.i0;
import g4.l0;
import g4.m0;
import g75.c;
import g75.d;
import i75.b;
import i75.e;
import i75.f;
import i75.g;
import i75.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n75.a;
import n75.j;
import r75.a0;

@Metadata(d1 = {"\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B#\b\u0016\u0012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001\u0012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001\u00a2\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001B*\b\u0016\u0012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001\u0012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001\u0012\u0007\u0010\u008b\u0001\u001a\u00020\n\u00a2\u0006\u0006\b\u0089\u0001\u0010\u008c\u0001J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006J\u0010\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0006J\b\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010\"\u001a\u0004\u0018\u00010!R$\u0010)\u001a\u0004\u0018\u00010!8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00105\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010]\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010e\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0084\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001\u00a8\u0006\u008d\u0001"}, d2 = {"Lcom/tencent/mm/view/refreshLayout/WxRefreshLayout;", "Landroid/view/ViewGroup;", "Li75/f;", "Lg4/l0;", "Lg4/h0;", "", "", "isEnableLoadMode", "Loh5/f0;", "setEnableLoadMode", "", "getNestedScrollAxes", "enabled", "setNestedScrollingEnabled", "Lcom/tencent/mm/sdk/platformtools/q3;", "getMainHandler", "Landroid/view/animation/Interpolator;", "getInterpolator", "Ln75/f;", "getAnimHelper", "triggerLoadMoreEvent", "setDirectLoadingState", "isSilence", "setLoadingState", "isAutoRefresh", "setRefreshingState", "getLayout", "Lm75/b;", "getState", "Li75/d;", "getRefreshHeader", "Li75/c;", "getLoadMoreFooter", "Li75/b;", "getContentView", "d", "Li75/b;", "getContentPlugin", "()Li75/b;", "setContentPlugin", "(Li75/b;)V", "contentPlugin", "Li75/g;", "e", "Li75/g;", "getHeaderPlugin", "()Li75/g;", "setHeaderPlugin", "(Li75/g;)V", "headerPlugin", "f", "getFooterPlugin", "setFooterPlugin", "footerPlugin", "Lg75/a;", "i", "Lg75/a;", "getCommonConfig", "()Lg75/a;", "setCommonConfig", "(Lg75/a;)V", "commonConfig", "Lg75/d;", "m", "Lg75/d;", "getHeaderConfig", "()Lg75/d;", "setHeaderConfig", "(Lg75/d;)V", "headerConfig", "Lg75/c;", "n", "Lg75/c;", "getFooterConfig", "()Lg75/c;", "setFooterConfig", "(Lg75/c;)V", "footerConfig", "Lg75/b;", "o", "Lg75/b;", "getCValues", "()Lg75/b;", "setCValues", "(Lg75/b;)V", "cValues", "Lk75/c;", "p", "Lk75/c;", "getOnSimpleAction", "()Lk75/c;", "setOnSimpleAction", "(Lk75/c;)V", "onSimpleAction", "Lk75/d;", "q", "Lk75/d;", "getOnMultiAction", "()Lk75/d;", "setOnMultiAction", "(Lk75/d;)V", "onMultiAction", "Li75/a;", "r", "Li75/a;", "getOverScrollCallback", "()Li75/a;", "setOverScrollCallback", "(Li75/a;)V", "overScrollCallback", "Li75/h;", "s", "Li75/h;", "getScrollBoundaryDecider", "()Li75/h;", "setScrollBoundaryDecider", "(Li75/h;)V", "scrollBoundaryDecider", "Landroid/widget/Scroller;", "t", "Landroid/widget/Scroller;", "getScroller", "()Landroid/widget/Scroller;", "setScroller", "(Landroid/widget/Scroller;)V", "scroller", "G", "Z", "getNotDispatchToParent", "()Z", "setNotDispatchToParent", "(Z)V", "notDispatchToParent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class WxRefreshLayout extends ViewGroup implements f, l0, h0, a0 {
    public static final /* synthetic */ int H = 0;
    public final n75.f A;
    public int B;
    public boolean C;
    public final int[] D;
    public final i0 E;
    public final m0 F;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean notDispatchToParent;

    /* renamed from: d, reason: from kotlin metadata */
    public b contentPlugin;

    /* renamed from: e, reason: from kotlin metadata */
    public g headerPlugin;

    /* renamed from: f, reason: from kotlin metadata */
    public g footerPlugin;

    /* renamed from: g */
    public final e f200379g;

    /* renamed from: h */
    public final a f200380h;

    /* renamed from: i, reason: from kotlin metadata */
    public g75.a commonConfig;

    /* renamed from: m, reason: from kotlin metadata */
    public d headerConfig;

    /* renamed from: n, reason: from kotlin metadata */
    public c footerConfig;

    /* renamed from: o, reason: from kotlin metadata */
    public g75.b cValues;

    /* renamed from: p, reason: from kotlin metadata */
    public k75.c onSimpleAction;

    /* renamed from: q, reason: from kotlin metadata */
    public k75.d onMultiAction;

    /* renamed from: r, reason: from kotlin metadata */
    public i75.a overScrollCallback;

    /* renamed from: s, reason: from kotlin metadata */
    public h scrollBoundaryDecider;

    /* renamed from: t, reason: from kotlin metadata */
    public Scroller scroller;

    /* renamed from: u */
    public VelocityTracker f200390u;

    /* renamed from: v */
    public Interpolator f200391v;

    /* renamed from: w */
    public final q3 f200392w;

    /* renamed from: x */
    public final ViewGroup.MarginLayoutParams f200393x;

    /* renamed from: y */
    public MotionEvent f200394y;

    /* renamed from: z */
    public final j f200395z;

    public WxRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200379g = new n75.h(this);
        a aVar = new a(this);
        this.f200380h = aVar;
        this.f200392w = new q3(Looper.getMainLooper());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        this.f200393x = marginLayoutParams;
        this.f200395z = new j(this, aVar, marginLayoutParams);
        this.A = new n75.f(this, aVar);
        this.D = new int[2];
        this.E = new i0(this);
        this.F = new m0(this);
        m(attributeSet);
    }

    public static /* synthetic */ void y(WxRefreshLayout wxRefreshLayout, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyRefreshStart");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        wxRefreshLayout.x(z16);
    }

    public f B(int i16) {
        if (i16 == getFooterConfig().f236639a) {
            return this;
        }
        m75.a aVar = getFooterConfig().f236640b;
        m75.a aVar2 = m75.a.f303030h;
        if (aVar.a(aVar2)) {
            getFooterConfig().f236639a = i16;
            if (this.footerPlugin != null && getCValues().f236636u && getFooterConfig().f236640b.f303033b) {
                g gVar = this.footerPlugin;
                if (gVar != null) {
                    m75.c spinnerStyle = gVar.getSpinnerStyle();
                    if (spinnerStyle != m75.c.f303057e) {
                        spinnerStyle.getClass();
                        View view = gVar.getView();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : this.f200393x;
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((getFooterConfig().f236639a - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                        int i17 = marginLayoutParams.leftMargin;
                        int measuredHeight = (marginLayoutParams.topMargin + getMeasuredHeight()) - (spinnerStyle != m75.c.f303054b ? getFooterConfig().f236639a : 0);
                        view.layout(i17, measuredHeight, view.getMeasuredWidth() + i17, view.getMeasuredHeight() + measuredHeight);
                    }
                    float f16 = getFooterConfig().f236641c < 10.0f ? getFooterConfig().f236639a * getFooterConfig().f236641c : getFooterConfig().f236641c;
                    c footerConfig = getFooterConfig();
                    footerConfig.getClass();
                    footerConfig.f236640b = aVar2;
                    gVar.g(this.f200379g, getFooterConfig().f236639a, (int) f16);
                }
            } else {
                c footerConfig2 = getFooterConfig();
                m75.a aVar3 = m75.a.f303029g;
                footerConfig2.getClass();
                footerConfig2.f236640b = aVar3;
            }
        }
        return this;
    }

    public f D(i75.c footer) {
        o.g(footer, "footer");
        g gVar = this.footerPlugin;
        if (gVar != null) {
            super.removeView(gVar.getView());
        }
        this.footerPlugin = footer;
        getCValues().f236621f = false;
        getCValues().f236638w = false;
        c footerConfig = getFooterConfig();
        m75.a aVar = m75.a.f303025c;
        footerConfig.getClass();
        footerConfig.f236640b = aVar;
        getCommonConfig().f236602d = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        g gVar2 = this.footerPlugin;
        if (gVar2 != null) {
            if (gVar2.getSpinnerStyle().f303058a) {
                super.addView(gVar2.getView(), getChildCount(), marginLayoutParams);
            } else {
                super.addView(gVar2.getView(), 0, marginLayoutParams);
            }
        }
        return this;
    }

    public f E(boolean z16) {
        a aVar = this.f200380h;
        if (aVar.b() && z16) {
            l();
        } else if (aVar.a() && z16) {
            h();
        } else if (getCValues().f236637v != z16) {
            getCValues().f236637v = z16;
            g gVar = this.footerPlugin;
            if (gVar instanceof i75.c) {
                o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.view.refreshLayout.interfaces.IRefreshFooter");
                if (((i75.c) gVar).a(z16)) {
                    getCValues().f236638w = true;
                    if (getCValues().f236637v && getCommonConfig().f236606h && getCValues().f236617b > 0) {
                        g gVar2 = this.footerPlugin;
                        if ((gVar2 != null ? gVar2.getSpinnerStyle() : null) == m75.c.f303054b && n(getCommonConfig().f236602d) && p(getCommonConfig().f236601c, this.headerPlugin)) {
                            g gVar3 = this.footerPlugin;
                            View view = gVar3 != null ? gVar3.getView() : null;
                            if (view != null) {
                                view.setTranslationY(getCValues().f236617b);
                            }
                        }
                    }
                } else {
                    getCValues().f236638w = false;
                }
            }
        }
        return this;
    }

    public f F(i75.d header) {
        o.g(header, "header");
        g gVar = this.headerPlugin;
        if (gVar != null) {
            super.removeView(gVar.getView());
        }
        this.headerPlugin = header;
        getCommonConfig().f236601c = true;
        d headerConfig = getHeaderConfig();
        m75.a aVar = m75.a.f303025c;
        headerConfig.getClass();
        headerConfig.f236644b = aVar;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        g gVar2 = this.headerPlugin;
        if (gVar2 != null) {
            if (gVar2.getSpinnerStyle().f303058a) {
                super.addView(gVar2.getView(), getChildCount(), marginLayoutParams);
            } else {
                super.addView(gVar2.getView(), 0, marginLayoutParams);
            }
        }
        return this;
    }

    public final boolean G(float f16) {
        b bVar;
        if (f16 == 0.0f) {
            f16 = getCValues().f236632q;
        }
        if (Build.VERSION.SDK_INT > 27 && (bVar = this.contentPlugin) != null) {
            if (getScaleY() == -1.0f) {
                if (((o75.b) bVar).f317254m.getScaleY() == -1.0f) {
                    f16 = -f16;
                }
            }
        }
        n75.f fVar = this.A;
        if (f16 > 0.0f && this.notDispatchToParent) {
            fVar.d(f16, true);
            return true;
        }
        if (Math.abs(f16) > getCValues().f236619d) {
            float f17 = getCValues().f236617b * f16;
            a aVar = this.f200380h;
            if (f17 < 0.0f) {
                if (aVar.b() || aVar.a() || (getCValues().f236617b < 0 && getCValues().f236637v)) {
                    fVar.d(f16, false);
                    return true;
                }
                if (aVar.f309330b.f303053i) {
                    return true;
                }
            }
            if ((f16 < 0.0f && ((getCommonConfig().f236610l && (getCommonConfig().f236602d || getCommonConfig().f236611m)) || ((aVar.a() && getCValues().f236617b >= 0) || (getCommonConfig().f236603e && n(getCommonConfig().f236602d))))) || (f16 > 0.0f && ((getCommonConfig().f236610l && getCommonConfig().f236601c) || getCommonConfig().f236611m || (aVar.b() && getCValues().f236617b <= 0)))) {
                getCValues().f236633r = false;
                getScroller().fling(0, 0, 0, (int) (-f16), 0, 0, -2147483647, Integer.MAX_VALUE);
                getScroller().computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public final ValueAnimator b(int i16) {
        Interpolator interpolator = this.f200391v;
        if (interpolator != null) {
            return this.A.a(i16, 0, interpolator, getCommonConfig().f236600b);
        }
        o.o("reboundInterpolator");
        throw null;
    }

    public boolean c() {
        return d(getCValues().f236636u ? 0 : 400, getCommonConfig().f236600b, (getHeaderConfig().f236645c + getHeaderConfig().f236646d) / 2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0114  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void computeScroll() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.refreshLayout.WxRefreshLayout.computeScroll():void");
    }

    public final boolean d(int i16, int i17, float f16, boolean z16) {
        a aVar = this.f200380h;
        if (!(aVar.f309330b == m75.b.f303037p) || !n(getCommonConfig().f236601c)) {
            return false;
        }
        f75.c cVar = new f75.c(this, f16, i17, z16);
        aVar.d(m75.b.f303044w);
        if (i16 > 0) {
            this.f200392w.postDelayed(cVar, i16);
            return true;
        }
        cVar.run();
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.E.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.E.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.E.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.E.e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        g gVar;
        o.g(event, "event");
        int actionMasked = event.getActionMasked();
        int i16 = 0;
        boolean z16 = actionMasked == 6;
        int actionIndex = z16 ? event.getActionIndex() : -1;
        int pointerCount = event.getPointerCount();
        float x16 = 0.0f;
        float y16 = 0.0f;
        for (int i17 = 0; i17 < pointerCount; i17++) {
            if (actionIndex != i17) {
                x16 += event.getX(i17);
                y16 += event.getY(i17);
            }
        }
        if (z16) {
            pointerCount--;
        }
        float f16 = pointerCount;
        float f17 = x16 / f16;
        float f18 = y16 / f16;
        if ((actionMasked == 6 || actionMasked == 5) && getCValues().f236629n) {
            getCValues().f236625j += f18 - getCValues().f236627l;
        }
        getCValues().f236626k = f17;
        getCValues().f236627l = f18;
        if (this.C) {
            int i18 = this.B;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(event);
            if (actionMasked == 2 && i18 == this.B) {
                int i19 = (int) getCValues().f236626k;
                int width = getWidth();
                float f19 = getCValues().f236626k / (width != 0 ? width : 1);
                if (n(getCommonConfig().f236601c) && getCValues().f236617b > 0) {
                    g gVar2 = this.headerPlugin;
                    if (gVar2 != null && gVar2.d()) {
                        gVar2.c(f19, i19, width);
                    }
                } else if (n(getCommonConfig().f236602d) && getCValues().f236617b < 0 && (gVar = this.footerPlugin) != null && gVar.d()) {
                    gVar.c(f19, i19, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (!isEnabled() || (!(getCommonConfig().f236601c || getCommonConfig().f236602d || getCommonConfig().f236611m) || q())) {
            return super.dispatchTouchEvent(event);
        }
        if (!this.A.c(actionMasked)) {
            a aVar = this.f200380h;
            if (!aVar.f309330b.f303052h && ((!aVar.a() || !getCommonConfig().f236615q) && (!aVar.b() || !getCommonConfig().f236614p))) {
                if (actionMasked == 0) {
                    getCValues().f236632q = 0;
                    VelocityTracker velocityTracker = this.f200390u;
                    if (velocityTracker == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    velocityTracker.addMovement(event);
                    getScroller().forceFinished(true);
                    getCValues().f236624i = f17;
                    getCValues().f236625j = f18;
                    getCValues().f236622g = 0;
                    getCValues().f236623h = getCValues().f236617b;
                    getCValues().f236629n = false;
                    getCValues().f236631p = false;
                    getCValues().f236630o = super.dispatchTouchEvent(event);
                    b bVar = this.contentPlugin;
                    if (bVar != null) {
                        o75.b bVar2 = (o75.b) bVar;
                        PointF pointF = new PointF(event.getX(), event.getY());
                        View view = bVar2.f317254m;
                        pointF.offset(-view.getLeft(), -view.getTop());
                        View view2 = bVar2.f317253i;
                        if (view2 != view) {
                            View viewD = bVar2.d(view, pointF, view2);
                            o.g(viewD, "<set-?>");
                            bVar2.f317253i = viewD;
                        }
                        View view3 = bVar2.f317253i;
                        n75.g gVar3 = bVar2.f317249e;
                        if (view3 == view) {
                            gVar3.f309352a = null;
                        } else {
                            gVar3.f309352a = pointF;
                        }
                    }
                    return true;
                }
                j jVar = this.f200395z;
                if (actionMasked == 1) {
                    VelocityTracker velocityTracker2 = this.f200390u;
                    if (velocityTracker2 == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    velocityTracker2.addMovement(event);
                    VelocityTracker velocityTracker3 = this.f200390u;
                    if (velocityTracker3 == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    velocityTracker3.computeCurrentVelocity(1000, getCValues().f236620e);
                    g75.b cValues = getCValues();
                    VelocityTracker velocityTracker4 = this.f200390u;
                    if (velocityTracker4 == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    cValues.f236632q = (int) velocityTracker4.getYVelocity();
                    G(0.0f);
                    getCValues().f236628m = 0;
                    MotionEvent motionEvent = this.f200394y;
                    if (motionEvent != null) {
                        motionEvent.recycle();
                        this.f200394y = null;
                        long eventTime = event.getEventTime();
                        MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, actionMasked, getCValues().f236624i, f18, 0);
                        super.dispatchTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    jVar.b();
                    if (getCValues().f236629n) {
                        getCValues().f236629n = false;
                        return true;
                    }
                } else if (actionMasked == 2) {
                    float f26 = f17 - getCValues().f236624i;
                    float f27 = f18 - getCValues().f236625j;
                    VelocityTracker velocityTracker5 = this.f200390u;
                    if (velocityTracker5 == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    velocityTracker5.addMovement(event);
                    b bVar3 = this.contentPlugin;
                    if (bVar3 != null) {
                        if (!getCValues().f236629n && !getCValues().f236631p && getCValues().f236628m != 1) {
                            if (getCValues().f236628m == 2 || (Math.abs(f27) >= getCValues().f236618c && Math.abs(f26) < Math.abs(f27))) {
                                getCValues().f236628m = 2;
                                if (f27 > 0.0f && (getCValues().f236617b < 0 || ((getCommonConfig().f236611m || getCommonConfig().f236601c) && ((o75.b) bVar3).c()))) {
                                    getCValues().f236629n = true;
                                    getCValues().f236625j = f18 - getCValues().f236618c;
                                } else if (f27 < 0.0f && (getCValues().f236617b > 0 || ((getCommonConfig().f236611m || getCommonConfig().f236602d) && ((aVar.a() && getCValues().f236621f) || ((o75.b) bVar3).b())))) {
                                    getCValues().f236629n = true;
                                    getCValues().f236625j = getCValues().f236618c + f18;
                                }
                                if (getCValues().f236629n) {
                                    f27 = f18 - getCValues().f236625j;
                                    if (getCValues().f236630o) {
                                        event.setAction(3);
                                        super.dispatchTouchEvent(event);
                                    }
                                    aVar.e((getCValues().f236617b > 0 || (getCValues().f236617b == 0 && f27 > 0.0f)) ? m75.b.f303039r : m75.b.f303041t);
                                    ViewParent parent = getParent();
                                    if (parent instanceof ViewGroup) {
                                        parent.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            } else if (Math.abs(f26) >= getCValues().f236618c && Math.abs(f26) > Math.abs(f27) && getCValues().f236628m != 2) {
                                getCValues().f236628m = 1;
                            }
                        }
                        if (getCValues().f236629n) {
                            int i26 = ((int) f27) + getCValues().f236623h;
                            if ((aVar.f309331c.f303048d && (i26 < 0 || getCValues().f236622g < 0)) || (aVar.f309331c.f303049e && (i26 > 0 || getCValues().f236622g > 0))) {
                                getCValues().f236622g = i26;
                                long eventTime2 = event.getEventTime();
                                if (this.f200394y == null) {
                                    MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime2, eventTime2, 0, getCValues().f236624i + f26, getCValues().f236625j, 0);
                                    this.f200394y = motionEventObtain2;
                                    super.dispatchTouchEvent(motionEventObtain2);
                                }
                                MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime2, eventTime2, 2, getCValues().f236624i + f26, getCValues().f236625j + i26, 0);
                                super.dispatchTouchEvent(motionEventObtain3);
                                if (getCValues().f236621f && f27 > getCValues().f236618c && getCValues().f236617b < 0) {
                                    getCValues().f236621f = false;
                                }
                                if (i26 > 0 && ((getCommonConfig().f236611m || getCommonConfig().f236601c) && ((o75.b) bVar3).c())) {
                                    getCValues().f236627l = f18;
                                    getCValues().f236625j = getCValues().f236627l;
                                    getCValues().f236623h = 0;
                                    aVar.e(m75.b.f303039r);
                                } else if (i26 >= 0 || !((getCommonConfig().f236611m || getCommonConfig().f236602d) && ((o75.b) bVar3).b())) {
                                    i16 = i26;
                                } else {
                                    getCValues().f236627l = f18;
                                    getCValues().f236625j = getCValues().f236627l;
                                    getCValues().f236623h = 0;
                                    aVar.e(m75.b.f303041t);
                                }
                                m75.b bVar4 = aVar.f309331c;
                                if ((bVar4.f303048d && i16 < 0) || (bVar4.f303049e && i16 > 0)) {
                                    if (getCValues().f236617b != 0) {
                                        u(0.0f);
                                    }
                                    return true;
                                }
                                if (this.f200394y != null) {
                                    this.f200394y = null;
                                    motionEventObtain3.setAction(3);
                                    super.dispatchTouchEvent(motionEventObtain3);
                                }
                                motionEventObtain3.recycle();
                                i26 = i16;
                            }
                            u(i26);
                            return true;
                        }
                        if (getCValues().f236621f && f27 > getCValues().f236618c && getCValues().f236617b < 0) {
                            getCValues().f236621f = false;
                        }
                    }
                } else if (actionMasked == 3) {
                    VelocityTracker velocityTracker6 = this.f200390u;
                    if (velocityTracker6 == null) {
                        o.o("velocityTracker");
                        throw null;
                    }
                    velocityTracker6.clear();
                    getCValues().f236628m = 0;
                    MotionEvent motionEvent2 = this.f200394y;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.f200394y = null;
                        long eventTime3 = event.getEventTime();
                        MotionEvent motionEventObtain4 = MotionEvent.obtain(eventTime3, eventTime3, actionMasked, getCValues().f236624i, f18, 0);
                        super.dispatchTouchEvent(motionEventObtain4);
                        motionEventObtain4.recycle();
                    }
                    jVar.b();
                    if (getCValues().f236629n) {
                        getCValues().f236629n = false;
                        return true;
                    }
                }
                return super.dispatchTouchEvent(event);
            }
        }
        return false;
    }

    public f f(boolean z16) {
        int iMin = z16 ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - getCValues().f236635t))), 300) << 16 : 0;
        int i16 = iMin >> 16;
        int i17 = (iMin << 16) >> 16;
        f75.f fVar = new f75.f(this, i16, false, z16);
        if (i17 > 0) {
            this.f200392w.postDelayed(fVar, i17);
        } else {
            fVar.run();
        }
        return this;
    }

    /* renamed from: getAnimHelper, reason: from getter */
    public final n75.f getA() {
        return this.A;
    }

    public final g75.b getCValues() {
        g75.b bVar = this.cValues;
        if (bVar != null) {
            return bVar;
        }
        o.o("cValues");
        throw null;
    }

    public final g75.a getCommonConfig() {
        g75.a aVar = this.commonConfig;
        if (aVar != null) {
            return aVar;
        }
        o.o("commonConfig");
        throw null;
    }

    public final b getContentPlugin() {
        return this.contentPlugin;
    }

    public final b getContentView() {
        return this.contentPlugin;
    }

    public final c getFooterConfig() {
        c cVar = this.footerConfig;
        if (cVar != null) {
            return cVar;
        }
        o.o("footerConfig");
        throw null;
    }

    public final g getFooterPlugin() {
        return this.footerPlugin;
    }

    public final d getHeaderConfig() {
        d dVar = this.headerConfig;
        if (dVar != null) {
            return dVar;
        }
        o.o("headerConfig");
        throw null;
    }

    public final g getHeaderPlugin() {
        return this.headerPlugin;
    }

    public final Interpolator getInterpolator() {
        Interpolator interpolator = this.f200391v;
        if (interpolator != null) {
            return interpolator;
        }
        o.o("reboundInterpolator");
        throw null;
    }

    public ViewGroup getLayout() {
        return this;
    }

    public i75.c getLoadMoreFooter() {
        g gVar = this.footerPlugin;
        if (gVar instanceof i75.c) {
            return (i75.c) gVar;
        }
        return null;
    }

    /* renamed from: getMainHandler, reason: from getter */
    public final q3 getF200392w() {
        return this.f200392w;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.F;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public final boolean getNotDispatchToParent() {
        return this.notDispatchToParent;
    }

    public final k75.d getOnMultiAction() {
        return this.onMultiAction;
    }

    public final k75.c getOnSimpleAction() {
        return this.onSimpleAction;
    }

    public final i75.a getOverScrollCallback() {
        return this.overScrollCallback;
    }

    public i75.d getRefreshHeader() {
        g gVar = this.headerPlugin;
        if (gVar instanceof i75.d) {
            return (i75.d) gVar;
        }
        return null;
    }

    public final h getScrollBoundaryDecider() {
        return this.scrollBoundaryDecider;
    }

    public final Scroller getScroller() {
        Scroller scroller = this.scroller;
        if (scroller != null) {
            return scroller;
        }
        o.o("scroller");
        throw null;
    }

    public m75.b getState() {
        return this.f200380h.f309330b;
    }

    public f h() {
        int iMin = Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - getCValues().f236635t))), 300) << 16;
        int i16 = iMin >> 16;
        int i17 = (iMin << 16) >> 16;
        f75.f fVar = new f75.f(this, i16, true, true);
        if (i17 > 0) {
            this.f200392w.postDelayed(fVar, i17);
        } else {
            fVar.run();
        }
        return this;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.E.h(0);
    }

    public final f i(int i16, boolean z16, boolean z17) {
        int i17 = i16 >> 16;
        int i18 = (i16 << 16) >> 16;
        f75.g gVar = new f75.g(this, i17, z17, z16);
        if (i18 > 0) {
            this.f200392w.postDelayed(gVar, i18);
        } else {
            gVar.run();
        }
        return this;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getCommonConfig().f236613o && (getCommonConfig().f236611m || getCommonConfig().f236601c || getCommonConfig().f236602d);
    }

    public f k(boolean z16) {
        if (z16) {
            i(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - getCValues().f236635t))), 300) << 16, true, false);
        } else {
            i(0, false, false);
        }
        return this;
    }

    public f l() {
        i(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - getCValues().f236635t))), 300) << 16, true, true);
        return this;
    }

    public final void m(AttributeSet attributeSet) {
        setScroller(new Scroller(getContext()));
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        o.f(velocityTrackerObtain, "obtain(...)");
        this.f200390u = velocityTrackerObtain;
        this.f200391v = new j75.a(0);
        g75.b bVar = new g75.b();
        Context context = getContext();
        o.f(context, "getContext(...)");
        bVar.f236616a = context.getResources().getDisplayMetrics().heightPixels;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        bVar.f236618c = viewConfiguration.getScaledTouchSlop();
        bVar.f236619d = viewConfiguration.getScaledMinimumFlingVelocity();
        bVar.f236620e = viewConfiguration.getScaledMaximumFlingVelocity();
        setCValues(bVar);
        g75.b commonValue = getCValues();
        a aVar = this.f200380h;
        aVar.getClass();
        o.g(commonValue, "commonValue");
        aVar.f309332d = commonValue;
        g75.b commonValue2 = getCValues();
        n75.f fVar = this.A;
        fVar.getClass();
        o.g(commonValue2, "commonValue");
        fVar.f309349c = commonValue2;
        g75.b commonValue3 = getCValues();
        j jVar = this.f200395z;
        jVar.getClass();
        o.g(commonValue3, "commonValue");
        jVar.f309358c = commonValue3;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, hh0.a.f261570J);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        g75.a aVar2 = new g75.a();
        aVar2.f236599a = typedArrayObtainStyledAttributes.getFloat(4, aVar2.f236599a);
        aVar2.f236601c = typedArrayObtainStyledAttributes.getBoolean(15, aVar2.f236601c);
        aVar2.f236600b = typedArrayObtainStyledAttributes.getInt(24, aVar2.f236600b);
        aVar2.f236602d = typedArrayObtainStyledAttributes.getBoolean(9, aVar2.f236602d);
        aVar2.f236603e = typedArrayObtainStyledAttributes.getBoolean(5, aVar2.f236603e);
        aVar2.f236604f = typedArrayObtainStyledAttributes.getBoolean(8, aVar2.f236604f);
        aVar2.f236605g = typedArrayObtainStyledAttributes.getBoolean(7, aVar2.f236605g);
        aVar2.f236606h = typedArrayObtainStyledAttributes.getBoolean(6, aVar2.f236606h);
        aVar2.f236607i = typedArrayObtainStyledAttributes.getBoolean(10, aVar2.f236607i);
        aVar2.f236608j = typedArrayObtainStyledAttributes.getBoolean(16, aVar2.f236608j);
        aVar2.f236609k = typedArrayObtainStyledAttributes.getBoolean(17, aVar2.f236609k);
        aVar2.f236610l = typedArrayObtainStyledAttributes.getBoolean(12, aVar2.f236610l);
        aVar2.f236612n = typedArrayObtainStyledAttributes.getBoolean(14, aVar2.f236612n);
        aVar2.f236611m = typedArrayObtainStyledAttributes.getBoolean(13, aVar2.f236611m);
        aVar2.f236613o = typedArrayObtainStyledAttributes.getBoolean(11, aVar2.f236613o);
        aVar2.f236614p = typedArrayObtainStyledAttributes.getBoolean(3, aVar2.f236614p);
        aVar2.f236615q = typedArrayObtainStyledAttributes.getBoolean(2, aVar2.f236615q);
        setCommonConfig(aVar2);
        d dVar = new d();
        dVar.f236643a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(21, dVar.f236643a);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(21);
        m75.a aVar3 = m75.a.f303028f;
        dVar.f236644b = zHasValue ? aVar3 : dVar.f236644b;
        dVar.f236645c = typedArrayObtainStyledAttributes.getFloat(22, dVar.f236645c);
        dVar.f236646d = typedArrayObtainStyledAttributes.getFloat(23, dVar.f236646d);
        setHeaderConfig(dVar);
        c cVar = new c();
        cVar.f236639a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(18, cVar.f236639a);
        if (!typedArrayObtainStyledAttributes.hasValue(18)) {
            aVar3 = cVar.f236640b;
        }
        cVar.f236640b = aVar3;
        cVar.f236641c = typedArrayObtainStyledAttributes.getFloat(19, cVar.f236641c);
        cVar.f236642d = typedArrayObtainStyledAttributes.getFloat(20, cVar.f236642d);
        setFooterConfig(cVar);
        this.E.i(getCommonConfig().f236613o);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean n(boolean z16) {
        return z16 && !getCommonConfig().f236612n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("WxRefreshLayout", "onAttachedToWindow", null);
        getCValues().f236636u = true;
        if (!isInEditMode()) {
            if (this.headerPlugin == null && getCommonConfig().f236601c) {
                getCommonConfig().f236601c = false;
            }
            if (this.footerPlugin == null && getCommonConfig().f236602d) {
                getCommonConfig().f236602d = false;
            }
            b bVar = this.contentPlugin;
            if (bVar == null) {
                throw new RuntimeException("You should add a content view");
            }
            o75.b bVar2 = (o75.b) bVar;
            bVar2.f317249e.f309354c = getCommonConfig().f236607i;
            bVar2.f(this);
            if (getCValues().f236617b != 0) {
                this.f200380h.c(m75.b.f303037p);
                bVar2.f317248d.setTranslationY(getCValues().f236617b);
            }
        }
        b bVar3 = this.contentPlugin;
        if (bVar3 != null) {
            bringChildToFront(((o75.b) bVar3).f317254m);
        }
        g gVar = this.headerPlugin;
        if (gVar != null && gVar.getSpinnerStyle().f303058a) {
            bringChildToFront(gVar.getView());
        }
        g gVar2 = this.footerPlugin;
        if (gVar2 == null || !gVar2.getSpinnerStyle().f303058a) {
            return;
        }
        bringChildToFront(gVar2.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        g gVar;
        g gVar2;
        super.onDetachedFromWindow();
        getCValues().f236636u = false;
        n75.f fVar = this.A;
        fVar.f309350d = null;
        ValueAnimator valueAnimator = fVar.f309351e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        fVar.f309351e = null;
        a aVar = this.f200380h;
        if (aVar.b() && (gVar2 = this.headerPlugin) != null) {
            gVar2.h(this, false);
        }
        if (aVar.a() && (gVar = this.footerPlugin) != null) {
            gVar.h(this, false);
        }
        if (getCValues().f236617b != 0) {
            t(0, true);
        }
        m75.b bVar = aVar.f309330b;
        m75.b bVar2 = m75.b.f303037p;
        if (!(bVar == bVar2)) {
            aVar.c(bVar2);
        }
        this.f200392w.removeCallbacksAndMessages(null);
        getCValues().f236621f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0072  */
    @Override // android.view.View, r75.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r9 = this;
            super.onFinishInflate()
            r0 = 0
            java.lang.String r1 = "WxRefreshLayout"
            java.lang.String r2 = "onFinishInflate"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            int r0 = r9.getChildCount()
            r1 = 3
            if (r0 > r1) goto La2
            r2 = 0
            r3 = -1
            r4 = r2
            r5 = r3
        L16:
            r6 = 1
            if (r4 >= r0) goto L51
            android.view.View r7 = r9.getChildAt(r4)
            boolean r8 = r7 instanceof i75.g
            if (r8 == 0) goto L22
            goto L4a
        L22:
            boolean r8 = r7 instanceof i75.g
            if (r8 == 0) goto L27
            goto L3c
        L27:
            boolean r8 = r7 instanceof android.widget.AbsListView
            if (r8 != 0) goto L3e
            boolean r8 = r7 instanceof android.widget.ScrollView
            if (r8 != 0) goto L3e
            boolean r8 = r7 instanceof g4.r0
            if (r8 != 0) goto L3e
            boolean r8 = r7 instanceof android.webkit.WebView
            if (r8 != 0) goto L3e
            boolean r8 = r7 instanceof g4.h0
            if (r8 == 0) goto L3c
            goto L3e
        L3c:
            r8 = r2
            goto L3f
        L3e:
            r8 = r6
        L3f:
            if (r8 != 0) goto L4b
            boolean r8 = r7 instanceof androidx.viewpager.widget.ViewPager
            if (r8 != 0) goto L4b
            boolean r7 = r7 instanceof g4.l0
            if (r7 == 0) goto L4a
            goto L4b
        L4a:
            r6 = r2
        L4b:
            if (r6 == 0) goto L4e
            r5 = r4
        L4e:
            int r4 = r4 + 1
            goto L16
        L51:
            if (r5 < 0) goto L72
            o75.b r4 = new o75.b
            android.view.View r7 = r9.getChildAt(r5)
            java.lang.String r8 = "getChildAt(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            r4.<init>(r7)
            r9.contentPlugin = r4
            r4 = 2
            if (r5 != r6) goto L6e
            if (r0 != r1) goto L6b
            r1 = r2
            r6 = r4
            goto L74
        L6b:
            r1 = r2
            r6 = r3
            goto L74
        L6e:
            if (r0 != r4) goto L72
            r1 = r3
            goto L74
        L72:
            r1 = r3
            r6 = r1
        L74:
            if (r2 >= r0) goto La1
            android.view.View r4 = r9.getChildAt(r2)
            if (r2 == r1) goto L96
            if (r2 == r6) goto L85
            if (r1 != r3) goto L85
            i75.g r5 = r9.headerPlugin
            if (r5 != 0) goto L85
            goto L96
        L85:
            if (r2 == r6) goto L8d
            if (r6 != r3) goto L9e
            i75.g r5 = r9.footerPlugin
            if (r5 != 0) goto L9e
        L8d:
            boolean r5 = r4 instanceof i75.c
            if (r5 == 0) goto L9e
            i75.g r4 = (i75.g) r4
            r9.footerPlugin = r4
            goto L9e
        L96:
            boolean r5 = r4 instanceof i75.d
            if (r5 == 0) goto L9e
            i75.g r4 = (i75.g) r4
            r9.headerPlugin = r4
        L9e:
            int r2 = r2 + 1
            goto L74
        La1:
            return
        La2:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.refreshLayout.WxRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        View view;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() != 8 && !o.b("GONE", childAt.getTag(R.id.prl))) {
                b bVar = this.contentPlugin;
                ViewGroup.MarginLayoutParams marginLayoutParams = this.f200393x;
                if (bVar != null && (view = ((o75.b) bVar).f317254m) == childAt) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    int i27 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i28 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i27, i28, view.getMeasuredWidth() + i27, view.getMeasuredHeight() + i28);
                }
                g gVar = this.headerPlugin;
                m75.c cVar = m75.c.f303054b;
                if (gVar != null && gVar.getView() == childAt) {
                    View view2 = gVar.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                    int i29 = marginLayoutParams3.leftMargin;
                    int i36 = marginLayoutParams3.topMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i29;
                    int measuredHeight = view2.getMeasuredHeight() + i36;
                    if (gVar.getSpinnerStyle() == cVar) {
                        i36 -= getHeaderConfig().f236643a;
                        measuredHeight -= getHeaderConfig().f236643a;
                    }
                    view2.layout(i29, i36, measuredWidth, measuredHeight);
                }
                g gVar2 = this.footerPlugin;
                if (gVar2 != null && gVar2.getView() == childAt) {
                    View view3 = gVar2.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    }
                    m75.c spinnerStyle = gVar2.getSpinnerStyle();
                    int i37 = marginLayoutParams.leftMargin;
                    int measuredHeight2 = marginLayoutParams.topMargin + getMeasuredHeight();
                    b bVar2 = this.contentPlugin;
                    if (bVar2 != null && getCValues().f236637v && getCValues().f236638w && getCommonConfig().f236606h && gVar2.getSpinnerStyle() == cVar && n(getCommonConfig().f236602d)) {
                        View view4 = ((o75.b) bVar2).f317254m;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight2 = paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0) + view4.getMeasuredHeight();
                    }
                    if (spinnerStyle == m75.c.f303057e) {
                        measuredHeight2 = marginLayoutParams.topMargin;
                    } else if (spinnerStyle == m75.c.f303056d || spinnerStyle == m75.c.f303055c) {
                        measuredHeight2 -= getFooterConfig().f236639a;
                    } else {
                        spinnerStyle.getClass();
                    }
                    view3.layout(i37, measuredHeight2, view3.getMeasuredWidth() + i37, view3.getMeasuredHeight() + measuredHeight2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0285  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.refreshLayout.WxRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return this.E.a(f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        return (getCValues().f236621f && f17 > 0.0f) || G(-f17) || this.E.b(f16, f17);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        int i18 = 0;
        int i19 = i16 - consumed[0];
        int i26 = i17 - consumed[1];
        if (this.B * i17 > 0) {
            if (Math.abs(i17) > Math.abs(this.B)) {
                int i27 = this.B;
                this.B = 0;
                i18 = i27;
            } else {
                this.B -= i17;
                i18 = i17;
            }
            u(this.B);
        } else if (i17 > 0 && getCValues().f236621f) {
            int i28 = this.B - i17;
            this.B = i28;
            u(i28);
            i18 = i17;
        }
        i75.a aVar = this.overScrollCallback;
        if (aVar != null) {
            aVar.a(i19, i26);
        }
        this.E.c(i16, i17 - i18, consumed, null);
        consumed[1] = consumed[1] + i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0057  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNestedScroll(android.view.View r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.o.g(r8, r0)
            boolean r8 = r7.q()
            if (r8 == 0) goto Lc
            return
        Lc:
            boolean r8 = r7.notDispatchToParent
            r0 = 0
            if (r8 != 0) goto L1e
            g4.i0 r1 = r7.E
            int[] r6 = r7.D
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            boolean r8 = r1.e(r2, r3, r4, r5, r6)
            goto L1f
        L1e:
            r8 = r0
        L1f:
            int[] r9 = r7.D
            r11 = 1
            r9 = r9[r11]
            int r12 = r12 + r9
            r9 = 0
            if (r12 >= 0) goto L57
            g75.a r1 = r7.getCommonConfig()
            boolean r1 = r1.f236601c
            if (r1 != 0) goto L38
            g75.a r1 = r7.getCommonConfig()
            boolean r1 = r1.f236611m
            if (r1 == 0) goto L57
        L38:
            int r1 = r7.B
            if (r1 != 0) goto L86
            i75.h r1 = r7.scrollBoundaryDecider
            if (r1 == 0) goto L86
            if (r1 == 0) goto L54
            i75.b r2 = r7.contentPlugin
            if (r2 == 0) goto L4b
            o75.b r2 = (o75.b) r2
            android.view.View r2 = r2.f317254m
            goto L4c
        L4b:
            r2 = r9
        L4c:
            boolean r1 = r1.b(r2)
            if (r1 != r11) goto L54
            r1 = r11
            goto L55
        L54:
            r1 = r0
        L55:
            if (r1 != 0) goto L86
        L57:
            if (r12 <= 0) goto Lb5
            g75.a r1 = r7.getCommonConfig()
            boolean r1 = r1.f236602d
            if (r1 != 0) goto L69
            g75.a r1 = r7.getCommonConfig()
            boolean r1 = r1.f236611m
            if (r1 == 0) goto Lb5
        L69:
            int r1 = r7.B
            if (r1 != 0) goto L86
            i75.h r1 = r7.scrollBoundaryDecider
            if (r1 == 0) goto L86
            if (r1 == 0) goto L83
            i75.b r2 = r7.contentPlugin
            if (r2 == 0) goto L7b
            o75.b r2 = (o75.b) r2
            android.view.View r9 = r2.f317254m
        L7b:
            boolean r9 = r1.a(r9)
            if (r9 != r11) goto L83
            r9 = r11
            goto L84
        L83:
            r9 = r0
        L84:
            if (r9 == 0) goto Lb5
        L86:
            n75.a r9 = r7.f200380h
            m75.b r1 = r9.f309331c
            m75.b r2 = m75.b.f303037p
            if (r1 != r2) goto L90
            r2 = r11
            goto L91
        L90:
            r2 = r0
        L91:
            if (r2 != 0) goto L97
            boolean r1 = r1.f303051g
            if (r1 == 0) goto Lac
        L97:
            if (r12 <= 0) goto L9c
            m75.b r1 = m75.b.f303041t
            goto L9e
        L9c:
            m75.b r1 = m75.b.f303039r
        L9e:
            r9.e(r1)
            if (r8 != 0) goto Lac
            android.view.ViewParent r8 = r7.getParent()
            if (r8 == 0) goto Lac
            r8.requestDisallowInterceptTouchEvent(r11)
        Lac:
            int r8 = r7.B
            int r8 = r8 - r12
            r7.B = r8
            float r8 = (float) r8
            r7.u(r8)
        Lb5:
            g75.b r8 = r7.getCValues()
            boolean r8 = r8.f236621f
            if (r8 == 0) goto Lc5
            if (r10 >= 0) goto Lc5
            g75.b r8 = r7.getCValues()
            r8.f236621f = r0
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.refreshLayout.WxRefreshLayout.onNestedScroll(android.view.View, int, int, int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        this.F.a(child, target, i16, 0);
        this.E.j(i16 & 2, 0);
        this.B = getCValues().f236617b;
        this.C = true;
        this.A.c(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        return isEnabled() && isNestedScrollingEnabled() && (i16 & 2) != 0 && (getCommonConfig().f236611m || getCommonConfig().f236601c || getCommonConfig().f236602d);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View target) {
        o.g(target, "target");
        this.F.b(target, 0);
        this.C = false;
        this.B = 0;
        this.f200395z.b();
        this.E.k(0);
        i75.a aVar = this.overScrollCallback;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean p(boolean z16, g gVar) {
        return z16 || getCommonConfig().f236612n || gVar == null || gVar.getSpinnerStyle() == m75.c.f303055c;
    }

    public boolean q() {
        return false;
    }

    public final boolean r() {
        return d(getCValues().f236636u ? 0 : 400, getCommonConfig().f236600b, (getHeaderConfig().f236645c + getHeaderConfig().f236646d) / 2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        getCValues().f236631p = z16;
        super.requestDisallowInterceptTouchEvent(z16);
    }

    public final void setCValues(g75.b bVar) {
        o.g(bVar, "<set-?>");
        this.cValues = bVar;
    }

    public final void setCommonConfig(g75.a aVar) {
        o.g(aVar, "<set-?>");
        this.commonConfig = aVar;
    }

    public final void setContentPlugin(b bVar) {
        this.contentPlugin = bVar;
    }

    public final void setDirectLoadingState(boolean z16) {
        k75.c cVar;
        a aVar = this.f200380h;
        if (aVar.a()) {
            return;
        }
        getCValues().f236635t = System.currentTimeMillis();
        getCValues().f236621f = true;
        aVar.c(m75.b.f303036o);
        if (z16 && (cVar = this.onSimpleAction) != null) {
            cVar.onLoadMore();
        }
        g gVar = this.footerPlugin;
        if (gVar != null) {
            gVar.e(this, getFooterConfig().f236639a, (int) (getFooterConfig().f236641c < 10.0f ? getFooterConfig().f236639a * getFooterConfig().f236641c : getFooterConfig().f236641c));
        }
    }

    public final void setEnableLoadMode(boolean z16) {
        getCommonConfig().f236602d = z16;
    }

    public final void setFooterConfig(c cVar) {
        o.g(cVar, "<set-?>");
        this.footerConfig = cVar;
    }

    public final void setFooterPlugin(g gVar) {
        this.footerPlugin = gVar;
    }

    public final void setHeaderConfig(d dVar) {
        o.g(dVar, "<set-?>");
        this.headerConfig = dVar;
    }

    public final void setHeaderPlugin(g gVar) {
        this.headerPlugin = gVar;
    }

    public final void setLoadingState(boolean z16) {
        f75.h hVar = new f75.h(this);
        this.f200380h.c(m75.b.f303035n);
        ValueAnimator valueAnimatorB = z16 ? null : b(-getFooterConfig().f236639a);
        if (valueAnimatorB != null) {
            valueAnimatorB.addListener(hVar);
        }
        g gVar = this.footerPlugin;
        if (gVar != null) {
            gVar.f(this, getFooterConfig().f236639a, (int) (getFooterConfig().f236641c < 10.0f ? getFooterConfig().f236639a * getFooterConfig().f236641c : getFooterConfig().f236641c));
        }
        if (valueAnimatorB == null) {
            hVar.b(null);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        getCommonConfig().f236613o = z16;
        this.E.i(z16);
    }

    public final void setNotDispatchToParent(boolean z16) {
        this.notDispatchToParent = z16;
    }

    public final void setOnMultiAction(k75.d dVar) {
        this.onMultiAction = dVar;
    }

    public final void setOnSimpleAction(k75.c cVar) {
        this.onSimpleAction = cVar;
    }

    public final void setOverScrollCallback(i75.a aVar) {
        this.overScrollCallback = aVar;
    }

    public final void setRefreshingState(boolean z16) {
        i iVar = new i(this, z16);
        this.f200380h.c(m75.b.f303043v);
        ValueAnimator valueAnimatorB = b(getHeaderConfig().f236643a);
        if (valueAnimatorB != null) {
            valueAnimatorB.addListener(iVar);
        }
        g gVar = this.headerPlugin;
        if (gVar != null) {
            gVar.f(this, getHeaderConfig().f236643a, (int) (getHeaderConfig().f236645c < 10.0f ? getHeaderConfig().f236643a * getHeaderConfig().f236645c : getHeaderConfig().f236645c));
        }
        if (valueAnimatorB == null) {
            iVar.b(null);
        }
    }

    public final void setScrollBoundaryDecider(h hVar) {
        this.scrollBoundaryDecider = hVar;
    }

    public final void setScroller(Scroller scroller) {
        o.g(scroller, "<set-?>");
        this.scroller = scroller;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return this.E.j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.E.k(0);
    }

    public final void t(int i16, boolean z16) {
        this.f200395z.a(i16, z16, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(float r24) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.refreshLayout.WxRefreshLayout.u(float):void");
    }

    public final boolean v() {
        k75.c cVar = this.onSimpleAction;
        if (cVar != null) {
            return cVar.onLoadMore();
        }
        return false;
    }

    public void w() {
    }

    public void x(boolean z16) {
    }

    public final f z(boolean z16) {
        getCommonConfig().f236607i = z16;
        b bVar = this.contentPlugin;
        if (bVar != null) {
            ((o75.b) bVar).f317249e.f309354c = z16;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WxRefreshLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(attrs, "attrs");
        this.f200379g = new n75.h(this);
        a aVar = new a(this);
        this.f200380h = aVar;
        this.f200392w = new q3(Looper.getMainLooper());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        this.f200393x = marginLayoutParams;
        this.f200395z = new j(this, aVar, marginLayoutParams);
        this.A = new n75.f(this, aVar);
        this.D = new int[2];
        this.E = new i0(this);
        this.F = new m0(this);
        m(attrs);
    }
}
