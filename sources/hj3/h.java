package hj3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.PhotoTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.cropview.TouchEventLayout;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.vp;

/* loaded from: classes10.dex */
public final class h extends TouchEventLayout implements kj3.n, jk3.s {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final View E;
    public final int F;
    public long G;
    public di5.l H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final float[] f262180J;
    public final Runnable K;

    /* renamed from: n, reason: collision with root package name */
    public kj3.d f262181n;

    /* renamed from: o, reason: collision with root package name */
    public final ik3.e f262182o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f262183p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f262184q;

    /* renamed from: r, reason: collision with root package name */
    public kj3.f f262185r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f262186s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f262187t;

    /* renamed from: u, reason: collision with root package name */
    public final Matrix f262188u;

    /* renamed from: v, reason: collision with root package name */
    public float f262189v;

    /* renamed from: w, reason: collision with root package name */
    public float f262190w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f262191x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f262192y;

    /* renamed from: z, reason: collision with root package name */
    public final int f262193z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f262182o = new ik3.e();
        this.f262183p = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f262184q = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f262186s = new RectF();
        this.f262187t = new RectF();
        this.f262188u = new Matrix();
        is4.a.b(context, 4);
        this.f262193z = ViewConfiguration.get(context).getScaledTouchSlop();
        this.A = oh5.h.a(new e(this));
        this.B = oh5.h.a(new b(this));
        this.C = oh5.h.a(new a(this));
        this.D = oh5.h.a(new d(this, context));
        this.F = is4.a.b(getContext(), 32);
        is4.a.B(context);
        is4.a.h(context, R.dimen.f36482c2);
        this.f262180J = new float[2];
        this.K = new g(this);
        setEnableFling(false);
        if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            getTouchDetector().setIsLongpressEnabled(false);
        }
        LayoutInflater.from(context).inflate(R.layout.d3i, (ViewGroup) this, true);
        LayoutInflater.from(context).inflate(R.layout.d3h, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f40237b65);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.E = viewFindViewById;
        getCaptionView().setText(is4.a.r(context, R.string.k6l));
        setOnTouchListener(this);
    }

    private final LinearLayout getCaptionContentLayout() {
        return (LinearLayout) ((oh5.n) this.C).getValue();
    }

    private final RelativeLayout getCaptionLayout() {
        return (RelativeLayout) ((oh5.n) this.B).getValue();
    }

    private final LinearLayout getCaptionLoadingLayout() {
        return (LinearLayout) ((oh5.n) this.D).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhotoTextView getCaptionView() {
        return (PhotoTextView) ((oh5.n) this.A).getValue();
    }

    @Override // jk3.s
    public boolean a(long j16) {
        com.tencent.mm.protobuf.g gVar;
        this.G = j16;
        kj3.d dVar = this.f262181n;
        vp vpVarI = dVar != null ? dVar.i(j16) : null;
        String strH = (vpVarI == null || (gVar = vpVarI.f412712d) == null) ? null : gVar.h(rv.f32703b);
        if (TextUtils.isEmpty(strH)) {
            int i16 = uk.b.f373543a;
            setVisibility(4);
            return false;
        }
        setVisibility(0);
        getCaptionView().setAutoSizeTextTypeWithDefaults(0);
        getCaptionView().setText("");
        getCaptionView().setTextSize(0, is4.a.h(getContext(), R.dimen.f36666h3));
        getCaptionView().setAutoSizeTextTypeWithDefaults(1);
        getCaptionView().setVisibility(0);
        getCaptionView().setText(strH);
        kotlin.jvm.internal.o.d(vpVarI);
        boolean z16 = !vpVarI.f412715g;
        this.I = z16;
        if (z16) {
            int i17 = uk.b.f373543a;
            getCaptionContentLayout().setVisibility(0);
            getCaptionLoadingLayout().setVisibility(4);
        } else {
            getCaptionView().setBackgroundDrawable(null);
            int i18 = uk.b.f373543a;
            getCaptionContentLayout().setVisibility(4);
            getCaptionLoadingLayout().setVisibility(0);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.save();
        canvas.clipRect(this.f262183p);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e() {
        Matrix matrix = this.f262188u;
        matrix.mapRect(this.f262187t, this.f262186s);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        kotlin.jvm.internal.o.g(matrix, "matrix");
        float[] fArr2 = new float[9];
        matrix.getValues(fArr2);
        double d16 = fArr2[0];
        double d17 = fArr2[3];
        float fSqrt = (float) Math.sqrt((d16 * d16) + (d17 * d17));
        getCaptionLayout().setPivotX(0.0f);
        getCaptionLayout().setPivotY(0.0f);
        getCaptionLayout().setScaleX(fSqrt);
        getCaptionLayout().setScaleY(fSqrt);
        getCaptionLayout().setTranslationX(fArr[2]);
        getCaptionLayout().setTranslationY(fArr[5]);
    }

    @Override // kj3.n
    public kj3.a f() {
        kj3.d dVar = this.f262181n;
        if (dVar == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(getCaptionLayout().getScaleX(), getCaptionLayout().getScaleY());
        getCaptionLayout().getLocationOnScreen(new int[2]);
        matrix.postTranslate(0.0f, r2[1]);
        kj3.d dVar2 = new kj3.d(dVar.f290585a, dVar.f290619g, matrix);
        dVar2.f290622j = dVar.f290622j;
        dVar2.f290620h = dVar.f290620h;
        dVar2.f290621i = dVar.f290621i;
        return dVar2;
    }

    public final di5.l getClearCaptionListener() {
        return this.H;
    }

    @Override // jk3.s
    public float[] getContentBoundary() {
        return (float[]) this.f262182o.f270602n.clone();
    }

    public final vp getCurrentCaption() {
        kj3.d dVar = this.f262181n;
        if (dVar == null) {
            return null;
        }
        long j16 = this.G;
        Iterator it = dVar.f290619g.iterator();
        while (it.hasNext()) {
            vp vpVar = (vp) it.next();
            if (vpVar.f412713e <= j16 && vpVar.f412714f >= j16) {
                return vpVar;
            }
        }
        return null;
    }

    @Override // jk3.s
    public RectF getDrawRect() {
        return this.f262187t;
    }

    @Override // jk3.s
    public kj3.a getEditorData() {
        return this.f262181n;
    }

    public final boolean getEnableEdit() {
        return this.I;
    }

    public Rect getSafeArea() {
        Rect rect = this.f262182o.f270596h;
        return rect == null ? new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) : rect;
    }

    public final int getTouchSlop() {
        return this.f262193z;
    }

    public final ik3.e getTouchTracker() {
        return this.f262182o;
    }

    @Override // jk3.s
    public jk3.j getType() {
        kj3.e eVar = kj3.e.f290629n;
        kj3.d dVar = this.f262181n;
        return (dVar != null ? dVar.f290585a : null) == eVar ? jk3.j.f280653m : jk3.j.f280652i;
    }

    @Override // jk3.s
    public void h(Rect displayRect, float f16) {
        kotlin.jvm.internal.o.g(displayRect, "displayRect");
        this.f262184q.set(displayRect);
        int iWidth = displayRect.width();
        ik3.e eVar = this.f262182o;
        eVar.f270604p = iWidth;
        this.f262186s.right = displayRect.width();
        measure(0, 0);
        xh3.n nVar = xh3.n.f423880a;
        float measuredHeight = (xh3.n.f423884e.bottom - ((getCaptionLayout().getMeasuredHeight() + getCaptionContentLayout().getMeasuredHeight()) / 2.0f)) - this.F;
        int i16 = eVar.f270604p;
        int i17 = eVar.f270603o;
        eVar.getClass();
        eVar.f270600l = new float[]{0.0f, 0.0f, i16, 0.0f, 0.0f, i17, i16, i17};
        this.f262188u.postTranslate(0.0f, measuredHeight);
        e();
        String str = "topMargin:" + measuredHeight + " width:" + displayRect.width();
        int i18 = uk.b.f373543a;
        m2.j("MicroMsg.CaptionItemView", str, null);
    }

    @Override // jk3.s
    public void j(Rect safeRect, int i16) {
        kotlin.jvm.internal.o.g(safeRect, "safeRect");
        ik3.e eVar = this.f262182o;
        eVar.f270596h = safeRect;
        eVar.f270597i = is4.a.b(getContext(), i16);
    }

    public final void k() {
        float[] fArr = {this.f262186s.right, getCaptionContentLayout().getBottom()};
        Matrix matrix = this.f262188u;
        matrix.mapPoints(fArr);
        float f16 = (this.f262183p.bottom - this.F) - fArr[1];
        if (f16 < 0.0f) {
            matrix.postTranslate(0.0f, f16);
            View view = this.E;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/CaptionItemView", "checkMatrix", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/CaptionItemView", "checkMatrix", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void m(kj3.d captionItem) {
        kotlin.jvm.internal.o.g(captionItem, "captionItem");
        this.f262181n = captionItem;
        if (captionItem.f290620h != 0) {
            getCaptionView().setTextColor(captionItem.f290620h);
        }
        getCaptionView().setTextBackground(captionItem.f290621i);
        if (TextUtils.isEmpty(captionItem.f290622j)) {
            getCaptionView().setTypeface(getCaptionView().getTypeface(), 1);
        } else if (w6.k(captionItem.f290622j)) {
            getCaptionView().setTypeface(Typeface.createFromFile(captionItem.f290622j));
        } else {
            getCaptionView().setTypeface(Typeface.DEFAULT);
        }
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.CaptionItemView", "updateCaptionItem caption:" + captionItem, null);
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        return null;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        float focusY = detector.getFocusY();
        float scaleFactor = 1 - detector.getScaleFactor();
        Matrix matrix = this.f262188u;
        matrix.postScale(detector.getScaleFactor(), detector.getScaleFactor());
        matrix.postTranslate(this.f262186s.centerX() * scaleFactor, focusY * scaleFactor);
        k();
        e();
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        this.f262188u.postTranslate(0.0f, -f17);
        k();
        e();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hj3.h.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void setCaptionItem(kj3.d captionItem) {
        kotlin.jvm.internal.o.g(captionItem, "captionItem");
        this.f262181n = captionItem;
        getCaptionLayout().measure(0, 0);
        this.f262182o.f270603o = getCaptionLayout().getMeasuredHeight();
        this.f262186s.bottom = getCaptionLayout().getMeasuredHeight();
        e();
        if (captionItem.f290620h != 0) {
            getCaptionView().setTextColor(captionItem.f290620h);
        }
        getCaptionView().setTextBackground(captionItem.f290621i);
        if (TextUtils.isEmpty(captionItem.f290622j)) {
            getCaptionView().setTypeface(getCaptionView().getTypeface(), 1);
        } else if (w6.k(captionItem.f290622j)) {
            getCaptionView().setTypeface(Typeface.createFromFile(captionItem.f290622j));
        } else {
            getCaptionView().setTypeface(Typeface.DEFAULT);
        }
        String str = "height:" + getCaptionView().getMeasuredHeight() + " caption:" + captionItem;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.CaptionItemView", str, null);
    }

    public final void setClearCaptionListener(di5.l lVar) {
        this.H = lVar;
    }

    public final void setEnableEdit(boolean z16) {
        this.I = z16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public final void setStateResolve(kj3.f stateResolve) {
        kotlin.jvm.internal.o.g(stateResolve, "stateResolve");
        this.f262185r = stateResolve;
    }

    @Override // jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.f262183p.set(validRect);
        k();
        e();
        View view = this.E;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i16 = marginLayoutParams.topMargin;
        int i17 = validRect.bottom;
        int i18 = this.F;
        if (i16 != i17 - i18) {
            marginLayoutParams.topMargin = i17 - i18;
            view.setLayoutParams(marginLayoutParams);
        }
    }
}
