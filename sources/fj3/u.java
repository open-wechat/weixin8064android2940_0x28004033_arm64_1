package fj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import s65.x;

/* loaded from: classes6.dex */
public class u extends MMCustomDraggableLayout {
    public di5.l A;
    public di5.p B;
    public di5.p C;
    public di5.q D;
    public di5.s E;
    public View F;
    public FrameLayout G;
    public FrameLayout H;
    public FrameLayout I;

    /* renamed from: J */
    public FrameLayout f229820J;
    public boolean K;
    public gj3.c L;
    public gj3.c M;
    public gj3.c N;
    public gj3.c P;
    public final Set Q;
    public float R;
    public float S;
    public final List T;
    public final i U;
    public Paint V;
    public Paint W;

    /* renamed from: l1 */
    public int f229821l1;

    /* renamed from: p0 */
    public final float[] f229822p0;

    /* renamed from: p1 */
    public boolean f229823p1;

    /* renamed from: v */
    public di5.a f229824v;

    /* renamed from: w */
    public di5.l f229825w;

    /* renamed from: x */
    public di5.l f229826x;

    /* renamed from: x0 */
    public final float f229827x0;

    /* renamed from: y */
    public di5.l f229828y;

    /* renamed from: y0 */
    public int f229829y0;

    /* renamed from: z */
    public di5.l f229830z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, f builder) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f229824v = h.f229806d;
        this.C = s.f229816d;
        this.D = r.f229815d;
        this.E = q.f229814d;
        this.Q = new HashSet();
        this.R = -1.0f;
        this.T = new ArrayList();
        this.U = new i();
        this.f229822p0 = new float[]{0.0f, 1.0f};
        this.f229827x0 = x.a(getContext(), 60.0f);
        this.R = -1.0f;
        this.S = builder.f229798a;
        setCancelSettleOnDown(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f229820J = frameLayout;
        View viewInflate = ad.b(getContext()).inflate(R.layout.dbq, (ViewGroup) null);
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
        this.I = (FrameLayout) viewFindViewById3;
        getHeaderContainer().setContentDescription(is4.a.r(getContext(), R.string.so));
        getHeaderContainer().setOnClickListener(new j(this));
        getCenterContainer().setOnClickListener(k.f229808d);
        FrameLayout frameLayout2 = this.I;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("footerContainer");
            throw null;
        }
        frameLayout2.setOnClickListener(l.f229809d);
        View container = getContainer();
        RoundedCornerFrameLayout roundedCornerFrameLayout = container instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) container : null;
        if (roundedCornerFrameLayout != null) {
            float dimension = roundedCornerFrameLayout.getContext().getResources().getDimension(R.dimen.c9);
            roundedCornerFrameLayout.b(dimension, dimension, 0.0f, 0.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) this.S);
            layoutParams.gravity = 80;
            roundedCornerFrameLayout.setLayoutParams(layoutParams);
        }
        FrameLayout frameLayout3 = this.f229820J;
        if (frameLayout3 == null) {
            kotlin.jvm.internal.o.o("backgroundContainer");
            throw null;
        }
        addView(frameLayout3);
        addView(getContainer());
        gj3.c cVar = builder.f229799b;
        if (cVar != null) {
            setHeaderComponent(cVar);
        }
        gj3.c cVar2 = builder.f229800c;
        if (cVar2 != null) {
            setCenterComponent(cVar2);
        }
        gj3.c cVar3 = builder.f229801d;
        if (cVar3 != null) {
            setBackgroundComponent(cVar3);
        }
        Iterator it = ((HashSet) builder.f229802e).iterator();
        while (it.hasNext()) {
            gj3.i callbackComponent = (gj3.i) it.next();
            kotlin.jvm.internal.o.g(callbackComponent, "callbackComponent");
            callbackComponent.f247320a = this;
            ((HashSet) this.Q).add(callbackComponent);
        }
        i area = this.U;
        kotlin.jvm.internal.o.g(area, "area");
        ((ArrayList) this.T).add(area);
        Iterator it5 = ((ArrayList) builder.f229804g).iterator();
        while (it5.hasNext()) {
            g area2 = (g) it5.next();
            kotlin.jvm.internal.o.g(area2, "area");
            ((ArrayList) this.T).add(area2);
        }
        setLayoutParams(builder.f229803f);
        setContentView(getContainer());
        int i16 = builder.f229805h;
        if (i16 >= 0 && Math.abs(i16) <= 2) {
            this.edgeAttached = i16;
        }
        setPeekHeight(this.R);
        setExpandHeight(this.S);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void d() {
        di5.l lVar = this.f229826x;
        if (lVar != null) {
            lVar.invoke(this);
        }
        n(new m(this));
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(child, "child");
        if (!this.f229823p1) {
            return super.drawChild(canvas, child, j16);
        }
        int iSave = canvas.save();
        canvas.rotate(180.0f, this.f229829y0 / 2.0f, this.f229821l1 / 2.0f);
        float f16 = this.f229829y0;
        float f17 = this.f229827x0;
        Paint paint = this.W;
        kotlin.jvm.internal.o.d(paint);
        canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        canvas.restoreToCount(iSave);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, child, j16);
        int iSave2 = canvas.save();
        canvas.rotate(180.0f, this.f229829y0 / 2.0f, this.f229821l1 / 2.0f);
        float f18 = this.f229829y0;
        float f19 = this.f229827x0;
        Paint paint2 = this.V;
        kotlin.jvm.internal.o.d(paint2);
        canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
        canvas.restoreToCount(iSave2);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void e() {
        m((int) this.R, (int) this.S);
        di5.l lVar = this.f229830z;
        if (lVar != null) {
            lVar.invoke(this);
        }
        n(new n(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void f() {
        di5.l lVar = this.f229825w;
        if (lVar != null) {
            lVar.invoke(this);
        }
        n(new o(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void g() {
        m((int) this.S, (int) this.R);
        di5.l lVar = this.f229828y;
        if (lVar != null) {
            lVar.invoke(this);
        }
        n(new p(this));
    }

    public final gj3.c getBackgroundComponent() {
        return this.P;
    }

    public final gj3.c getCenterComponent() {
        return this.M;
    }

    public final FrameLayout getCenterContainer() {
        FrameLayout frameLayout = this.H;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("centerContainer");
        throw null;
    }

    public final View getContainer() {
        View view = this.F;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("container");
        throw null;
    }

    public final di5.a getContentReachTop() {
        return this.f229824v;
    }

    public final boolean getEnableFading() {
        return this.f229823p1;
    }

    public final gj3.c getFooterComponent() {
        return this.N;
    }

    public final gj3.c getHeaderComponent() {
        return this.L;
    }

    public final FrameLayout getHeaderContainer() {
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("headerContainer");
        throw null;
    }

    public final di5.l getOnDrawerClose() {
        return this.f229826x;
    }

    public final di5.l getOnDrawerDetach() {
        return this.A;
    }

    public final di5.l getOnDrawerExpand() {
        return this.f229830z;
    }

    public final di5.l getOnDrawerOpen() {
        return this.f229825w;
    }

    public final di5.l getOnDrawerPeek() {
        return this.f229828y;
    }

    public final di5.s getOnInterceptFling() {
        return this.E;
    }

    public final di5.q getOnInterceptScroll() {
        return this.D;
    }

    public final di5.p getOnInterceptTouch() {
        return this.C;
    }

    public final di5.p getOnTranslationChange() {
        return this.B;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public boolean h(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return this.K || (((Boolean) this.f229824v.invoke()).booleanValue() && f17 > 0.0f && ((Boolean) this.E.v(this, motionEvent, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public boolean i(boolean z16, float f16) {
        boolean z17;
        boolean zBooleanValue = ((Boolean) this.f229824v.invoke()).booleanValue();
        if (z16) {
            z17 = false;
        } else {
            z17 = this.isDrawerOpen && this.K && zBooleanValue && (f16 < 0.0f || !b());
            b();
        }
        boolean z18 = z17 && ((Boolean) this.D.invoke(this, Boolean.valueOf(z16), Float.valueOf(f16))).booleanValue();
        if (z18) {
            m((int) this.R, (int) this.S);
        }
        return z18;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public boolean j(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        int action = e16.getAction();
        if (action == 0) {
            this.K = false;
            Iterator it = this.T.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((g) it.next()).a(this).contains((int) e16.getX(), (int) e16.getY())) {
                    this.K = true;
                    break;
                }
            }
        } else if (action == 1 || action == 3) {
            this.K = false;
        }
        boolean z16 = this.isDrawerOpen && ((Boolean) this.C.invoke(this, e16)).booleanValue();
        if (!z16) {
            this.K = false;
        }
        e16.getAction();
        e16.getX();
        e16.getY();
        return z16;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void k(float f16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        di5.p pVar = this.B;
        if (pVar != null) {
            pVar.invoke(this, Float.valueOf(f16));
        }
        n(new t(this, f16, source));
    }

    public final void m(int i16, int i17) {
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

    public final void n(di5.l lVar) {
        gj3.c cVar = this.L;
        if (cVar != null) {
            lVar.invoke(cVar);
        }
        gj3.c cVar2 = this.M;
        if (cVar2 != null) {
            lVar.invoke(cVar2);
        }
        gj3.c cVar3 = this.N;
        if (cVar3 != null) {
            lVar.invoke(cVar3);
        }
        gj3.c cVar4 = this.P;
        if (cVar4 != null) {
            lVar.invoke(cVar4);
        }
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            lVar.invoke((gj3.i) it.next());
        }
    }

    public final void o(ViewGroup viewGroup, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        di5.l lVar = this.A;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        super.onSingleTapUp(e16);
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Paint paint = new Paint(1);
        this.V = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.V;
        kotlin.jvm.internal.o.d(paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        int[] iArr = {a3.a(R.color.aaw), 0};
        Paint paint3 = this.V;
        kotlin.jvm.internal.o.d(paint3);
        paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f229827x0, iArr, this.f229822p0, Shader.TileMode.CLAMP));
        Paint paint4 = new Paint();
        this.W = paint4;
        paint4.setColor(a3.a(R.color.aaw));
        this.f229829y0 = getWidth();
        this.f229821l1 = getHeight();
    }

    public final void setBackgroundComponent(gj3.c component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.P = component;
        component.f247320a = this;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.f229820J;
            if (frameLayout != null) {
                o(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("backgroundContainer");
                throw null;
            }
        }
    }

    public final void setCenterComponent(gj3.c component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.M = component;
        component.f247320a = this;
        View viewA = component.a();
        if (viewA != null) {
            o(getCenterContainer(), viewA);
        }
    }

    public final void setCenterContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.H = frameLayout;
    }

    public final void setContainer(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.F = view;
    }

    public final void setContentReachTop(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.f229824v = aVar;
    }

    public final void setEnableFading(boolean z16) {
        this.f229823p1 = z16;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout
    public void setExpandHeight(float f16) {
        super.setExpandHeight(f16);
        if (this.S == f16) {
            return;
        }
        this.S = f16;
        View container = getContainer();
        RoundedCornerFrameLayout roundedCornerFrameLayout = container instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) container : null;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.getLayoutParams().height = (int) this.S;
            roundedCornerFrameLayout.requestLayout();
        }
    }

    public final void setFooterComponent(gj3.c component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.N = component;
        component.f247320a = this;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.I;
            if (frameLayout != null) {
                o(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("footerContainer");
                throw null;
            }
        }
    }

    public final void setHeaderComponent(gj3.c component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.L = component;
        component.f247320a = this;
        View viewA = component.a();
        if (viewA != null) {
            o(getHeaderContainer(), viewA);
        }
    }

    public final void setHeaderContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.G = frameLayout;
    }

    public final void setOnDrawerClose(di5.l lVar) {
        this.f229826x = lVar;
    }

    public final void setOnDrawerDetach(di5.l lVar) {
        this.A = lVar;
    }

    public final void setOnDrawerExpand(di5.l lVar) {
        this.f229830z = lVar;
    }

    public final void setOnDrawerOpen(di5.l lVar) {
        this.f229825w = lVar;
    }

    public final void setOnDrawerPeek(di5.l lVar) {
        this.f229828y = lVar;
    }

    public final void setOnInterceptFling(di5.s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<set-?>");
        this.E = sVar;
    }

    public final void setOnInterceptScroll(di5.q qVar) {
        kotlin.jvm.internal.o.g(qVar, "<set-?>");
        this.D = qVar;
    }

    public final void setOnInterceptTouch(di5.p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<set-?>");
        this.C = pVar;
    }

    public final void setOnTranslationChange(di5.p pVar) {
        this.B = pVar;
    }
}
