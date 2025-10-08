package bo2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import s65.x;

/* loaded from: classes2.dex */
public class q extends FinderDraggableLayout {
    public di5.l A;
    public di5.l B;
    public di5.l C;
    public di5.p D;
    public di5.p E;
    public di5.q F;
    public di5.s G;
    public View H;
    public FrameLayout I;

    /* renamed from: J */
    public FrameLayout f17202J;
    public FrameLayout K;
    public FrameLayout L;
    public boolean M;
    public co2.i N;
    public co2.i P;
    public co2.i Q;
    public co2.i R;
    public final Set S;
    public float T;
    public float U;
    public final List V;
    public boolean W;

    /* renamed from: l1 */
    public Paint f17203l1;

    /* renamed from: p0 */
    public boolean f17204p0;

    /* renamed from: p1 */
    public final float[] f17205p1;

    /* renamed from: q1 */
    public final float f17206q1;

    /* renamed from: r1 */
    public int f17207r1;

    /* renamed from: s1 */
    public int f17208s1;

    /* renamed from: t1 */
    public boolean f17209t1;

    /* renamed from: w */
    public di5.a f17210w;

    /* renamed from: x */
    public di5.l f17211x;

    /* renamed from: x0 */
    public final d f17212x0;

    /* renamed from: y */
    public di5.p f17213y;

    /* renamed from: y0 */
    public Paint f17214y0;

