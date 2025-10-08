package kj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;

/* loaded from: classes10.dex */
public abstract class c extends View implements n, jk3.s {
    public final float[] A;
    public boolean B;

    /* renamed from: d */
    public final jk3.a f290599d;

    /* renamed from: e */
    public f f290600e;

    /* renamed from: f */
    public final ik3.e f290601f;

    /* renamed from: g */
    public final int f290602g;

    /* renamed from: h */
    public final Rect f290603h;

    /* renamed from: i */
    public final Rect f290604i;

    /* renamed from: m */
    public final Paint f290605m;

    /* renamed from: n */
    public CharSequence f290606n;

    /* renamed from: o */
    public float f290607o;

    /* renamed from: p */
    public int f290608p;

    /* renamed from: q */
    public int f290609q;

    /* renamed from: r */
    public int f290610r;

    /* renamed from: s */
    public s f290611s;

    /* renamed from: t */
    public e f290612t;

    /* renamed from: u */
    public Bitmap f290613u;

    /* renamed from: v */
    public Matrix f290614v;

    /* renamed from: w */
    public float f290615w;

    /* renamed from: x */
    public float f290616x;

    /* renamed from: y */
    public boolean f290617y;

    /* renamed from: z */
    public final int f290618z;

    public c(Context context) {
        super(context);
        ik3.e eVar = new ik3.e();
        this.f290601f = eVar;
        this.f290602g = nk.c(a3.f181960a);
        this.f290603h = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f290604i = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        Paint paint = new Paint();
        this.f290605m = paint;
        this.f290607o = getResources().getDimension(R.dimen.v2);
        this.f290612t = e.f290623e;
        this.A = new float[2];
        eVar.f270606r = 0.5f;
        eVar.f270605q = 3.0f;
        Resources resources = getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.f290599d = new jk3.a(resources);
        kotlin.jvm.internal.o.d(context);
        this.f290618z = ViewConfiguration.get(context).getScaledTouchSlop();
        paint.setAntiAlias(true);
        this.B = true;
    }

