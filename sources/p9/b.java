package p9;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import com.google.android.material.button.MaterialButton;

/* loaded from: classes12.dex */
public class b {

    /* renamed from: a */
    public final MaterialButton f325799a;

    /* renamed from: b */
    public int f325800b;

    /* renamed from: c */
    public int f325801c;

    /* renamed from: d */
    public int f325802d;

    /* renamed from: e */
    public int f325803e;

    /* renamed from: f */
    public int f325804f;

    /* renamed from: g */
    public int f325805g;

    /* renamed from: h */
    public PorterDuff.Mode f325806h;

    /* renamed from: i */
    public ColorStateList f325807i;

    /* renamed from: j */
    public ColorStateList f325808j;

    /* renamed from: k */
    public ColorStateList f325809k;

    /* renamed from: l */
    public final Paint f325810l = new Paint(1);

    /* renamed from: m */
    public GradientDrawable f325811m;

    /* renamed from: n */
    public GradientDrawable f325812n;

    /* renamed from: o */
    public GradientDrawable f325813o;

    /* renamed from: p */
    public boolean f325814p;

    public b(MaterialButton materialButton) {
        new Rect();
        new RectF();
        this.f325814p = false;
        this.f325799a = materialButton;
    }

    public final Drawable a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f325811m = gradientDrawable;
        gradientDrawable.setCornerRadius(this.f325804f + 1.0E-5f);
        this.f325811m.setColor(-1);
        b();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f325812n = gradientDrawable2;
        gradientDrawable2.setCornerRadius(this.f325804f + 1.0E-5f);
        this.f325812n.setColor(0);
        this.f325812n.setStroke(this.f325805g, this.f325808j);
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{this.f325811m, this.f325812n}), this.f325800b, this.f325802d, this.f325801c, this.f325803e);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.f325813o = gradientDrawable3;
        gradientDrawable3.setCornerRadius(this.f325804f + 1.0E-5f);
        this.f325813o.setColor(-1);
        return new a(z9.a.a(this.f325809k), insetDrawable, this.f325813o);
    }

    public final void b() {
        GradientDrawable gradientDrawable = this.f325811m;
        if (gradientDrawable != null) {
            y3.b.h(gradientDrawable, this.f325807i);
            PorterDuff.Mode mode = this.f325806h;
            if (mode != null) {
                y3.b.i(this.f325811m, mode);
            }
        }
    }
}
