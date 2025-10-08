package gb1;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import kotlin.jvm.internal.o;
import ph5.z;

/* loaded from: classes8.dex */
public final class e extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f237075d;

    /* renamed from: e, reason: collision with root package name */
    public b f237076e;

    /* renamed from: f, reason: collision with root package name */
    public c f237077f;

    /* renamed from: g, reason: collision with root package name */
    public k2 f237078g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f237079h;

    /* renamed from: i, reason: collision with root package name */
    public final d f237080i;

    /* renamed from: m, reason: collision with root package name */
    public int f237081m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
        this.f237076e = b.f237070d;
        this.f237080i = new d(this);
        super.setDescendantFocusability(262144);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(gb1.e r1, boolean r2, int r3, java.lang.Object r4) {
        /*
            gb1.c r2 = r1.f237077f
            r3 = 0
            if (r2 == 0) goto L5d
            com.tencent.mm.plugin.appbrand.page.d7 r2 = (com.tencent.mm.plugin.appbrand.page.d7) r2
            int r4 = r2.f81486a
            com.tencent.mm.plugin.appbrand.page.f7 r0 = r2.f81488c
            if (r4 <= 0) goto L23
            com.tencent.mm.plugin.appbrand.jsapi.l r4 = r0.F()
            if (r4 == 0) goto L1e
            com.tencent.mm.plugin.appbrand.jsapi.l r4 = r0.F()
            com.tencent.mm.plugin.appbrand.page.h7 r4 = (com.tencent.mm.plugin.appbrand.page.h7) r4
            boolean r4 = r4.f81873p0
            if (r4 == 0) goto L1e
            r3 = 1
        L1e:
            if (r3 == 0) goto L23
            int r3 = r2.f81486a
            goto L5d
        L23:
            android.content.Context r3 = r0.I()
            android.app.Activity r3 = mt4.a.a(r3)
            android.util.DisplayMetrics r3 = com.tencent.mm.plugin.appbrand.platform.window.activity.r0.s(r3)
            int r3 = r3.heightPixels
            java.util.WeakHashMap r4 = g4.o1.f235921a
            g4.v2 r4 = g4.e1.a(r1)
            if (r4 == 0) goto L48
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r2.f81487b
            boolean r0 = r0.W
            if (r0 != 0) goto L48
            g4.t2 r4 = r4.f235962a
            x3.d r4 = r4.j()
            int r4 = r4.f419669b
            int r3 = r3 - r4
        L48:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "MaxVisibleScreenHeightProvider.provideMaxVisibleScreenHeight computed height = "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "MicroMsg.AppBrandPageViewRendererWC"
            gb1.a.a(r0, r4)
            r2.f81486a = r3
        L5d:
            if (r3 > 0) goto L6d
            android.content.Context r1 = r1.getContext()
            android.app.Activity r1 = mt4.a.a(r1)
            android.util.DisplayMetrics r1 = com.tencent.mm.plugin.appbrand.platform.window.activity.r0.s(r1)
            int r3 = r1.heightPixels
        L6d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: gb1.e.a(gb1.e, boolean, int, java.lang.Object):int");
    }

    public static void b(e eVar, int i16, int i17, boolean z16, boolean z17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = eVar.getMeasuredWidth();
        }
        if ((i18 & 2) != 0) {
            i17 = eVar.getMeasuredHeight();
        }
        if ((i18 & 4) != 0) {
            z16 = false;
        }
        if ((i18 & 8) != 0) {
            z17 = false;
        }
        if (z16) {
            eVar.f237081m = i17;
        }
        if (!eVar.f237075d) {
            boolean z18 = eVar.f237079h;
            if (!z16 || z18) {
                return;
            }
            KeyEvent.Callback childAt = eVar.getChildAt(0);
            if (childAt instanceof za) {
                za zaVar = (za) childAt;
                if (zaVar.C()) {
                    zaVar.U(i16, i17);
                    return;
                }
                return;
            }
            return;
        }
        KeyEvent.Callback childAt2 = eVar.getChildAt(0);
        za zaVar2 = childAt2 instanceof za ? (za) childAt2 : null;
        if (zaVar2 == null) {
            return;
        }
        int iOrdinal = eVar.f237076e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            if (z17) {
                a.a("MicroMsg.AppBrandWebViewFixedSizeWrapper", "resetContentSize FitToMax width:" + i16 + " height:" + ((View) zaVar2).getMeasuredHeight());
            }
            zaVar2.U(i16, ((View) zaVar2).getMeasuredHeight());
            return;
        }
        if (z17) {
            a.a("MicroMsg.AppBrandWebViewFixedSizeWrapper", "resetContentSize FitToLayout width:" + i16 + " height:" + i17 + " lastLayoutHeight:" + eVar.f237081m);
        }
        if (!z16) {
            i17 = eVar.f237081m;
        }
        zaVar2.U(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!(getChildCount() <= 0)) {
            throw new IllegalStateException("can host only one child".toString());
        }
        super.addView(view);
    }

    public final boolean getEnableFixSize() {
        return this.f237075d;
    }

    public final b getFixedSizeMode() {
        return this.f237076e;
    }

    public final c getMaxVisibleScreenHeightProvider() {
        return this.f237077f;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i16, int i17) {
        if (!this.f237075d) {
            super.measureChild(view, i16, i17);
            return;
        }
        o.d(view);
        view.measure(ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), getPaddingTop() + getPaddingBottom(), Math.max(z.D(new int[]{Integer.MIN_VALUE, 1073741824}, View.MeasureSpec.getMode(i17)) ? View.MeasureSpec.getSize(i17) : 0, a(this, false, 1, null))));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i16, int i17, int i18, int i19) {
        if (!this.f237075d) {
            super.measureChildWithMargins(view, i16, i17, i18, i19);
            return;
        }
        o.d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i17, marginLayoutParams.width);
        view.measure(childMeasureSpec, ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i19, Math.max(z.D(new int[]{Integer.MIN_VALUE, 1073741824}, View.MeasureSpec.getMode(i18)) ? View.MeasureSpec.getSize(i18) : 0, a(this, false, 1, null))));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k2 k2VarE = g1.e(this);
        this.f237078g = k2VarE;
        if (k2VarE != null) {
            k2VarE.a(this.f237080i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k2 k2Var = this.f237078g;
        if (k2Var != null) {
            k2Var.g(this.f237080i);
        }
        this.f237078g = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        b(this, i18 - i16, i19 - i17, true, false, 8, null);
    }

    @Override // android.view.ViewGroup
    public void setDescendantFocusability(int i16) {
        if (getChildAt(0) instanceof ViewGroup) {
            View childAt = getChildAt(0);
            o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) childAt).setDescendantFocusability(i16);
        }
    }

    public final void setEnableFixSize(boolean z16) {
        this.f237075d = z16;
    }

    public final void setFixedSizeMode(b value) {
        o.g(value, "value");
        if (this.f237076e != value) {
            a.a("MicroMsg.AppBrandWebViewFixedSizeWrapper", "fixedSizeMode.set " + this.f237076e + " -> " + value);
            this.f237076e = value;
            b(this, 0, 0, false, true, 7, null);
            KeyEvent.Callback childAt = getChildAt(0);
            za zaVar = childAt instanceof za ? (za) childAt : null;
            if (zaVar != null) {
                zaVar.setAppBrandWebViewContentsSizeLogEnabled(value == b.f237071e);
            }
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean z16) {
        if (getChildAt(0) instanceof ViewGroup) {
            View childAt = getChildAt(0);
            o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) childAt).setFocusable(z16);
        }
    }

    @Override // android.view.View
    public void setFocusableInTouchMode(boolean z16) {
        if (getChildAt(0) instanceof ViewGroup) {
            View childAt = getChildAt(0);
            o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) childAt).setFocusableInTouchMode(z16);
        }
    }

    public final void setMaxVisibleScreenHeightProvider(c cVar) {
        this.f237077f = cVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        if (getChildCount() <= 0) {
            super.addView(view, i16);
            return;
        }
        throw new IllegalStateException("can host only one  child".toString());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("can host only one child".toString());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i16, layoutParams);
            return;
        }
        throw new IllegalStateException("can host only one child".toString());
    }
}
