package d94;

import android.content.Context;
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
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public class b0 extends TingPlayerDraggableLayout {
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
    public FrameLayout f209246J;
    public boolean K;
    public e94.g L;
    public e94.g M;
    public e94.g N;
    public e94.g P;
    public final Set Q;
    public float R;
    public float S;
    public final List T;
    public final o U;
    public Paint V;
    public Paint W;

    /* renamed from: l1 */
    public int f209247l1;

    /* renamed from: p0 */
    public final float[] f209248p0;

    /* renamed from: p1 */
    public boolean f209249p1;

    /* renamed from: v */
    public di5.a f209250v;

    /* renamed from: w */
    public di5.l f209251w;

    /* renamed from: x */
    public di5.l f209252x;

    /* renamed from: x0 */
    public final float f209253x0;

    /* renamed from: y */
    public di5.l f209254y;

    /* renamed from: y0 */
    public int f209255y0;

    /* renamed from: z */
    public di5.l f209256z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, l builder) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f209250v = n.f209303d;
        this.C = z.f209314d;
        this.D = y.f209313d;
        this.E = x.f209312d;
        this.Q = new HashSet();
        this.R = -1.0f;
        this.T = new ArrayList();
        this.U = new o();
        this.f209248p0 = new float[]{0.0f, 1.0f};
        this.f209253x0 = s65.x.a(getContext(), 60.0f);
        this.R = -1.0f;
        this.S = builder.f209296a;
        setCancelSettleOnDown(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f209246J = frameLayout;
        View viewInflate = ad.b(getContext()).inflate(R.layout.d14, (ViewGroup) null);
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
        getHeaderContainer().setOnClickListener(p.f209304d);
        getCenterContainer().setOnClickListener(q.f209305d);
        FrameLayout frameLayout2 = this.I;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("footerContainer");
            throw null;
        }
        frameLayout2.setOnClickListener(r.f209306d);
        View container = getContainer();
        FrameLayout frameLayout3 = container instanceof FrameLayout ? (FrameLayout) container : null;
        if (frameLayout3 != null) {
            getContainer().setOutlineProvider(new s(frameLayout3.getContext().getResources().getDimension(R.dimen.c9)));
            getContainer().setClipToOutline(true);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) this.S);
            layoutParams.gravity = 80;
            frameLayout3.setLayoutParams(layoutParams);
        }
        FrameLayout frameLayout4 = this.f209246J;
        if (frameLayout4 == null) {
            kotlin.jvm.internal.o.o("backgroundContainer");
            throw null;
        }
        addView(frameLayout4);
        addView(getContainer());
        e94.g gVar = builder.f209297b;
        if (gVar != null) {
            setHeaderComponent(gVar);
        }
        e94.g gVar2 = builder.f209298c;
        if (gVar2 != null) {
            setCenterComponent(gVar2);
        }
        Iterator it = ((HashSet) builder.f209299d).iterator();
        while (it.hasNext()) {
            e94.f callbackComponent = (e94.f) it.next();
            kotlin.jvm.internal.o.g(callbackComponent, "callbackComponent");
            ((HashSet) this.Q).add(callbackComponent);
        }
        o area = this.U;
        kotlin.jvm.internal.o.g(area, "area");
        ((ArrayList) this.T).add(area);
        Iterator it5 = ((ArrayList) builder.f209301f).iterator();
        while (it5.hasNext()) {
            m area2 = (m) it5.next();
            kotlin.jvm.internal.o.g(area2, "area");
            ((ArrayList) this.T).add(area2);
        }
        setLayoutParams(builder.f209300e);
        setContentView(getContainer());
        int i16 = builder.f209302g;
        if (i16 >= 0 && Math.abs(i16) <= 2) {
            this.edgeAttached = i16;
        }
        setPeekHeight(this.R);
        setExpandHeight(this.S);
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public void b() {
        di5.l lVar = this.f209252x;
        if (lVar != null) {
            lVar.invoke(this);
        }
        l(new t(this));
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public void c() {
        k((int) this.R, (int) this.S);
        di5.l lVar = this.f209256z;
        if (lVar != null) {
            lVar.invoke(this);
        }
        l(new u(this));
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public void d() {
        di5.l lVar = this.f209251w;
        if (lVar != null) {
            lVar.invoke(this);
        }
        l(new v(this));
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(child, "child");
        if (!this.f209249p1) {
            return super.drawChild(canvas, child, j16);
        }
        int iSave = canvas.save();
        canvas.rotate(180.0f, this.f209255y0 / 2.0f, this.f209247l1 / 2.0f);
        float f16 = this.f209255y0;
        float f17 = this.f209253x0;
        Paint paint = this.W;
        kotlin.jvm.internal.o.d(paint);
        canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        canvas.restoreToCount(iSave);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, child, j16);
        int iSave2 = canvas.save();
        canvas.rotate(180.0f, this.f209255y0 / 2.0f, this.f209247l1 / 2.0f);
        float f18 = this.f209255y0;
        float f19 = this.f209253x0;
        Paint paint2 = this.V;
        kotlin.jvm.internal.o.d(paint2);
        canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
        canvas.restoreToCount(iSave2);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public void e() {
        k((int) this.S, (int) this.R);
        di5.l lVar = this.f209254y;
        if (lVar != null) {
            lVar.invoke(this);
        }
        l(new w(this));
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public boolean f(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return this.K || (((Boolean) this.f209250v.invoke()).booleanValue() && f17 > 0.0f && ((Boolean) this.E.v(this, motionEvent, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0055  */
    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(boolean r5, float r6) {
        /*
            r4 = this;
            di5.a r0 = r4.f209250v
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L5a
            boolean r3 = r4.isDrawerOpen
            if (r3 == 0) goto L18
            boolean r3 = r4.K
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
            di5.q r0 = r4.D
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
            float r5 = r4.R
            int r5 = (int) r5
            float r6 = r4.S
            int r6 = (int) r6
            r4.k(r5, r6)
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d94.b0.g(boolean, float):boolean");
    }

    public final e94.g getBackgroundComponent() {
        return this.P;
    }

    public final e94.g getCenterComponent() {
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
        return this.f209250v;
    }

    public final boolean getEnableFading() {
        return this.f209249p1;
    }

    public final e94.g getFooterComponent() {
        return this.N;
    }

    public final e94.g getHeaderComponent() {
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
        return this.f209252x;
    }

    public final di5.l getOnDrawerDetach() {
        return this.A;
    }

    public final di5.l getOnDrawerExpand() {
        return this.f209256z;
    }

    public final di5.l getOnDrawerOpen() {
        return this.f209251w;
    }

    public final di5.l getOnDrawerPeek() {
        return this.f209254y;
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

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public boolean h(MotionEvent e16) {
        View viewA;
        kotlin.jvm.internal.o.g(e16, "e");
        int action = e16.getAction();
        if (action == 0) {
            this.K = false;
            Iterator it = ((ArrayList) this.T).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ((o) ((m) it.next())).getClass();
                Rect rect = new Rect();
                e94.g headerComponent = getHeaderComponent();
                if (headerComponent != null && (viewA = headerComponent.a()) != null) {
                    viewA.getGlobalVisibleRect(rect);
                }
                if (rect.contains((int) e16.getX(), (int) e16.getY())) {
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
        return z16;
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
    public void i(float f16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        di5.p pVar = this.B;
        if (pVar != null) {
            pVar.invoke(this, Float.valueOf(f16));
        }
        l(new a0(this, f16, source));
    }

    public final void k(int i16, int i17) {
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

    public final void l(di5.l lVar) {
        e94.g gVar = this.L;
        if (gVar != null) {
            lVar.invoke(gVar);
        }
        e94.g gVar2 = this.M;
        if (gVar2 != null) {
            lVar.invoke(gVar2);
        }
        e94.g gVar3 = this.N;
        if (gVar3 != null) {
            lVar.invoke(gVar3);
        }
        e94.g gVar4 = this.P;
        if (gVar4 != null) {
            lVar.invoke(gVar4);
        }
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            lVar.invoke((e94.f) it.next());
        }
    }

    public final void m(ViewGroup viewGroup, View view) {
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

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout, android.view.GestureDetector.OnGestureListener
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
        paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f209253x0, iArr, this.f209248p0, Shader.TileMode.CLAMP));
        Paint paint4 = new Paint();
        this.W = paint4;
        paint4.setColor(a3.a(R.color.aaw));
        this.f209255y0 = getWidth();
        this.f209247l1 = getHeight();
    }

    public final void setBackgroundComponent(e94.g component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.P = component;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.f209246J;
            if (frameLayout != null) {
                m(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("backgroundContainer");
                throw null;
            }
        }
    }

    public final void setCenterComponent(e94.g component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.M = component;
        View viewA = component.a();
        if (viewA != null) {
            m(getCenterContainer(), viewA);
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
        this.f209250v = aVar;
    }

    public final void setEnableFading(boolean z16) {
        this.f209249p1 = z16;
    }

    @Override // com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout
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

    public final void setFooterComponent(e94.g component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.N = component;
        View viewA = component.a();
        if (viewA != null) {
            FrameLayout frameLayout = this.I;
            if (frameLayout != null) {
                m(frameLayout, viewA);
            } else {
                kotlin.jvm.internal.o.o("footerContainer");
                throw null;
            }
        }
    }

    public final void setHeaderComponent(e94.g component) {
        kotlin.jvm.internal.o.g(component, "component");
        this.L = component;
        View viewA = component.a();
        if (viewA != null) {
            m(getHeaderContainer(), viewA);
        }
    }

    public final void setHeaderContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.G = frameLayout;
    }

    public final void setOnDrawerClose(di5.l lVar) {
        this.f209252x = lVar;
    }

    public final void setOnDrawerDetach(di5.l lVar) {
        this.A = lVar;
    }

    public final void setOnDrawerExpand(di5.l lVar) {
        this.f209256z = lVar;
    }

    public final void setOnDrawerOpen(di5.l lVar) {
        this.f209251w = lVar;
    }

    public final void setOnDrawerPeek(di5.l lVar) {
        this.f209254y = lVar;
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
