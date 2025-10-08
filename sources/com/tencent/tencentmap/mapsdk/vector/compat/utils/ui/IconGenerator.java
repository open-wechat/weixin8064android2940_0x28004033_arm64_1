package com.tencent.tencentmap.mapsdk.vector.compat.utils.ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.k;
import com.tencent.wxmm.v2helper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class IconGenerator {
    public static final int SQUARE_TEXT_VIEW_ID = new AtomicInteger(1).get();
    public static final int STYLE_BLUE = 4;
    public static final int STYLE_DEFAULT = 1;
    public static final int STYLE_GREEN = 5;
    public static final int STYLE_ORANGE = 7;
    public static final int STYLE_PURPLE = 6;
    public static final int STYLE_RED = 3;
    public static final int STYLE_WHITE = 2;

    /* renamed from: a, reason: collision with root package name */
    public final Context f202144a;

    /* renamed from: b, reason: collision with root package name */
    public ViewGroup f202145b;

    /* renamed from: c, reason: collision with root package name */
    public k f202146c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f202147d;

    /* renamed from: e, reason: collision with root package name */
    public View f202148e;

    /* renamed from: f, reason: collision with root package name */
    public int f202149f;

    /* renamed from: g, reason: collision with root package name */
    public float f202150g = 0.5f;

    /* renamed from: h, reason: collision with root package name */
    public float f202151h = 1.0f;

    public IconGenerator(Context context) {
        this.f202144a = context;
        ViewGroup viewGroupA = a();
        this.f202145b = viewGroupA;
        this.f202146c = (k) viewGroupA.getChildAt(0);
        this.f202148e = this.f202147d;
        setStyle(1);
    }

    public static int a(int i16) {
        return (i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) ? 1 : 0;
    }

    public float getAnchorU() {
        return a(this.f202150g, this.f202151h);
    }

    public float getAnchorV() {
        return a(this.f202151h, this.f202150g);
    }

    public Bitmap makeIcon(CharSequence charSequence) {
        TextView textView = this.f202147d;
        if (textView != null) {
            textView.setText(charSequence);
        }
        return makeIcon();
    }

    public void setBackground(Drawable drawable) {
        this.f202145b.setBackgroundDrawable(drawable);
        if (drawable == null) {
            this.f202145b.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        this.f202145b.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setContentPadding(int i16, int i17, int i18, int i19) {
        this.f202148e.setPadding(i16, i17, i18, i19);
    }

    public void setContentRotation(int i16) {
        this.f202146c.setViewRotation(i16);
    }

    public void setContentView(View view) {
        this.f202146c.removeAllViews();
        this.f202146c.addView(view);
        this.f202148e = view;
        View viewFindViewById = this.f202146c.findViewById(SQUARE_TEXT_VIEW_ID);
        this.f202147d = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
    }

    public void setRotation(int i16) {
        this.f202149f = ((i16 + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1) / 90;
    }

    public void setStyle(int i16) {
        setTextAppearance(this.f202144a, a(i16));
        if (i16 == 0) {
            setTextAppearance(R.style.TextAppearance.Medium, -8421505, 14.0f, 0);
        } else if (i16 == 1) {
            setTextAppearance(R.style.TextAppearance.Medium, -1118482, 14.0f, 0);
        }
    }

    public void setTextAppearance(Context context, int i16) {
        TextView textView = this.f202147d;
        if (textView != null) {
            textView.setTextAppearance(context, i16);
        }
    }

    public final ViewGroup a() {
        LinearLayout linearLayout = new LinearLayout(this.f202144a);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        k kVar = new k(this.f202144a);
        this.f202146c = kVar;
        kVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f202147d = new TextView(this.f202144a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        this.f202147d.setLayoutParams(layoutParams);
        this.f202147d.setPadding(10, 5, 10, 5);
        this.f202147d.setId(SQUARE_TEXT_VIEW_ID);
        this.f202146c.addView(this.f202147d);
        linearLayout.addView(this.f202146c);
        return linearLayout;
    }

    public void setTextAppearance(int i16, int i17, float f16, int i18) {
        setTextAppearance(this.f202144a, i16);
        this.f202147d.setTextColor(i17);
        this.f202147d.setTextSize(f16);
        TextView textView = this.f202147d;
        textView.setTypeface(textView.getTypeface(), i18);
    }

    public Bitmap makeIcon() {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f202145b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = this.f202145b.getMeasuredWidth();
        int measuredHeight = this.f202145b.getMeasuredHeight();
        this.f202145b.layout(0, 0, measuredWidth, measuredHeight);
        int i16 = this.f202149f;
        if (i16 == 1 || i16 == 3) {
            measuredHeight = this.f202145b.getMeasuredWidth();
            measuredWidth = this.f202145b.getMeasuredHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i17 = this.f202149f;
        if (i17 != 0) {
            if (i17 == 1) {
                canvas.translate(measuredWidth, 0.0f);
                canvas.rotate(90.0f);
            } else if (i17 == 2) {
                canvas.rotate(180.0f, measuredWidth / 2, measuredHeight / 2);
            } else {
                canvas.translate(0.0f, measuredHeight);
                canvas.rotate(270.0f);
            }
        }
        this.f202145b.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final float a(float f16, float f17) {
        int i16 = this.f202149f;
        if (i16 == 0) {
            return f16;
        }
        if (i16 == 1) {
            return 1.0f - f17;
        }
        if (i16 == 2) {
            return 1.0f - f16;
        }
        if (i16 == 3) {
            return f17;
        }
        throw new IllegalStateException();
    }
}
