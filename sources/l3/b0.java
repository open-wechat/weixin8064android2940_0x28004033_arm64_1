package l3;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.lifecycle.n1;
import androidx.lifecycle.o1;
import com.tencent.mm.R;
import j1.d5;
import j1.e1;
import j1.e4;
import j1.g1;
import j1.k3;
import j1.p4;
import j1.r4;
import j1.u2;
import j1.w1;
import j1.y0;
import java.util.UUID;
import q2.c1;

/* loaded from: classes12.dex */
public final class b0 extends AbstractComposeView {
    public final Rect A;
    public final u2 B;
    public boolean C;
    public final int[] D;

    /* renamed from: n, reason: collision with root package name */
    public di5.a f295396n;

    /* renamed from: o, reason: collision with root package name */
    public g0 f295397o;

    /* renamed from: p, reason: collision with root package name */
    public String f295398p;

    /* renamed from: q, reason: collision with root package name */
    public final View f295399q;

    /* renamed from: r, reason: collision with root package name */
    public final c0 f295400r;

    /* renamed from: s, reason: collision with root package name */
    public final WindowManager f295401s;

    /* renamed from: t, reason: collision with root package name */
    public final WindowManager.LayoutParams f295402t;

    /* renamed from: u, reason: collision with root package name */
    public f0 f295403u;

    /* renamed from: v, reason: collision with root package name */
    public i3.s f295404v;

    /* renamed from: w, reason: collision with root package name */
    public final u2 f295405w;

    /* renamed from: x, reason: collision with root package name */
    public final u2 f295406x;

    /* renamed from: y, reason: collision with root package name */
    public i3.o f295407y;

    /* renamed from: z, reason: collision with root package name */
    public final d5 f295408z;

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(di5.a aVar, g0 properties, String testTag, View composeView, i3.f density, f0 initialPositionProvider, UUID popupId, c0 c0Var, int i16, kotlin.jvm.internal.i iVar) {
        c0 popupLayoutHelper;
        if ((i16 & 128) != 0) {
            popupLayoutHelper = Build.VERSION.SDK_INT >= 29 ? new d0() : new e0();
        } else {
            popupLayoutHelper = c0Var;
        }
        kotlin.jvm.internal.o.g(properties, "properties");
        kotlin.jvm.internal.o.g(testTag, "testTag");
        kotlin.jvm.internal.o.g(composeView, "composeView");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(initialPositionProvider, "initialPositionProvider");
        kotlin.jvm.internal.o.g(popupId, "popupId");
        kotlin.jvm.internal.o.g(popupLayoutHelper, "popupLayoutHelper");
        Context context = composeView.getContext();
        kotlin.jvm.internal.o.f(context, "composeView.context");
        super(context, null, 0, 6, null);
        this.f295396n = aVar;
        this.f295397o = properties;
        this.f295398p = testTag;
        this.f295399q = composeView;
        this.f295400r = popupLayoutHelper;
        Object systemService = composeView.getContext().getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.f295401s = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = (layoutParams.flags & (-8552473)) | 262144;
        layoutParams.type = 1002;
        layoutParams.token = composeView.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(composeView.getContext().getResources().getString(R.string.bny));
        this.f295402t = layoutParams;
        this.f295403u = initialPositionProvider;
        this.f295404v = i3.s.Ltr;
        this.f295405w = r4.c(null, null, 2, null);
        this.f295406x = r4.c(null, null, 2, null);
        this.f295408z = r4.a(new a0(this));
        this.A = new Rect();
        setId(android.R.id.content);
        setTag(R.id.p28, n1.a(composeView));
        setTag(R.id.p2_, o1.a(composeView));
        h5.i.b(this, h5.i.a(composeView));
        setTag(R.id.c8z, "Popup:" + popupId);
        setClipChildren(false);
        setElevation(density.Q((float) 30));
        setOutlineProvider(new y());
        this.B = r4.c(x.f295455a, null, 2, null);
        this.D = new int[2];
    }

