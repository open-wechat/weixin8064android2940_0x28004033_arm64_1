package ie1;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes11.dex */
public class f extends FrameLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final int f269480p = Color.parseColor("#000000");

    /* renamed from: q, reason: collision with root package name */
    public static final int f269481q;

    /* renamed from: d, reason: collision with root package name */
    public TextView f269482d;

    /* renamed from: e, reason: collision with root package name */
    public int f269483e;

    /* renamed from: f, reason: collision with root package name */
    public int f269484f;

    /* renamed from: g, reason: collision with root package name */
    public int f269485g;

    /* renamed from: h, reason: collision with root package name */
    public int f269486h;

    /* renamed from: i, reason: collision with root package name */
    public int f269487i;

    /* renamed from: m, reason: collision with root package name */
    public int f269488m;

    /* renamed from: n, reason: collision with root package name */
    public float f269489n;

    /* renamed from: o, reason: collision with root package name */
    public float f269490o;

    static {
        Color.parseColor("#000000");
        f269481q = Color.parseColor("#000000");
    }

    public f(Context context) {
        super(context);
        this.f269483e = 0;
        this.f269484f = 0;
        this.f269489n = 0.0f;
        this.f269490o = 0.0f;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f269482d = new TextView(context);
        this.f269482d.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(this.f269482d);
    }

    public void a() {
        setText("");
        setTextSize(12);
        setTextColor(f269480p);
        setTextPadding(0);
        setGravity("center");
        int i16 = f269481q;
        b(0, 0, i16, i16);
    }

    public void b(int i16, int i17, int i18, int i19) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(i16);
        gradientDrawable.setStroke(i17, i18);
        gradientDrawable.setColor(i19);
        this.f269482d.setBackgroundDrawable(gradientDrawable);
    }

    public float getAnchorX() {
        return this.f269489n;
    }

    public float getAnchorY() {
        return this.f269490o;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getChildAt(0).getLayoutParams();
        int i26 = this.f269483e;
        if (i26 >= 0 && this.f269484f >= 0) {
            layoutParams.gravity = 85;
        } else if (i26 >= 0 && this.f269484f <= 0) {
            layoutParams.gravity = 53;
        } else if (i26 <= 0 && this.f269484f >= 0) {
            layoutParams.gravity = 83;
        } else if (i26 <= 0 && this.f269484f <= 0) {
            layoutParams.gravity = 51;
        }
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f269485g = getMeasuredWidth();
        this.f269486h = getMeasuredHeight();
        int i18 = this.f269485g;
        int i19 = -i18;
        int i26 = this.f269483e;
        if (i19 < i26 && i26 < 0) {
            this.f269487i = i18;
            this.f269489n = Math.abs(i26) / (this.f269485g * 1.0f);
        } else if (i26 >= 0) {
            this.f269487i = i18 + Math.abs(i26);
            this.f269489n = 0.0f;
        } else {
            this.f269487i = Math.abs(i26);
            this.f269489n = 1.0f;
        }
        int i27 = this.f269486h;
        int i28 = -i27;
        int i29 = this.f269484f;
        if (i28 < i29 && i29 < 0) {
            this.f269488m = i27;
            this.f269490o = Math.abs(i29) / (this.f269486h * 1.0f);
        } else if (i29 >= 0) {
            this.f269488m = i27 + Math.abs(i29);
            this.f269490o = 0.0f;
        } else {
            this.f269488m = Math.abs(i29);
            this.f269490o = 1.0f;
        }
        setMeasuredDimension(this.f269487i, this.f269488m);
    }

    public void setGravity(String str) {
        this.f269482d.setGravity(17);
    }

    public void setText(String str) {
        this.f269482d.setText(str);
    }

    public void setTextColor(int i16) {
        this.f269482d.setTextColor(i16);
    }

    public void setTextPadding(int i16) {
        this.f269482d.setPadding(i16, i16, i16, i16);
    }

    public void setTextSize(int i16) {
        this.f269482d.setTextSize(i16);
    }

    public void setX(int i16) {
        this.f269483e = i16;
    }

    public void setY(int i16) {
        this.f269484f = i16;
    }
}
