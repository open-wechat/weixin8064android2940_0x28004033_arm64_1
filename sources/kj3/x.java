package kj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;

/* loaded from: classes10.dex */
public final class x extends View implements n, jk3.s {

    /* renamed from: d, reason: collision with root package name */
    public final jk3.a f290683d;

    /* renamed from: e, reason: collision with root package name */
    public f f290684e;

    /* renamed from: f, reason: collision with root package name */
    public final ik3.e f290685f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f290686g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f290687h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f290688i;

    /* renamed from: m, reason: collision with root package name */
    public y f290689m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f290690n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f290691o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        ik3.e eVar = new ik3.e();
        this.f290685f = eVar;
        this.f290686g = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f290687h = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f290688i = new Rect();
        Paint paint = new Paint();
        this.f290690n = true;
        this.f290691o = new float[2];
        eVar.f270606r = 0.5f;
        eVar.f270605q = 3.0f;
        Resources resources = getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.f290683d = new jk3.a(resources);
        paint.setColor(822083583);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // kj3.n
    public a f() {
        y yVar = this.f290689m;
        if (yVar != null) {
            yVar.f290590f.set(this.f290685f.f270595g);
        }
        return this.f290689m;
    }

    @Override // jk3.s
    public float[] getContentBoundary() {
        return (float[]) this.f290685f.f270602n.clone();
    }

    @Override // jk3.s
    public RectF getDrawRect() {
        float[] fArr = this.f290685f.f270602n;
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    @Override // jk3.s
    public a getEditorData() {
        return this.f290689m;
    }

    public Rect getSafeArea() {
        Rect rect = this.f290685f.f270596h;
        return rect == null ? new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) : rect;
    }

    public final ik3.e getTouchTracker() {
        return this.f290685f;
    }

    @Override // jk3.s
    public jk3.j getType() {
        return jk3.j.f280654n;
    }

    @Override // jk3.s
    public void h(Rect displayRect, float f16) {
        kotlin.jvm.internal.o.g(displayRect, "displayRect");
        this.f290687h.set(displayRect);
        ik3.e eVar = this.f290685f;
        eVar.f270595g.postTranslate(displayRect.width() / 2.0f, displayRect.height() * f16);
        y yVar = this.f290689m;
        if (yVar != null) {
            yVar.q(eVar.f270595g);
        }
    }

    @Override // jk3.s
    public void j(Rect safeRect, int i16) {
        kotlin.jvm.internal.o.g(safeRect, "safeRect");
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        Matrix matrix2 = new Matrix();
        matrix2.postConcat(this.f290685f.f270595g);
        int iWidth = this.f290687h.width();
        Rect rect = this.f290686g;
        matrix2.postTranslate((-(iWidth - rect.width())) / 2.0f, (-(r1.height() - rect.height())) / 2.0f);
        if (matrix != null) {
            matrix2.postConcat(matrix);
        }
        return new lj3.i(matrix2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.setMatrix(this.f290685f.f270595g);
        if (isActivated()) {
            this.f290683d.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zA;
        r rVar;
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        ik3.e eVar = this.f290685f;
        if (actionMasked == 3 || event.getActionMasked() == 1) {
            zA = true;
        } else {
            zA = eVar.a(event);
            if (zA) {
                y yVar = this.f290689m;
                if (yVar != null) {
                    yVar.q(eVar.f270595g);
                }
                bringToFront();
                y yVar2 = this.f290689m;
                if (yVar2 != null && (rVar = yVar2.f290702q) != null) {
                    rVar.a();
                }
                f fVar = this.f290684e;
                if (fVar != null) {
                    fVar.a(this, event);
                }
                postInvalidate();
            }
        }
        int actionMasked2 = event.getActionMasked();
        float[] fArr = this.f290691o;
        if (actionMasked2 == 0) {
            fArr[0] = eVar.f270604p / 2.0f;
            fArr[1] = eVar.f270603o / 2.0f;
            eVar.f270595g.mapPoints(fArr);
        } else if (event.getActionMasked() == 1) {
            ik3.b bVar = new ik3.b();
            bVar.f270580c = eVar.f270606r;
            bVar.f270581d = eVar.f270605q;
            bVar.f270579b = new float[]{eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
            Rect rect = this.f290686g;
            bVar.f270578a = new RectF(rect.left, rect.top, rect.right, rect.bottom);
            float[] fArr2 = {eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
            eVar.f270595g.mapPoints(fArr2);
            if (!bVar.f270578a.contains(fArr2[0], fArr2[1])) {
                float f16 = fArr[0];
                float f17 = fArr[1];
                bVar.f270578a = new RectF(f16, f17, f16, f17);
            }
            bVar.a(eVar.f270595g, new w(this, event));
        }
        return zA;
    }

    public final void setEditItem(y pagItem) {
        kotlin.jvm.internal.o.g(pagItem, "pagItem");
        this.f290689m = pagItem;
        ik3.e eVar = this.f290685f;
        Matrix matrix = eVar.f270595g;
        float f16 = pagItem.f290699n;
        matrix.postScale(f16, f16);
        int i16 = pagItem.f290695j;
        int i17 = pagItem.f290696k;
        this.f290683d.setBounds(0, 0, i16, i17);
        this.f290688i.set(0, 0, i16, i17);
        eVar.f270595g.postTranslate(eVar.f270604p / 2.0f, eVar.f270603o / 2.0f);
        eVar.f270604p = i16;
        eVar.f270603o = i17;
        y yVar = this.f290689m;
        float f17 = yVar != null ? yVar.f290699n : 1.0f;
        Rect rect = this.f290687h;
        float f18 = (rect.top + rect.bottom) / 2;
        Rect rect2 = this.f290686g;
        float f19 = i17;
        eVar.f270595g.postTranslate(((-i16) * f17) / 2.0f, -((f18 - ((rect2.top + rect2.bottom) / 2.0f)) + ((f17 * f19) / 2.0f)));
        float f26 = i16;
        eVar.f270600l = new float[]{0.0f, 0.0f, f26, 0.0f, 0.0f, f19, f26, f19};
        y yVar2 = this.f290689m;
        if (yVar2 != null) {
            yVar2.q(eVar.f270595g);
        }
    }

    public final void setStateResolve(f stateResolve) {
        kotlin.jvm.internal.o.g(stateResolve, "stateResolve");
        this.f290684e = stateResolve;
    }

    @Override // jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.f290686g.set(validRect);
    }
}
