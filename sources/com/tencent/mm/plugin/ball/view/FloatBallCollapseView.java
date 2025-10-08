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
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Objects;
import ji1.c0;
import ji1.e0;
import ji1.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0018\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0002\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallCollapseView;", "Landroid/widget/FrameLayout;", "", "visibility", "Loh5/f0;", "setVisibility", "Landroid/graphics/Point;", "size", "setCustomViewSize", "extendWidth", "setExtendWidth", "Lcom/tencent/mm/plugin/ball/view/FloatBallBlurView;", "getBlurView", "Landroid/widget/LinearLayout;", "getCollapseLayout", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getCollapseIconView", "getCollapseViewHeight", "getCollapseViewSize", "getCollapseViewPosY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FloatBallCollapseView extends FrameLayout {

    /* renamed from: s */
    public static final int f88062s = e0.a(c0.f280164p) * 2;

    /* renamed from: t */
    public static final int f88063t = e0.a(c0.f280161m + c0.f280163o);

    /* renamed from: d */
    public WindowManager f88064d;

    /* renamed from: e */
    public FloatBallRoundCornerFrameLayout f88065e;

    /* renamed from: f */
    public FloatBallBlurView f88066f;

    /* renamed from: g */
    public LinearLayout f88067g;

    /* renamed from: h */
    public WeImageView f88068h;

    /* renamed from: i */
    public Boolean f88069i;

    /* renamed from: m */
    public FloatBallView f88070m;

    /* renamed from: n */
    public final Point f88071n;

    /* renamed from: o */
    public Point f88072o;

    /* renamed from: p */
    public boolean f88073p;

    /* renamed from: q */
    public Integer f88074q;

    /* renamed from: r */
    public int f88075r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallCollapseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(Context context) {
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f88064d = (WindowManager) systemService;
        View.inflate(context, R.layout.e96, this);
        int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.ca));
        setPadding(iA, iA, iA, iA);
        setVisibility(8);
        this.f88065e = (FloatBallRoundCornerFrameLayout) findViewById(R.id.sev);
        this.f88066f = (FloatBallBlurView) findViewById(R.id.sew);
        this.f88067g = (LinearLayout) findViewById(R.id.ad2);
        WeImageView weImageView = (WeImageView) findViewById(R.id.sey);
        this.f88068h = weImageView;
        g0.e(weImageView, e0.a(getResources().getDimensionPixelSize(R.dimen.c9)), e0.a(getResources().getDimensionPixelSize(R.dimen.cz)));
        LinearLayout linearLayout = this.f88067g;
        int iA2 = e0.a(getResources().getDimensionPixelSize(R.dimen.cn));
        ViewGroup.LayoutParams layoutParams = null;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iA2;
            } else {
                layoutParams2 = null;
            }
            linearLayout.setLayoutParams(layoutParams2);
        }
        WeImageView weImageView2 = this.f88068h;
        if (weImageView2 != null) {
            ViewGroup.LayoutParams layoutParams3 = weImageView2.getLayoutParams();
            if (layoutParams3 != null) {
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    int iA3 = e0.a(getResources().getDimensionPixelSize(R.dimen.bj));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.setMarginStart(iA3);
                    marginLayoutParams.setMarginEnd(iA3);
                }
                layoutParams = layoutParams3;
            }
            weImageView2.setLayoutParams(layoutParams);
        }
        FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = (FloatBallRoundCornerFrameLayout) findViewById(R.id.sev);
        if (floatBallRoundCornerFrameLayout != null) {
            floatBallRoundCornerFrameLayout.setRadius(e0.a(getResources().getDimensionPixelSize(R.dimen.dv)));
        }
    }

    public final void b() {
        if (getVisibility() != 8) {
            m2.j("MicroMsg.FloatBallCollapseView", "quickHide", null);
            setVisibility(8);
        }
    }

    public final void c(int i16, int i17, Integer num, Integer num2) {
        m2.j("MicroMsg.FloatBallCollapseView", "updateCollapseViewSizeAndPos width: " + i16 + ", height: " + i17 + ", posX: " + num + ", posY: " + num2, null);
        g0.e(this.f88066f, i16, i17);
        g0.e(this.f88065e, i16, i17);
        int i18 = i16 + f88062s;
        int i19 = i17 + f88063t;
        try {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                m2.e("MicroMsg.FloatBallCollapseView", "updateCollapseViewSizeAndPos windowLayoutParams is null", null);
                return;
            }
            int i26 = layoutParams2.x;
            if (num != null && num.intValue() == i26) {
                int i27 = layoutParams2.y;
                if (num2 != null && num2.intValue() == i27 && i18 == layoutParams2.width && i19 == layoutParams2.height) {
                    return;
                }
            }
            if (num != null) {
                layoutParams2.x = num.intValue();
            }
            if (num2 != null) {
                layoutParams2.y = num2.intValue();
            }
            layoutParams2.width = i18;
            layoutParams2.height = i19;
            WindowManager windowManager = this.f88064d;
            if (windowManager != null) {
                windowManager.updateViewLayout(this, layoutParams2);
            }
            int i28 = layoutParams2.x;
            int i29 = layoutParams2.y;
            if (this.f88072o == null) {
                this.f88072o = new Point();
            }
            Point point = this.f88072o;
            if (point != null) {
                point.x = i28;
            }
            if (point != null) {
                point.y = i29;
            }
            boolean z16 = this.f88073p;
            Integer num3 = this.f88074q;
            if (z16) {
                if (num3 != null) {
                    super.setVisibility(num3.intValue());
                }
                this.f88073p = false;
                this.f88074q = null;
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.FloatBallCollapseView", th6, "updateCollapseViewSizeAndPos exception", new Object[0]);
        }
    }

    public final void d(float f16, int i16, int i17, boolean z16) {
        int i18;
        float fMax = Math.max(0.0f, Math.min(1.0f, f16));
        boolean z17 = fMax == 1.0f;
        Point point = this.f88071n;
        if (z17) {
            i18 = point.y;
        } else {
            i18 = (int) (fMax * point.y);
            i17 += (int) ((r0 - i18) / 2.0f);
        }
        if (z16) {
            i16 += this.f88075r;
        }
        c(point.x, i18, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FloatBallView floatBallView;
        Objects.toString(motionEvent);
        getVisibility();
        FloatBallView floatBallView2 = this.f88070m;
        boolean z16 = false;
        if (floatBallView2 != null && floatBallView2.getVisibility() == 0) {
            z16 = true;
        }
        if (z16 && (floatBallView = this.f88070m) != null) {
            return floatBallView.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: getBlurView, reason: from getter */
    public final FloatBallBlurView getF88066f() {
        return this.f88066f;
    }

    /* renamed from: getCollapseIconView, reason: from getter */
    public final WeImageView getF88068h() {
        return this.f88068h;
    }

    /* renamed from: getCollapseLayout, reason: from getter */
    public final LinearLayout getF88067g() {
        return this.f88067g;
    }

    public final int getCollapseViewHeight() {
        FloatBallBlurView floatBallBlurView = this.f88066f;
        if (floatBallBlurView != null) {
            return floatBallBlurView.getHeight();
        }
        return 0;
    }

    public final int getCollapseViewPosY() {
        Point point = this.f88072o;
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

    public final Point getCollapseViewSize() {
        FloatBallBlurView floatBallBlurView = this.f88066f;
        int width = floatBallBlurView != null ? floatBallBlurView.getWidth() : 0;
        FloatBallBlurView floatBallBlurView2 = this.f88066f;
        return new Point(width, floatBallBlurView2 != null ? floatBallBlurView2.getHeight() : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        FloatBallView floatBallView = this.f88070m;
        Point currentFloatBallPosition = floatBallView != null ? floatBallView.getCurrentFloatBallPosition() : null;
        if (currentFloatBallPosition == null) {
            return;
        }
        m2.j("MicroMsg.FloatBallCollapseView", "onAttachedToWindow pos: " + currentFloatBallPosition, null);
        int i16 = currentFloatBallPosition.x;
        int i17 = currentFloatBallPosition.y;
        FloatBallView floatBallView2 = this.f88070m;
        d(1.0f, i16, i17, floatBallView2 != null ? floatBallView2.f88138q1 : false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        FloatBallView floatBallView;
        super.onConfigurationChanged(configuration);
        FloatBallView floatBallView2 = this.f88070m;
        boolean z16 = false;
        if (floatBallView2 != null && floatBallView2.X()) {
            z16 = true;
        }
        if (!z16 || (floatBallView = this.f88070m) == null) {
            return;
        }
        floatBallView.g0(configuration);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        FloatBallView floatBallView = this.f88070m;
        return floatBallView != null ? floatBallView.onInterceptTouchEvent(ev5) : super.onInterceptTouchEvent(ev5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        FloatBallView floatBallView = this.f88070m;
        return floatBallView != null ? floatBallView.onTouchEvent(event) : super.onTouchEvent(event);
    }

    public final void setCustomViewSize(Point size) {
        o.g(size, "size");
        m2.j("MicroMsg.FloatBallCollapseView", "setCustomViewSize size: " + size, null);
        Point point = this.f88071n;
        point.set(e0.a(size.x), e0.a(size.y));
        c(point.x, point.y, null, null);
    }

    public final void setExtendWidth(int i16) {
        m2.j("MicroMsg.FloatBallCollapseView", "setExtendWidth: " + i16, null);
        this.f88075r = i16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        Objects.toString(this.f88072o);
        if (this.f88072o == null && i16 == 0) {
            this.f88073p = true;
            this.f88074q = Integer.valueOf(i16);
        } else {
            this.f88073p = false;
            this.f88074q = null;
            super.setVisibility(i16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallCollapseView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f88071n = new Point();
        try {
            a(context);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallCollapseView", e16, "init exception", new Object[0]);
        }
    }
}