    private final di5.p getContent() {
        return (di5.p) this.B.getValue();
    }

    private final int getDisplayHeight() {
        return fi5.d.b(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return fi5.d.b(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o2.z getParentLayoutCoordinates() {
        return (o2.z) this.f295406x.getValue();
    }

    private final void setClippingEnabled(boolean z16) {
        WindowManager.LayoutParams layoutParams = this.f295402t;
        layoutParams.flags = z16 ? layoutParams.flags & (-513) : layoutParams.flags | 512;
        ((e0) this.f295400r).b(this.f295401s, this, layoutParams);
    }

    private final void setContent(di5.p pVar) {
        ((p4) this.B).setValue(pVar);
    }

    private final void setIsFocusable(boolean z16) {
        WindowManager.LayoutParams layoutParams = this.f295402t;
        layoutParams.flags = !z16 ? layoutParams.flags | 8 : layoutParams.flags & (-9);
        ((e0) this.f295400r).b(this.f295401s, this, layoutParams);
    }

    private final void setParentLayoutCoordinates(o2.z zVar) {
        ((p4) this.f295406x).setValue(zVar);
    }

    private final void setSecurePolicy(h0 h0Var) {
        View view = this.f295399q;
        kotlin.jvm.internal.o.g(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z16 = true;
        boolean z17 = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        kotlin.jvm.internal.o.g(h0Var, "<this>");
        int iOrdinal = h0Var.ordinal();
        if (iOrdinal == 0) {
            z16 = z17;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            z16 = false;
        }
        WindowManager.LayoutParams layoutParams3 = this.f295402t;
        layoutParams3.flags = z16 ? layoutParams3.flags | 8192 : layoutParams3.flags & (-8193);
        ((e0) this.f295400r).b(this.f295401s, this, layoutParams3);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void a(j1.o oVar, int i16) {
        Object obj = e1.f275590a;
        y0 y0Var = (y0) oVar;
        y0Var.V(-857613600);
        getContent().invoke(y0Var, 0);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new z(this, i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        KeyEvent.DispatcherState keyDispatcherState;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getKeyCode() == 4 && this.f295397o.f295423b) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(event);
            }
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(event, this);
                }
                return true;
            }
            if (event.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                di5.a aVar = this.f295396n;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void f(boolean z16, int i16, int i17, int i18, int i19) {
        super.f(z16, i16, i17, i18, i19);
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f295402t;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        ((e0) this.f295400r).b(this.f295401s, this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void g(int i16, int i17) {
        this.f295397o.getClass();
        super.g(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) ((w1) this.f295408z).getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f295402t;
    }

    public final i3.s getParentLayoutDirection() {
        return this.f295404v;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final i3.q m321getPopupContentSizebOM6tXw() {
        return (i3.q) this.f295405w.getValue();
    }

    public final f0 getPositionProvider() {
        return this.f295403u;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.C;
    }

    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f295398p;
    }

    public View getViewRoot() {
        return null;
    }

    public final void k(g1 parent, di5.p content) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(content, "content");
        setParentCompositionContext(parent);
        setContent(content);
        this.C = true;
    }

    public final void l(di5.a aVar, g0 properties, String testTag, i3.s layoutDirection) {
        int i16;
        kotlin.jvm.internal.o.g(properties, "properties");
        kotlin.jvm.internal.o.g(testTag, "testTag");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        this.f295396n = aVar;
        this.f295397o = properties;
        this.f295398p = testTag;
        setIsFocusable(properties.f295422a);
        setSecurePolicy(properties.f295425d);
        setClippingEnabled(properties.f295427f);
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal != 0) {
            i16 = 1;
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
        } else {
            i16 = 0;
        }
        super.setLayoutDirection(i16);
    }

    public final void m() {
        o2.z parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null) {
            return;
        }
        c1 c1Var = (c1) parentLayoutCoordinates;
        long j16 = c1Var.f316014f;
        long jR0 = c1Var.r0(z1.e.f441007b);
        long jA = i3.n.a(fi5.d.b(z1.e.c(jR0)), fi5.d.b(z1.e.d(jR0)));
        int i16 = (int) (jA >> 32);
        i3.o oVar = new i3.o(i16, i3.m.b(jA), ((int) (j16 >> 32)) + i16, i3.m.b(jA) + i3.q.b(j16));
        if (kotlin.jvm.internal.o.b(oVar, this.f295407y)) {
            return;
        }
        this.f295407y = oVar;
        o();
    }

    public final void n(o2.z parentLayoutCoordinates) {
        kotlin.jvm.internal.o.g(parentLayoutCoordinates, "parentLayoutCoordinates");
        setParentLayoutCoordinates(parentLayoutCoordinates);
        m();
    }

    public final void o() {
        i3.q qVarM321getPopupContentSizebOM6tXw;
        long jA;
        i3.o oVar = this.f295407y;
        if (oVar == null || (qVarM321getPopupContentSizebOM6tXw = m321getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        c0 c0Var = this.f295400r;
        ((e0) c0Var).getClass();
        View composeView = this.f295399q;
        kotlin.jvm.internal.o.g(composeView, "composeView");
        Rect outRect = this.A;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        composeView.getWindowVisibleDisplayFrame(outRect);
        long jA2 = i3.r.a(outRect.right - outRect.left, outRect.bottom - outRect.top);
        f0 f0Var = this.f295403u;
        i3.s layoutDirection = this.f295404v;
        g1.l lVar = (g1.l) f0Var;
        lVar.getClass();
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        int iOrdinal = lVar.f234861a.ordinal();
        long j16 = lVar.f234862b;
        int i16 = oVar.f266509b;
        int i17 = oVar.f266508a;
        if (iOrdinal != 0) {
            long j17 = qVarM321getPopupContentSizebOM6tXw.f266512a;
            if (iOrdinal == 1) {
                jA = i3.n.a((i17 + ((int) (j16 >> 32))) - ((int) (j17 >> 32)), i16 + i3.m.b(j16));
            } else {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
                int i18 = i3.m.f266506c;
                jA = i3.n.a((i17 + ((int) (j16 >> 32))) - (((int) (j17 >> 32)) / 2), i16 + i3.m.b(j16));
            }
        } else {
            jA = i3.n.a(i17 + ((int) (j16 >> 32)), i16 + i3.m.b(j16));
        }
        WindowManager.LayoutParams layoutParams = this.f295402t;
        layoutParams.x = (int) (jA >> 32);
        layoutParams.y = i3.m.b(jA);
        if (this.f295397o.f295426e) {
            c0Var.a(this, (int) (jA2 >> 32), i3.q.b(jA2));
        }
        ((e0) c0Var).b(this.f295401s, this, layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f295397o.f295424c) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z16 = false;
        if ((motionEvent != null && motionEvent.getAction() == 0) && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            di5.a aVar = this.f295396n;
            if (aVar != null) {
                aVar.invoke();
            }
            return true;
        }
        if (motionEvent != null && motionEvent.getAction() == 4) {
            z16 = true;
        }
        if (!z16) {
            return super.onTouchEvent(motionEvent);
        }
        di5.a aVar2 = this.f295396n;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i16) {
    }

    public final void setParentLayoutDirection(i3.s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<set-?>");
        this.f295404v = sVar;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m322setPopupContentSizefhxjrPA(i3.q qVar) {
        ((p4) this.f295405w).setValue(qVar);
    }

    public final void setPositionProvider(f0 f0Var) {
        kotlin.jvm.internal.o.g(f0Var, "<set-?>");
        this.f295403u = f0Var;
    }

    public final void setTestTag(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f295398p = str;
    }
}
