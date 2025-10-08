package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class l0 extends k0 {

    /* renamed from: d */
    public final SeekBar f5497d;

    /* renamed from: e */
    public Drawable f5498e;

    /* renamed from: f */
    public ColorStateList f5499f;

    /* renamed from: g */
    public PorterDuff.Mode f5500g;

    /* renamed from: h */
    public boolean f5501h;

    /* renamed from: i */
    public boolean f5502i;

    public l0(SeekBar seekBar) {
        super(seekBar);
        this.f5499f = null;
        this.f5500g = null;
        this.f5501h = false;
        this.f5502i = false;
        this.f5497d = seekBar;
    }

    @Override // androidx.appcompat.widget.k0
    public void a(AttributeSet attributeSet, int i16) {
        super.a(attributeSet, i16);
        SeekBar seekBar = this.f5497d;
        q2 q2VarL = q2.l(seekBar.getContext(), attributeSet, g0.a.f234462h, i16, 0);
        Drawable drawableF = q2VarL.f(0);
        if (drawableF != null) {
            seekBar.setThumb(drawableF);
        }
        Drawable drawableE = q2VarL.e(1);
        Drawable drawable = this.f5498e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f5498e = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(seekBar);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            y3.c.b(drawableE, g4.y0.d(seekBar));
            if (drawableE.isStateful()) {
                drawableE.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (q2VarL.k(3)) {
            this.f5500g = y0.c(q2VarL.h(3, -1), this.f5500g);
            this.f5502i = true;
        }
        if (q2VarL.k(2)) {
            this.f5499f = q2VarL.b(2);
            this.f5501h = true;
        }
        q2VarL.m();
        c();
    }

    public final void c() {
        Drawable drawable = this.f5498e;
        if (drawable != null) {
            if (this.f5501h || this.f5502i) {
                Drawable drawableMutate = drawable.mutate();
                this.f5498e = drawableMutate;
                if (this.f5501h) {
                    y3.b.h(drawableMutate, this.f5499f);
                }
                if (this.f5502i) {
                    y3.b.i(this.f5498e, this.f5500g);
                }
                if (this.f5498e.isStateful()) {
                    this.f5498e.setState(this.f5497d.getDrawableState());
                }
            }
        }
    }

    public void d(Canvas canvas) {
        if (this.f5498e != null) {
            int max = this.f5497d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f5498e.getIntrinsicWidth();
                int intrinsicHeight = this.f5498e.getIntrinsicHeight();
                int i16 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i17 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f5498e.setBounds(-i16, -i17, i16, i17);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i18 = 0; i18 <= max; i18++) {
                    this.f5498e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