    public a f() {
        if (this.f290613u == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postConcat(this.f290601f.f270595g);
        e eVar = this.f290612t;
        if (eVar == e.f290623e || eVar == e.f290626h) {
            return new a0(this.f290606n, this.f290608p, this.f290609q, this.f290610r, matrix);
        }
        s sVar = this.f290611s;
        kotlin.jvm.internal.o.d(sVar);
        String str = sVar.f290653g;
        s sVar2 = this.f290611s;
        kotlin.jvm.internal.o.d(sVar2);
        String str2 = sVar2.f290654h;
        s sVar3 = this.f290611s;
        kotlin.jvm.internal.o.d(sVar3);
        float f16 = sVar3.f290655i;
        s sVar4 = this.f290611s;
        kotlin.jvm.internal.o.d(sVar4);
        return new s(str, str2, f16, sVar4.f290656j, matrix);
    }

    public final Bitmap getBitmap() {
        return this.f290613u;
    }

    public final int getColor() {
        return this.f290608p;
    }

    @Override // jk3.s
    public float[] getContentBoundary() {
        return (float[]) this.f290601f.f270602n.clone();
    }

    public final Rect getDisplayRect() {
        return this.f290604i;
    }

    @Override // jk3.s
    public RectF getDrawRect() {
        float[] fArr = this.f290601f.f270602n;
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public abstract /* synthetic */ a getEditorData();

    public final boolean getEnableNotify() {
        return this.B;
    }

    public final s getLocation() {
        return this.f290611s;
    }

    public final int getMarginBottom() {
        return this.f290610r;
    }

    public final int getNavigateBarHeight() {
        return this.f290602g;
    }

    public Rect getSafeArea() {
        Rect rect = this.f290601f.f270596h;
        return rect == null ? new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) : rect;
    }

    public final e getSourceDataType() {
        return this.f290612t;
    }

    public final CharSequence getText() {
        return this.f290606n;
    }

    public final int getTextBg() {
        return this.f290609q;
    }

    public final float getTextSize() {
        return this.f290607o;
    }

    public final float getTouchDownX() {
        return this.f290615w;
    }

    public final float getTouchDownY() {
        return this.f290616x;
    }

    public final boolean getTouchMoved() {
        return this.f290617y;
    }

    public final int getTouchSlop() {
        return this.f290618z;
    }

    public final ik3.e getTouchTracker() {
        return this.f290601f;
    }

    public abstract /* synthetic */ jk3.j getType();

    public final Rect getValidRect() {
        return this.f290603h;
    }

    public final Matrix getViewMatrix() {
        return this.f290614v;
    }

    @Override // jk3.s
    public void h(Rect displayRect, float f16) {
        kotlin.jvm.internal.o.g(displayRect, "displayRect");
        this.f290604i.set(displayRect);
        this.f290601f.f270595g.postTranslate(displayRect.width() / 2.0f, displayRect.height() * f16);
    }

    @Override // jk3.s
    public void j(Rect safeRect, int i16) {
        kotlin.jvm.internal.o.g(safeRect, "safeRect");
        ik3.e eVar = this.f290601f;
        eVar.f270596h = safeRect;
        eVar.f270597i = is4.a.b(getContext(), i16);
    }

    @Override // jk3.s
    public boolean n() {
        return this.B;
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        if (this.f290613u == null) {
            return null;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postConcat(this.f290601f.f270595g);
        if (matrix != null) {
            matrix2.postConcat(matrix);
        }
        return new lj3.c(this.f290613u, matrix2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.save();
        Matrix matrix = this.f290614v;
        ik3.e eVar = this.f290601f;
        if (matrix != null) {
            canvas.setMatrix(matrix);
        } else {
            canvas.setMatrix(eVar.f270595g);
        }
        if (isActivated()) {
            this.f290599d.draw(canvas);
        }
        canvas.restore();
        canvas.clipRect(this.f290603h);
        canvas.save();
        Matrix matrix2 = this.f290614v;
        if (matrix2 != null) {
            canvas.setMatrix(matrix2);
        } else {
            canvas.setMatrix(eVar.f270595g);
        }
        Bitmap bitmap = this.f290613u;
        if (bitmap != null) {
            kotlin.jvm.internal.o.d(bitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f290605m);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zA;
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        ik3.e eVar = this.f290601f;
        if (actionMasked == 3 || event.getActionMasked() == 1) {
            zA = true;
        } else {
            zA = eVar.a(event);
            if (zA) {
                bringToFront();
                f fVar = this.f290600e;
                if (fVar != null) {
                    fVar.a(this, event);
                }
                postInvalidate();
            }
        }
        if (zA) {
            int actionMasked2 = event.getActionMasked();
            float[] fArr = this.A;
            if (actionMasked2 == 0) {
                this.f290615w = event.getX();
                this.f290616x = event.getY();
                this.f290617y = false;
                fArr[0] = eVar.f270604p / 2.0f;
                fArr[1] = eVar.f270603o / 2.0f;
                eVar.f270595g.mapPoints(fArr);
            } else if (actionMasked2 == 1) {
                ik3.b bVar = new ik3.b();
                bVar.f270580c = eVar.f270606r;
                bVar.f270581d = eVar.f270605q;
                bVar.f270579b = new float[]{eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
                Rect rect = this.f290603h;
                bVar.f270578a = new RectF(rect.left, rect.top, rect.right, rect.bottom);
                float[] fArr2 = {eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
                eVar.f270595g.mapPoints(fArr2);
                if (!bVar.f270578a.contains(fArr2[0], fArr2[1])) {
                    float f16 = fArr[0];
                    float f17 = fArr[1];
                    bVar.f270578a = new RectF(f16, f17, f16, f17);
                }
                bVar.a(eVar.f270595g, new b(this, event));
            } else if (actionMasked2 == 2) {
                float fMax = Math.max(Math.abs(event.getX() - this.f290615w), Math.abs(event.getY() - this.f290616x));
                if (!this.f290617y) {
                    this.f290617y = fMax > ((float) this.f290618z);
                }
            }
        }
        return zA;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f290613u = bitmap;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            ik3.e eVar = this.f290601f;
            eVar.f270604p = width;
            eVar.f270603o = bitmap.getHeight();
            eVar.f270595g.preTranslate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
            this.f290599d.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            eVar.getClass();
            eVar.f270600l = new float[]{0.0f, 0.0f, bitmap.getWidth(), 0.0f, 0.0f, bitmap.getHeight(), bitmap.getWidth(), bitmap.getHeight()};
        }
    }

    public final void setColor(int i16) {
        this.f290608p = i16;
    }

    public final void setEnableNotify(boolean z16) {
        this.B = z16;
    }

    public final void setLocation(s sVar) {
        this.f290611s = sVar;
    }

    public final void setMarginBottom(int i16) {
        this.f290610r = i16;
    }

    public final void setSourceDataType(e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.f290612t = eVar;
    }

    public final void setStateResolve(f stateResolve) {
        kotlin.jvm.internal.o.g(stateResolve, "stateResolve");
        this.f290600e = stateResolve;
    }

    public final void setText(CharSequence charSequence) {
        this.f290606n = charSequence;
    }

    public final void setTextBg(int i16) {
        this.f290609q = i16;
    }

    public final void setTextSize(float f16) {
        this.f290607o = f16;
    }

    public final void setTouchDownX(float f16) {
        this.f290615w = f16;
    }

    public final void setTouchDownY(float f16) {
        this.f290616x = f16;
    }

    public final void setTouchMoved(boolean z16) {
        this.f290617y = z16;
    }

    @Override // jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.f290603h.set(validRect);
    }

    public final void setViewMatrix(Matrix matrix) {
        this.f290614v = matrix;
        if (matrix != null) {
            ik3.e eVar = this.f290601f;
            eVar.getClass();
            eVar.f270595g = matrix;
            Canvas canvas = new Canvas();
            canvas.save();
            if (this.f290614v != null) {
                canvas.setMatrix(matrix);
            }
            if (isActivated()) {
                this.f290599d.draw(canvas);
            }
            Bitmap bitmap = this.f290613u;
            if (bitmap != null) {
                kotlin.jvm.internal.o.d(bitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            }
        }
    }
}
