package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class d0 {

    /* renamed from: a */
    public final View f5401a;

    /* renamed from: d */
    public o2 f5404d;

    /* renamed from: e */
    public o2 f5405e;

    /* renamed from: f */
    public o2 f5406f;

    /* renamed from: c */
    public int f5403c = -1;

    /* renamed from: b */
    public final h0 f5402b = h0.f();

    public d0(View view) {
        this.f5401a = view;
    }

    public void a() {
        View view = this.f5401a;
        Drawable background = view.getBackground();
        if (background != null) {
            boolean z16 = false;
            if (this.f5404d != null) {
                if (this.f5406f == null) {
                    this.f5406f = new o2();
                }
                o2 o2Var = this.f5406f;
                o2Var.f5525a = null;
                o2Var.f5528d = false;
                o2Var.f5526b = null;
                o2Var.f5527c = false;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                ColorStateList colorStateListG = g4.d1.g(view);
                if (colorStateListG != null) {
                    o2Var.f5528d = true;
                    o2Var.f5525a = colorStateListG;
                }
                PorterDuff.Mode modeH = g4.d1.h(view);
                if (modeH != null) {
                    o2Var.f5527c = true;
                    o2Var.f5526b = modeH;
                }
                if (o2Var.f5528d || o2Var.f5527c) {
                    h0.m(background, o2Var, view.getDrawableState());
                    z16 = true;
                }
                if (z16) {
                    return;
                }
            }
            o2 o2Var2 = this.f5405e;
            if (o2Var2 != null) {
                h0.m(background, o2Var2, view.getDrawableState());
                return;
            }
            o2 o2Var3 = this.f5404d;
            if (o2Var3 != null) {
                h0.m(background, o2Var3, view.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        o2 o2Var = this.f5405e;
        if (o2Var != null) {
            return o2Var.f5525a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        o2 o2Var = this.f5405e;
        if (o2Var != null) {
            return o2Var.f5526b;
        }
        return null;
    }

    public void d(AttributeSet attributeSet, int i16) {
        View view = this.f5401a;
        q2 q2VarL = q2.l(view.getContext(), attributeSet, g0.a.B, i16, 0);
        try {
            if (q2VarL.k(0)) {
                this.f5403c = q2VarL.i(0, -1);
                ColorStateList colorStateListK = this.f5402b.k(view.getContext(), this.f5403c);
                if (colorStateListK != null) {
                    g(colorStateListK);
                }
            }
            if (q2VarL.k(1)) {
                ColorStateList colorStateListB = q2VarL.b(1);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.d1.q(view, colorStateListB);
            }
            if (q2VarL.k(2)) {
                PorterDuff.Mode modeC = y0.c(q2VarL.h(2, -1), null);
                WeakHashMap weakHashMap2 = g4.o1.f235921a;
                g4.d1.r(view, modeC);
            }
        } finally {
            q2VarL.m();
        }
    }

    public void e(Drawable drawable) {
        this.f5403c = -1;
        g(null);
        a();
    }

    public void f(int i16) {
        this.f5403c = i16;
        h0 h0Var = this.f5402b;
        g(h0Var != null ? h0Var.k(this.f5401a.getContext(), i16) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f5404d == null) {
                this.f5404d = new o2();
            }
            o2 o2Var = this.f5404d;
            o2Var.f5525a = colorStateList;
            o2Var.f5528d = true;
        } else {
            this.f5404d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.f5405e == null) {
            this.f5405e = new o2();
        }
        o2 o2Var = this.f5405e;
        o2Var.f5525a = colorStateList;
        o2Var.f5528d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.f5405e == null) {
            this.f5405e = new o2();
        }
        o2 o2Var = this.f5405e;
        o2Var.f5526b = mode;
        o2Var.f5527c = true;
        a();
    }
}
