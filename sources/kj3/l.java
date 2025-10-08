package kj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.feature.emoji.api.u6;
import com.tencent.mm.feature.emoji.la;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes10.dex */
public final class l extends AbsEmojiView implements n, jk3.s {

    /* renamed from: r */
    public final String f290641r;

    /* renamed from: s */
    public final ik3.e f290642s;

    /* renamed from: t */
    public f f290643t;

    /* renamed from: u */
    public final Rect f290644u;

    /* renamed from: v */
    public final Rect f290645v;

    /* renamed from: w */
    public final jk3.a f290646w;

    /* renamed from: x */
    public j f290647x;

    /* renamed from: y */
    public boolean f290648y;

    /* renamed from: z */
    public final float[] f290649z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        super(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f290641r = "MicroMsg.EmojiItemView";
        ik3.e eVar = new ik3.e();
        this.f290642s = eVar;
        this.f290644u = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f290645v = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.f290649z = new float[2];
        eVar.f270606r = 0.5f;
        eVar.f270605q = 3.0f;
        Resources resources = getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.f290646w = new jk3.a(resources);
    }

    @Override // kj3.n
    public a f() {
        float fE;
        j jVar;
        mj3.d dVar;
        mj3.d dVar2;
        if (getEmojiInfo() == null) {
            return null;
        }
        boolean z16 = getDrawable() instanceof BitmapDrawable;
        ik3.e eVar = this.f290642s;
        if (z16) {
            Matrix matrix = new Matrix();
            matrix.postConcat(eVar.f270595g);
            jVar = new j(getEmojiInfo(), matrix, matrix);
            j jVar2 = this.f290647x;
            if (jVar2 != null && (dVar2 = jVar2.f290587c) != null) {
                jVar.f290587c.d(dVar2.c(), dVar2.b());
            }
            j jVar3 = this.f290647x;
            jVar.f290588d = jVar3 != null ? jVar3.f290588d : null;
        } else {
            if (getDrawable() instanceof com.tencent.mm.plugin.gif.k) {
                Drawable drawable = getDrawable();
                kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMGIFDrawable");
                fE = ((com.tencent.mm.plugin.gif.k) drawable).e();
            } else if (getDrawable() instanceof com.tencent.mm.plugin.gif.u) {
                Drawable drawable2 = getDrawable();
                kotlin.jvm.internal.o.e(drawable2, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMWXGFDrawable");
                fE = ((com.tencent.mm.plugin.gif.u) drawable2).e();
            } else {
                fE = 1.0f;
            }
            Matrix matrix2 = new Matrix();
            Matrix matrix3 = new Matrix();
            StringBuilder sb6 = new StringBuilder("createEditorData displayRect:");
            sb6.append(this.f290645v);
            sb6.append(" validRect:");
            sb6.append(this.f290644u);
            m2.j(this.f290641r, sb6.toString(), null);
            matrix3.set(eVar.f270595g);
            matrix3.postTranslate((-(r6.width() - r7.width())) / 2.0f, -r7.top);
            matrix2.setScale(fE, fE);
            matrix2.postConcat(eVar.f270595g);
            jVar = new j(getEmojiInfo(), matrix3, matrix2);
            j jVar4 = this.f290647x;
            if (jVar4 != null && (dVar = jVar4.f290587c) != null) {
                jVar.f290587c.d(dVar.c(), dVar.b());
            }
            j jVar5 = this.f290647x;
            jVar.f290588d = jVar5 != null ? jVar5.f290588d : null;
        }
        return jVar;
    }

    @Override // jk3.s
    public float[] getContentBoundary() {
        return (float[]) this.f290642s.f270602n.clone();
    }

    @Override // jk3.s
    public RectF getDrawRect() {
        float[] fArr = this.f290642s.f270602n;
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    @Override // jk3.s
    public a getEditorData() {
        return this.f290647x;
    }

    public Rect getSafeArea() {
        Rect rect = this.f290642s.f270596h;
        return rect == null ? new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) : rect;
    }

    public final ik3.e getTouchTracker() {
        return this.f290642s;
    }

    @Override // jk3.s
    public jk3.j getType() {
        return jk3.j.f280651h;
    }

    public final Matrix getViewMatrix() {
        return null;
    }

    @Override // jk3.s
    public void h(Rect displayRect, float f16) {
        kotlin.jvm.internal.o.g(displayRect, "displayRect");
        this.f290645v.set(displayRect);
        this.f290642s.f270595g.postTranslate(displayRect.width() / 2.0f, displayRect.height() * f16);
    }

    @Override // jk3.s
    public void j(Rect safeRect, int i16) {
        kotlin.jvm.internal.o.g(safeRect, "safeRect");
        ik3.e eVar = this.f290642s;
        eVar.f270596h = safeRect;
        eVar.f270597i = is4.a.b(getContext(), i16);
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        float fE;
        if (getEmojiInfo() == null) {
            return null;
        }
        boolean z16 = getDrawable() instanceof BitmapDrawable;
        ik3.e eVar = this.f290642s;
        if (z16) {
            Drawable drawable = getDrawable();
            kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Matrix matrix2 = new Matrix();
            matrix2.postConcat(eVar.f270595g);
            if (matrix != null) {
                matrix2.postConcat(matrix);
            }
            return new lj3.c(bitmap, matrix2);
        }
        if (getDrawable() instanceof com.tencent.mm.plugin.gif.k) {
            Drawable drawable2 = getDrawable();
            kotlin.jvm.internal.o.e(drawable2, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMGIFDrawable");
            fE = ((com.tencent.mm.plugin.gif.k) drawable2).e();
        } else if (getDrawable() instanceof com.tencent.mm.plugin.gif.u) {
            Drawable drawable3 = getDrawable();
            kotlin.jvm.internal.o.e(drawable3, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMWXGFDrawable");
            fE = ((com.tencent.mm.plugin.gif.u) drawable3).e();
        } else {
            fE = 1.0f;
        }
        Matrix matrix3 = new Matrix();
        m2.j(this.f290641r, "createEditorItem displayRect:" + this.f290645v + " validRect:" + this.f290644u, null);
        matrix3.setScale(fE, fE);
        matrix3.postConcat(eVar.f270595g);
        if (matrix != null) {
            matrix3.postConcat(matrix);
        }
        IEmojiInfo emojiInfo = getEmojiInfo();
        kotlin.jvm.internal.o.d(emojiInfo);
        return new lj3.e(emojiInfo, matrix3);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.save();
        ik3.e eVar = this.f290642s;
        canvas.setMatrix(eVar.f270595g);
        if (isActivated()) {
            this.f290646w.draw(canvas);
        }
        canvas.restore();
        canvas.clipRect(this.f290644u);
        canvas.save();
        canvas.setMatrix(eVar.f270595g);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zA;
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        ik3.e eVar = this.f290642s;
        if (actionMasked == 3 || event.getActionMasked() == 1) {
            zA = true;
        } else {
            zA = eVar.a(event);
            if (zA) {
                bringToFront();
                f fVar = this.f290643t;
                if (fVar != null) {
                    fVar.a(this, event);
                }
                postInvalidate();
            }
        }
        int actionMasked2 = event.getActionMasked();
        float[] fArr = this.f290649z;
        if (actionMasked2 == 0) {
            fArr[0] = eVar.f270604p / 2.0f;
            fArr[1] = eVar.f270603o / 2.0f;
            eVar.f270595g.mapPoints(fArr);
        } else if (event.getActionMasked() == 1) {
            ik3.b bVar = new ik3.b();
            bVar.f270580c = eVar.f270606r;
            bVar.f270581d = eVar.f270605q;
            bVar.f270579b = new float[]{eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
            Rect rect = this.f290644u;
            bVar.f270578a = new RectF(rect.left, rect.top, rect.right, rect.bottom);
            float[] fArr2 = {eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
            eVar.f270595g.mapPoints(fArr2);
            if (!bVar.f270578a.contains(fArr2[0], fArr2[1])) {
                float f16 = fArr[0];
                float f17 = fArr[1];
                bVar.f270578a = new RectF(f16, f17, f16, f17);
            }
            bVar.a(eVar.f270595g, new k(this, event));
        }
        return zA;
    }

    public final void setEmojiItem(j item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f290647x = item;
        setEmojiInfo(item.f290637g);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof com.tencent.mm.plugin.gif.u) {
                ((la) ((u6) n0.c(u6.class))).aa(((com.tencent.mm.plugin.gif.u) drawable).S, 0L);
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            boolean z16 = this.f290648y;
            ik3.e eVar = this.f290642s;
            if (!z16) {
                eVar.f270595g.postTranslate(eVar.f270604p / 2.0f, eVar.f270603o / 2.0f);
                eVar.f270604p = intrinsicWidth;
                eVar.f270603o = intrinsicHeight;
                Rect rect = this.f290645v;
                float f16 = (rect.top + rect.bottom) / 2;
                Rect rect2 = this.f290644u;
                eVar.f270595g.postTranslate((-intrinsicWidth) / 2.0f, -((f16 - ((rect2.top + rect2.bottom) / 2.0f)) + (intrinsicHeight / 2.0f)));
            }
            this.f290646w.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            float f17 = intrinsicWidth;
            float f18 = intrinsicHeight;
            eVar.getClass();
            eVar.f270600l = new float[]{0.0f, 0.0f, f17, 0.0f, 0.0f, f18, f17, f18};
        }
        super.setImageDrawable(drawable);
    }

    public final void setStateResolve(f stateResolve) {
        kotlin.jvm.internal.o.g(stateResolve, "stateResolve");
        this.f290643t = stateResolve;
    }

    @Override // jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.f290644u.set(validRect);
    }

    public final void setViewMatrix(Matrix matrix) {
        if (kotlin.jvm.internal.o.b(null, matrix) || matrix == null) {
            return;
        }
        ik3.e eVar = this.f290642s;
        eVar.getClass();
        eVar.f270595g = matrix;
    }
}
