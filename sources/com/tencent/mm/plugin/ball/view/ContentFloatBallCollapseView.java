package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ii1.b;
import java.util.Objects;
import ji1.c0;
import ji1.e0;
import ji1.g0;
import ji1.j;
import ki1.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vt.p0;
import wt.k0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/ContentFloatBallCollapseView;", "Landroid/widget/FrameLayout;", "", "visibility", "Loh5/f0;", "setVisibility", "getCurrentMaskHeight", "getCurrentMasWidth", "getPositionY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ContentFloatBallCollapseView extends FrameLayout {

    /* renamed from: q */
    public static final int f87968q = c0.f280151c;

    /* renamed from: r */
    public static final int f87969r = c0.f280152d;

    /* renamed from: s */
    public static final int f87970s;

    /* renamed from: d */
    public WindowManager f87971d;

    /* renamed from: e */
    public RelativeLayout f87972e;

    /* renamed from: f */
    public RoundCornerRelativeLayout f87973f;

    /* renamed from: g */
    public FloatBallRoundCornerFrameLayout f87974g;

    /* renamed from: h */
    public WeImageView f87975h;

    /* renamed from: i */
    public Boolean f87976i;

    /* renamed from: m */
    public ContentFloatBallView f87977m;

    /* renamed from: n */
    public Point f87978n;

    /* renamed from: o */
    public boolean f87979o;

    /* renamed from: p */
    public Integer f87980p;

    static {
        k0 k0Var = (k0) n0.c(k0.class);
        int iA = lk.a(a3.f181960a, 1);
        ((p0) k0Var).getClass();
        f87970s = e0.a(iA);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallCollapseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(Context context) {
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f87971d = (WindowManager) systemService;
        View.inflate(context, R.layout.e92, this);
        j.c(this.f87971d, this, 0, 0, null, null);
        setVisibility(8);
        this.f87972e = (RelativeLayout) findViewById(R.id.ad2);
        this.f87973f = (RoundCornerRelativeLayout) findViewById(R.id.sez);
        this.f87975h = (WeImageView) findViewById(R.id.ad1);
        this.f87974g = (FloatBallRoundCornerFrameLayout) findViewById(R.id.sf0);
        h hVar = ContentFloatBallView.T;
        int i16 = b.f270193g;
        int i17 = (ContentFloatBallView.W * 2) + i16;
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f87973f;
        int i18 = f87968q;
        g0.e(roundCornerRelativeLayout, i18, i16);
        g0.e(this.f87974g, i18, i16);
        g0.e(this.f87972e, i18, i17);
        ViewGroup.LayoutParams layoutParams = null;
        try {
            m2.j("MicroMsg.ContentFloatBallCollapseView", "updateCollapseViewSize width: " + i18 + ", height: " + i17, null);
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
            if (layoutParams3 == null) {
                m2.e("MicroMsg.ContentFloatBallCollapseView", "initCollapseViewSize windowLayoutParams is null", null);
            } else {
                layoutParams3.width = i18;
                layoutParams3.height = i17;
                WindowManager windowManager = this.f87971d;
                if (windowManager != null) {
                    windowManager.updateViewLayout(this, layoutParams3);
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ContentFloatBallCollapseView", th6, "updateCollapseViewSize exception", new Object[0]);
        }
        g0.e(this.f87975h, e0.a(getResources().getDimensionPixelSize(R.dimen.c9)), e0.a(getResources().getDimensionPixelSize(R.dimen.cz)));
        WeImageView weImageView = this.f87975h;
        if (weImageView != null) {
            ViewGroup.LayoutParams layoutParams4 = weImageView.getLayoutParams();
            if (layoutParams4 != null) {
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.bj));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams.setMarginStart(iA);
                    marginLayoutParams.setMarginEnd(iA);
                }
                layoutParams = layoutParams4;
            }
            weImageView.setLayoutParams(layoutParams);
        }
        RoundCornerRelativeLayout roundCornerRelativeLayout2 = this.f87973f;
        if (roundCornerRelativeLayout2 != null) {
            roundCornerRelativeLayout2.setRadius(e0.a(getResources().getDimensionPixelSize(R.dimen.dv)));
        }
        FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = this.f87974g;
        if (floatBallRoundCornerFrameLayout != null) {
            floatBallRoundCornerFrameLayout.setRadius(e0.a(getResources().getDimensionPixelSize(R.dimen.dv)));
        }
        FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout2 = this.f87974g;
        if (floatBallRoundCornerFrameLayout2 != null) {
            floatBallRoundCornerFrameLayout2.a(f87970s, getResources().getColor(R.color.aig));
        }
    }

    public final void b(float f16, int i16, int i17, boolean z16) {
        ContentFloatBallView contentFloatBallView = this.f87977m;
        if (contentFloatBallView == null) {
            return;
        }
        int clickExpandWidth = (int) contentFloatBallView.getClickExpandWidth();
        int iMax = (int) (Math.max(0.0f, Math.min(1.0f, f16)) * f87969r);
        int i18 = (ContentFloatBallView.W * 2) + iMax;
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f87973f;
        int i19 = f87968q;
        g0.e(roundCornerRelativeLayout, i19, iMax);
        g0.e(this.f87974g, i19, iMax);
        int i26 = i19 + clickExpandWidth;
        g0.e(this.f87972e, i26, i18);
        int i27 = i17 + ((int) ((r1 - i18) / 2.0f));
        int i28 = z16 ? i16 : i16 - clickExpandWidth;
        try {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            if (i16 == layoutParams2.x && i27 == layoutParams2.y && iMax == layoutParams2.height) {
                return;
            }
            layoutParams2.x = i28;
            layoutParams2.y = i27;
            layoutParams2.width = i26;
            layoutParams2.height = i18;
            if (this.f87978n == null) {
                this.f87978n = new Point();
            }
            Point point = this.f87978n;
            if (point != null) {
                point.x = i28;
            }
            if (point != null) {
                point.y = i27;
            }
            boolean z17 = this.f87979o;
            Integer num = this.f87980p;
            if (z17) {
                if (num != null) {
                    super.setVisibility(num.intValue());
                }
                this.f87979o = false;
                this.f87980p = null;
            }
            WindowManager windowManager = this.f87971d;
            if (windowManager != null) {
                windowManager.updateViewLayout(this, layoutParams2);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ContentFloatBallCollapseView", th6, "updateCollapseViewPosition fail", new Object[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ContentFloatBallView contentFloatBallView = this.f87977m;
        return contentFloatBallView != null ? contentFloatBallView.dispatchTouchEvent(motionEvent) : super.dispatchTouchEvent(motionEvent);
    }

    public final int getCurrentMasWidth() {
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f87973f;
        if (roundCornerRelativeLayout != null) {
            return roundCornerRelativeLayout.getWidth();
        }
        return 0;
    }

    public final int getCurrentMaskHeight() {
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f87973f;
        if (roundCornerRelativeLayout != null) {
            return roundCornerRelativeLayout.getHeight();
        }
        return 0;
    }

    public final int getPositionY() {
        Point point = this.f87978n;
        if (point != null) {
            return point.y;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            return layoutParams2.y;
        }
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ContentFloatBallView contentFloatBallView = this.f87977m;
        if (contentFloatBallView != null) {
            contentFloatBallView.F(configuration);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        ContentFloatBallView contentFloatBallView = this.f87977m;
        return contentFloatBallView != null ? contentFloatBallView.onInterceptTouchEvent(ev5) : super.onInterceptTouchEvent(ev5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        ContentFloatBallView contentFloatBallView = this.f87977m;
        return contentFloatBallView != null ? contentFloatBallView.onTouchEvent(event) : super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        Objects.toString(this.f87978n);
        if (this.f87978n == null && i16 == 0) {
            this.f87979o = true;
            this.f87980p = Integer.valueOf(i16);
        } else {
            this.f87979o = false;
            this.f87980p = null;
            super.setVisibility(i16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFloatBallCollapseView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        try {
            a(context);
        } catch (Exception e16) {
            m2.n("MicroMsg.ContentFloatBallCollapseView", e16, "init exception", new Object[0]);
        }
    }
}
