package com.tencent.mm.plugin.finder.shopping.view;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveViewBottomSheetPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import di5.a;
import di5.l;
import g4.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import md2.k4;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import qb2.nc;
import wk2.m4;
import wq4.hu1;
import y62.wb;
import y62.xb;
import zd2.v0;
import zd2.z0;
import zk2.c5;
import zk2.d5;
import zk2.e5;
import zk2.f5;
import zk2.h5;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\u0006\u00101\u001a\u000200\u00a2\u0006\u0004\b2\u00103B\u001b\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\b2\u00104J\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010'\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingPanel;", "Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveViewBottomSheetPanel;", "Lkotlin/Function1;", "", "Loh5/f0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTranslationYChangedListener", "", "s", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "", "value", "t", "Z", "getEnableNestScrolled", "()Z", "setEnableNestScrolled", "(Z)V", "enableNestScrolled", "Ljava/lang/Runnable;", BaseSwitches.V, "Loh5/g;", "getResetEnableNestedScrolledStateTask", "()Ljava/lang/Runnable;", "resetEnableNestedScrolledStateTask", "Landroid/view/View;", "w", "Landroid/view/View;", "getMaskView", "()Landroid/view/View;", "setMaskView", "(Landroid/view/View;)V", "maskView", "Landroid/animation/ObjectAnimator;", "x", "getMaskShowAnim", "()Landroid/animation/ObjectAnimator;", "maskShowAnim", "y", "getMaskHideAnim", "maskHideAnim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShoppingPanel extends FinderLiveViewBottomSheetPanel {
    public l A;
    public float B;
    public m4 C;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean enableNestScrolled;

    /* renamed from: u, reason: collision with root package name */
    public boolean f118893u;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public final g resetEnableNestedScrolledStateTask;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public View maskView;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final g maskShowAnim;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public final g maskHideAnim;

    /* renamed from: z, reason: collision with root package name */
    public final i0 f118898z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "FinderLiveShoppingPanel";
        this.enableNestScrolled = true;
        this.f118893u = true;
        this.resetEnableNestedScrolledStateTask = h.a(new h5(this));
        this.maskShowAnim = h.a(new f5(this));
        this.maskHideAnim = h.a(new e5(this));
        i0 i0Var = new i0(this);
        i0Var.i(true);
        this.f118898z = i0Var;
        setEnableNestScrolled(true ^ h());
        this.f118893u = this.enableNestScrolled;
    }

    private final ObjectAnimator getMaskHideAnim() {
        Object value = ((n) this.maskHideAnim).getValue();
        o.f(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    private final ObjectAnimator getMaskShowAnim() {
        Object value = ((n) this.maskShowAnim).getValue();
        o.f(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    private final Runnable getResetEnableNestedScrolledStateTask() {
        return (Runnable) ((n) this.resetEnableNestedScrolledStateTask).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.FinderLiveViewBottomSheetPanel, com.tencent.mm.ui.widget.LiveBottomSheetPanel
    public void a(a aVar) {
        xb xbVar;
        if (h()) {
            animate().translationX(nk.b(getContext()).y).setListener(new c5(this, aVar)).start();
            return;
        }
        super.a(aVar);
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (xbVar = (xb) liveRoomControllerStore.controller(xb.class)) == null || !xbVar.f432144m) {
            return;
        }
        xbVar.f432144m = false;
        xbVar.N3();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: Exception -> 0x007d, TRY_LEAVE, TryCatch #0 {Exception -> 0x007d, blocks: (B:5:0x0006, B:8:0x000e, B:10:0x0042, B:12:0x0046, B:16:0x0056, B:18:0x005f, B:20:0x0065, B:21:0x0067, B:23:0x0077), top: B:31:0x0006 }] */
    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(float r9, boolean r10, boolean r11) {
        /*
            r8 = this;
            wk2.m4 r0 = r8.C
            if (r0 == 0) goto L83
            java.lang.String r1 = "onTranslateYChange translateY:"
            android.view.View r2 = r0.f392982a     // Catch: java.lang.Exception -> L7d
            android.view.View r3 = r0.f392983b     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L83
            if (r3 == 0) goto L83
            md2.k4 r4 = md2.k4.f304092a     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = "ShoppingPanelHeadIndicatorHolder"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7d
            r6.<init>(r1)     // Catch: java.lang.Exception -> L7d
            r6.append(r9)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = ",isShow:"
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            r6.append(r10)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = ",drag:"
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            r6.append(r11)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = ",headerArrow.alpha:"
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            float r1 = r3.getAlpha()     // Catch: java.lang.Exception -> L7d
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = ",headerLine.height:"
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()     // Catch: java.lang.Exception -> L7d
            r7 = 0
            if (r1 == 0) goto L45
            int r1 = r1.height     // Catch: java.lang.Exception -> L7d
            goto L46
        L45:
            r1 = r7
        L46:
            r6.append(r1)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Exception -> L7d
            r4.M2(r5, r1)     // Catch: java.lang.Exception -> L7d
            wk2.l4 r1 = wk2.m4.f392978d
            if (r11 != 0) goto L77
            if (r10 == 0) goto L83
            float r10 = r3.getAlpha()     // Catch: java.lang.Exception -> L7d
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L77
            android.view.ViewGroup$LayoutParams r10 = r2.getLayoutParams()     // Catch: java.lang.Exception -> L7d
            if (r10 == 0) goto L67
            int r7 = r10.height     // Catch: java.lang.Exception -> L7d
        L67:
            oh5.g r10 = wk2.m4.f392981g     // Catch: java.lang.Exception -> L7d
            oh5.n r10 = (oh5.n) r10     // Catch: java.lang.Exception -> L7d
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Exception -> L7d
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Exception -> L7d
            int r10 = r10.intValue()     // Catch: java.lang.Exception -> L7d
            if (r7 <= r10) goto L83
        L77:
            int r10 = r0.f392984c     // Catch: java.lang.Exception -> L7d
            r1.a(r2, r3, r10, r9)     // Catch: java.lang.Exception -> L7d
            goto L83
        L7d:
            r10 = move-exception
            java.lang.String r11 = "ShoppingPanelHeadIndicatorHolder-updatePanelHead"
            j42.c.a(r10, r11)
        L83:
            di5.l r10 = r8.A
            if (r10 == 0) goto L8e
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r10.invoke(r9)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel.e(float, boolean, boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.FinderLiveViewBottomSheetPanel, com.tencent.mm.ui.widget.LiveBottomSheetPanel
    public void f() {
        xb xbVar;
        if (!h()) {
            super.f();
        } else if (k4.f304092a.A1()) {
            nc ncVar = nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (xbVar = (xb) liveRoomControllerStore.controller(xb.class)) != null && xbVar.I3()) {
                xbVar.f208503g = new wb(xbVar);
                ((v0) xbVar.business(v0.class)).f444204q2 = true;
                if (((v0) xbVar.business(v0.class)).P4()) {
                    hu1 hu1Var = new hu1();
                    hu1Var.set(0, 1);
                    hu1Var.set(1, 1);
                    ((g3) ((z0) xbVar.business(z0.class)).f444362f).i(hu1Var);
                } else {
                    xbVar.f432144m = true;
                    xbVar.O3();
                }
            }
        } else {
            l onVisibilityListener = getOnVisibilityListener();
            if (onVisibilityListener != null) {
                onVisibilityListener.invoke(Boolean.TRUE);
            }
            animate().setListener(null).translationX(0.0f).start();
            Context context = getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            Window window = activity != null ? activity.getWindow() : null;
            if (window != null) {
                window.getDecorView().setSystemUiVisibility(7942);
            }
            setShowing(true);
        }
        View view = this.maskView;
        if (o.a(view != null ? Float.valueOf(view.getAlpha()) : null, 1.0f)) {
            return;
        }
        getMaskShowAnim().cancel();
        getMaskShowAnim().start();
    }

    public final void g(a aVar) {
        getMaskHideAnim().addListener(new d5(aVar));
        View view = this.maskView;
        if (!o.a(view != null ? Float.valueOf(view.getAlpha()) : null, 0.0f)) {
            getMaskHideAnim().cancel();
            getMaskHideAnim().start();
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    public final boolean getEnableNestScrolled() {
        return this.enableNestScrolled;
    }

    public final View getMaskView() {
        return this.maskView;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final boolean h() {
        return getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f118898z.h(0);
    }

    public final void i(long j16) {
        postDelayed(getResetEnableNestedScrolledStateTask(), j16);
        m2.j(this.TAG, "postResetEnableNestedScrolledStateTask delay:" + j16, null);
    }

    public final void j() {
        removeCallbacks(getResetEnableNestedScrolledStateTask());
    }

    public final void k() {
        j();
        setEnableNestScrolled(this.f118893u);
        m2.j(this.TAG, "resetEnableNestedScrolledStateImmediately cacheEnableNestedScrolledState:" + this.f118893u, null);
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            return false;
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.B = motionEvent.getRawY();
        return false;
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        if (this.enableNestScrolled) {
            return super.onNestedFling(target, f16, f17, z16);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        if (getDirection() == 1 && i17 > 0) {
            int translationY = getTranslationY() - ((float) i17) < 0.0f ? (int) getTranslationY() : i17;
            setTranslationY(getTranslationY() - translationY);
            consumed[0] = 0;
            consumed[1] = translationY;
            setTotalConsumed(getTotalConsumed() + translationY);
            m2.j(this.TAG, "nestedPreScroll translationY = " + getTranslationY() + ", consumedY = " + consumed[1], null);
            if (translationY != 0) {
                e(getTranslationY(), false, true);
            }
        }
        super.onNestedPreScroll(target, i16, i17, consumed);
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        o.g(target, "target");
        if (this.enableNestScrolled) {
            m2.j(this.TAG, "onNestedScroll, target = " + target, null);
            super.onNestedScroll(target, i16, i17, i18, i19);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        m2.j(this.TAG, "onNestedScrollAccepted, target = " + target, null);
        super.onNestedScrollAccepted(child, target, i16);
        this.f118898z.j(i16, 0);
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        if (this.enableNestScrolled) {
            return super.onStartNestedScroll(child, target, i16);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.widget.LiveBottomSheetPanel, android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View child) {
        o.g(child, "child");
        m2.j(this.TAG, "onStopNestedScroll", null);
        super.onStopNestedScroll(child);
        this.f118898z.k(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int actionMasked = ev5.getActionMasked();
        if (actionMasked == 1) {
            d();
        } else if (actionMasked == 2) {
            c(0, -((int) (ev5.getRawY() - this.B)));
            this.B = ev5.getRawY();
        }
        return true;
    }

    public final void setEnableNestScrolled(boolean z16) {
        m2.j(this.TAG, "enableNestScrolled to " + z16, null);
        this.enableNestScrolled = z16;
    }

    public final void setMaskView(View view) {
        this.maskView = view;
    }

    public final void setTranslationYChangedListener(l listener) {
        o.g(listener, "listener");
        this.A = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