    /* renamed from: z */
    public di5.l f17215z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, a builder) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f17210w = c.f17186d;
        this.E = o.f17198d;
        this.F = n.f17197d;
        this.G = m.f17196d;
        this.S = new HashSet();
        this.T = -1.0f;
        this.V = new ArrayList();
        this.f17212x0 = new d();
        this.f17205p1 = new float[]{0.0f, 1.0f};
        this.f17206q1 = x.a(getContext(), 60.0f);
        this.T = builder.f17174a;
        this.U = builder.f17177d;
        boolean z16 = builder.f17175b;
        this.W = z16;
        setCancelSettleOnDown(!z16);
        this.f17204p0 = builder.f17176c;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.L = frameLayout;
        View viewInflate = ad.b(getContext()).inflate(R.layout.ag8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        setContainer(viewInflate);
        View viewFindViewById = getContainer().findViewById(R.id.d4n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setHeaderContainer((FrameLayout) viewFindViewById);
        View viewFindViewById2 = getContainer().findViewById(R.id.d4l);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setCenterContainer((FrameLayout) viewFindViewById2);
        View viewFindViewById3 = getContainer().findViewById(R.id.d4m);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.K = (FrameLayout) viewFindViewById3;
        getHeaderContainer().setOnClickListener(e.f17187d);
        getCenterContainer().setOnClickListener(f.f17188d);
        FrameLayout frameLayout2 = this.K;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("footerContainer");
            throw null;
        }
        frameLayout2.setOnClickListener(g.f17189d);
        View container = getContainer();
        RoundedCornerFrameLayout roundedCornerFrameLayout = container instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) container : null;
        if (roundedCornerFrameLayout != null) {
            float dimension = roundedCornerFrameLayout.getContext().getResources().getDimension(R.dimen.c9);
            roundedCornerFrameLayout.b(dimension, dimension, 0.0f, 0.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) this.U);
            layoutParams.gravity = 80;
            roundedCornerFrameLayout.setLayoutParams(layoutParams);
        }
        FrameLayout frameLayout3 = this.L;
        if (frameLayout3 == null) {
            kotlin.jvm.internal.o.o("backgroundContainer");
            throw null;
        }
        addView(frameLayout3);
        addView(getContainer());
        co2.i iVar = builder.f17178e;
        if (iVar != null) {
            setHeaderComponent(iVar);
        }
        co2.i iVar2 = builder.f17179f;
        if (iVar2 != null) {
            setCenterComponent(iVar2);
        }
        co2.i iVar3 = builder.f17180g;
        if (iVar3 != null) {
            setBackgroundComponent(iVar3);
        }
        Iterator it = ((HashSet) builder.f17181h).iterator();
        while (it.hasNext()) {
            co2.h callbackComponent = (co2.h) it.next();
            kotlin.jvm.internal.o.g(callbackComponent, "callbackComponent");
            callbackComponent.f25580a = this;
            ((HashSet) this.S).add(callbackComponent);
        }
        if (builder.f17185l != 0) {
            getContainer().setBackgroundColor(builder.f17185l);
        }
        d area = this.f17212x0;
        kotlin.jvm.internal.o.g(area, "area");
        ((ArrayList) this.V).add(area);
        Iterator it5 = ((ArrayList) builder.f17183j).iterator();
        while (it5.hasNext()) {
            b area2 = (b) it5.next();
            kotlin.jvm.internal.o.g(area2, "area");
            ((ArrayList) this.V).add(area2);
        }
        setLayoutParams(builder.f17182i);
        setContentView(getContainer());
        int i16 = builder.f17184k;
        if (i16 >= 0 && Math.abs(i16) <= 2) {
            this.edgeAttached = i16;
        }
        setPeekHeight(this.T);
        setExpandHeight(this.U);
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void d() {
        s(new h(this));
        di5.l lVar = this.f17215z;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(child, "child");
        if (!this.f17209t1) {
            return super.drawChild(canvas, child, j16);
        }
        int iSave = canvas.save();
        canvas.rotate(180.0f, this.f17207r1 / 2.0f, this.f17208s1 / 2.0f);
        float f16 = this.f17207r1;
        float f17 = this.f17206q1;
        Paint paint = this.f17203l1;
        kotlin.jvm.internal.o.d(paint);
        canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        canvas.restoreToCount(iSave);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, child, j16);
        int iSave2 = canvas.save();
        canvas.rotate(180.0f, this.f17207r1 / 2.0f, this.f17208s1 / 2.0f);
        float f18 = this.f17207r1;
        float f19 = this.f17206q1;
        Paint paint2 = this.f17214y0;
        kotlin.jvm.internal.o.d(paint2);
        canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
        canvas.restoreToCount(iSave2);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void e() {
        r((int) this.T, (int) this.U);
        di5.l lVar = this.B;
        if (lVar != null) {
            lVar.invoke(this);
        }
        s(new i(this));
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void f() {
        di5.l lVar = this.f17211x;
        if (lVar != null) {
            lVar.invoke(this);
        }
        s(new j(this));
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void g() {
        if (!this.f17204p0) {
            r((int) this.U, (int) this.T);
        }
        di5.l lVar = this.A;
        if (lVar != null) {
            lVar.invoke(this);
        }
        s(new k(this));
    }

    public final co2.i getBackgroundComponent() {
        return this.R;
    }

    public final co2.i getCenterComponent() {
        return this.P;
    }

    public final FrameLayout getCenterContainer() {
        FrameLayout frameLayout = this.f17202J;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("centerContainer");
        throw null;
    }

    public final View getContainer() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("container");
        throw null;
    }

    public final di5.a getContentReachTop() {
        return this.f17210w;
    }

    public final boolean getEnableFading() {
        return this.f17209t1;
    }

    public final co2.i getFooterComponent() {
        return this.Q;
    }

    public final co2.i getHeaderComponent() {
        return this.N;
    }

    public final FrameLayout getHeaderContainer() {
        FrameLayout frameLayout = this.I;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("headerContainer");
        throw null;
    }

    public final di5.l getOnDrawerClose() {
        return this.f17215z;
    }

    public final di5.l getOnDrawerDetach() {
        return this.C;
    }

    public final di5.l getOnDrawerExpand() {
        return this.B;
    }

    public final di5.l getOnDrawerOpen() {
        return this.f17211x;
    }

    public final di5.l getOnDrawerPeek() {
        return this.A;
    }

    public final di5.p getOnDrawerWillClose() {
        return this.f17213y;
    }

    public final di5.s getOnInterceptFling() {
        return this.G;
    }

    public final di5.q getOnInterceptScroll() {
        return this.F;
    }

    public final di5.p getOnInterceptTouch() {
        return this.E;
    }

    public final di5.p getOnTranslationChange() {
        return this.D;
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void h(r closeAction) {
        kotlin.jvm.internal.o.g(closeAction, "closeAction");
        s(new l(this, closeAction));
        di5.p pVar = this.f17213y;
        if (pVar != null) {
            pVar.invoke(this, closeAction);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public boolean i(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return this.M || (((Boolean) this.f17210w.invoke()).booleanValue() && f17 > 0.0f && ((Boolean) this.G.v(this, motionEvent, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0055  */
    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(boolean r5, float r6) {
        /*
            r4 = this;
            di5.a r0 = r4.f17210w
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L5a
            boolean r3 = r4.isDrawerOpen
            if (r3 == 0) goto L18
            boolean r3 = r4.M
            if (r3 != 0) goto L58
        L18:
            if (r0 == 0) goto L5a
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L58
            float r0 = r4.getTranslation()
            float r3 = r4.getBorderLow()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L2d
            r0 = r1
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 != 0) goto L55
            float r0 = r4.getTranslation()
            float r3 = r4.getBorderHigh()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L3e
            r0 = r1
            goto L3f
        L3e:
            r0 = r2
        L3f:
            if (r0 != 0) goto L55
            float r0 = r4.getTranslation()
            float r3 = r4.getBorderPeek()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L4f
            r0 = r1
            goto L50
        L4f:
            r0 = r2
        L50:
            if (r0 == 0) goto L53
            goto L55
        L53:
            r0 = r2
            goto L56
        L55:
            r0 = r1
        L56:
            if (r0 != 0) goto L5a
        L58:
            r0 = r1
            goto L5b
        L5a:
            r0 = r2
        L5b:
            if (r0 == 0) goto L74
            di5.q r0 = r4.F
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object r5 = r0.invoke(r4, r5, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L74
            goto L75
        L74:
            r1 = r2
        L75:
            if (r1 == 0) goto L80
            float r5 = r4.T
            int r5 = (int) r5
            float r6 = r4.U
            int r6 = (int) r6
            r4.r(r5, r6)
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bo2.q.j(boolean, float):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public boolean k(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        int action = e16.getAction();
        if (action == 0) {
            this.M = false;
            Iterator it = this.V.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((b) it.next()).O1(this).contains((int) e16.getX(), (int) e16.getY())) {
                    this.M = true;
                    break;
                }
            }
        } else if (action == 1 || action == 3) {
            this.M = false;
        }
        boolean z16 = this.isDrawerOpen && ((Boolean) this.E.invoke(this, e16)).booleanValue();
        if (!z16) {
            this.M = false;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void l(float f16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        di5.p pVar = this.D;
        if (pVar != null) {
            pVar.invoke(this, Float.valueOf(f16));
        }
        s(new p(this, f16, source));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        di5.l lVar = this.C;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(e16, "e");
        if (this.W) {
            Rect rectO1 = this.f17212x0.O1(this);
            int i16 = rectO1.top;
            int i17 = rectO1.bottom;
            if (i16 != i17) {
                rectO1.bottom = i17 + x.a(getContext(), 16.0f);
            }
            if (rectO1.contains((int) e16.getX(), (int) e16.getY())) {
                if (getTranslation() == getBorderExpand()) {
                    FinderDraggableLayout.p(this, 2, !getCanPeek(), null, false, null, 28, null);
                } else {
                    if (getTranslation() == getBorderPeek()) {
                        FinderDraggableLayout.p(this, -2, true, null, false, null, 28, null);
                    } else {
                        FinderDraggableLayout.p(this, 0, false, null, false, null, 31, null);
                    }
                }
            }
        }
        super.onSingleTapUp(e16);
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        t();
        this.f17207r1 = getWidth();
        this.f17208s1 = getHeight();
    }

    public final void r(int i16, int i17) {
        if (getContainer().getLayoutParams().height == i16) {
            View container = getContainer();
            ViewGroup.LayoutParams layoutParams = getContainer().getLayoutParams();
            layoutParams.height = i17;
            container.setLayoutParams(layoutParams);
            View container2 = getContainer();
            float f16 = i16 - i17;
            container2.setTranslationY(container2.getTranslationY() - f16);
            setOriginalTranslationY(getOriginalTranslationY() - f16);
        }
    }

    public final void s(di5.l lVar) {
        co2.i iVar = this.N;
        if (iVar != null) {
            lVar.invoke(iVar);
        }
        co2.i iVar2 = this.P;
        if (iVar2 != null) {
            lVar.invoke(iVar2);
        }
        co2.i iVar3 = this.Q;
        if (iVar3 != null) {
            lVar.invoke(iVar3);
        }
        co2.i iVar4 = this.R;
        if (iVar4 != null) {
            lVar.invoke(iVar4);
        }
        Iterator it = this.S.iterator();
        while (it.hasNext()) {
            lVar.invoke((co2.h) it.next());
        }
    }

    public final void setBackgroundComponent(co2.i component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.R = component;
        component.f25580a = this;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.L;
            if (frameLayout != null) {
                v(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("backgroundContainer");
                throw null;
            }
        }
    }

    public final void setCenterComponent(co2.i component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.P = component;
        component.f25580a = this;
        View viewA = component.a();
        if (viewA != null) {
            v(getCenterContainer(), viewA);
        }
    }

    public final void setCenterContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f17202J = frameLayout;
    }

    public final void setContainer(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.H = view;
    }

    public final void setContentReachTop(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.f17210w = aVar;
    }

    public final void setEnableFading(boolean z16) {
        this.f17209t1 = z16;
    }

    @Override // com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout
    public void setExpandHeight(float f16) {
        super.setExpandHeight(f16);
        if (this.U == f16) {
            return;
        }
        this.U = f16;
        setCurrentState(s.f17223f);
        View container = getContainer();
        RoundedCornerFrameLayout roundedCornerFrameLayout = container instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) container : null;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.getLayoutParams().height = (int) this.U;
            roundedCornerFrameLayout.requestLayout();
        }
    }

    public final void setExpandHeightAndLayoutIfNeeded(float f16) throws Resources.NotFoundException {
        super.setExpandHeight(f16);
        if (this.U == f16) {
            return;
        }
        this.U = f16;
        View container = getContainer();
        RoundedCornerFrameLayout roundedCornerFrameLayout = container instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) container : null;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.getLayoutParams().height = (int) this.U;
            roundedCornerFrameLayout.requestLayout();
        }
        if (getCurrentState() == s.f17222e) {
            FinderDraggableLayout.b(this, false, null, false, null, 10, null);
        }
    }

    public final void setFooterComponent(co2.i component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.Q = component;
        component.f25580a = this;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.K;
            if (frameLayout != null) {
                v(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("footerContainer");
                throw null;
            }
        }
    }

    public final void setHeaderComponent(co2.i component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.N = component;
        component.f25580a = this;
        View viewA = component.a();
        if (viewA != null) {
            v(getHeaderContainer(), viewA);
        }
    }

    public final void setHeaderContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.I = frameLayout;
    }

    public final void setOnDrawerClose(di5.l lVar) {
        this.f17215z = lVar;
    }

    public final void setOnDrawerDetach(di5.l lVar) {
        this.C = lVar;
    }

    public final void setOnDrawerExpand(di5.l lVar) {
        this.B = lVar;
    }

    public final void setOnDrawerOpen(di5.l lVar) {
        this.f17211x = lVar;
    }

    public final void setOnDrawerPeek(di5.l lVar) {
        this.A = lVar;
    }

    public final void setOnDrawerWillClose(di5.p pVar) {
        this.f17213y = pVar;
    }

    public final void setOnInterceptFling(di5.s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<set-?>");
        this.G = sVar;
    }

    public final void setOnInterceptScroll(di5.q qVar) {
        kotlin.jvm.internal.o.g(qVar, "<set-?>");
        this.F = qVar;
    }

    public final void setOnInterceptTouch(di5.p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<set-?>");
        this.E = pVar;
    }

    public final void setOnTranslationChange(di5.p pVar) {
        this.D = pVar;
    }

    public final void setPeekHeightAndLayoutIfNeeded(float f16) {
        if (this.T == f16) {
            return;
        }
        this.T = f16;
        if (getCurrentState() != s.f17222e) {
            setPeekHeight(f16);
        } else {
            q(f16);
            requestLayout();
        }
    }

    public final void t() {
        Paint paint = new Paint(1);
        this.f17214y0 = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f17214y0;
        kotlin.jvm.internal.o.d(paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        int[] iArr = {a3.a(R.color.aaw), 0};
        Paint paint3 = this.f17214y0;
        kotlin.jvm.internal.o.d(paint3);
        paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f17206q1, iArr, this.f17205p1, Shader.TileMode.CLAMP));
        Paint paint4 = new Paint();
        this.f17203l1 = paint4;
        paint4.setColor(a3.a(R.color.aaw));
    }

    public final void u(boolean z16) {
        if (z16 && this.f17214y0 == null) {
            t();
        }
        if (this.f17209t1 != z16) {
            postInvalidate();
        }
        this.f17209t1 = z16;
    }

    public final void v(ViewGroup viewGroup, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view);
    }
}
