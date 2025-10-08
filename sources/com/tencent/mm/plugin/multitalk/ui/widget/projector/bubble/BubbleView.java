package com.tencent.mm.plugin.multitalk.ui.widget.projector.bubble;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import k83.i1;
import n83.a;
import n83.b;

/* loaded from: classes3.dex */
public class BubbleView extends RelativeLayout implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public TextView f141573d;

    /* renamed from: e, reason: collision with root package name */
    public Context f141574e;

    /* renamed from: f, reason: collision with root package name */
    public a f141575f;

    /* renamed from: g, reason: collision with root package name */
    public float f141576g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f141577h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f141578i;

    /* renamed from: m, reason: collision with root package name */
    public int f141579m;

    /* renamed from: n, reason: collision with root package name */
    public float f141580n;

    /* renamed from: o, reason: collision with root package name */
    public float f141581o;

    /* renamed from: p, reason: collision with root package name */
    public float f141582p;

    /* renamed from: q, reason: collision with root package name */
    public int f141583q;

    public BubbleView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f141580n = 0.0f;
        this.f141581o = 0.0f;
        this.f141582p = 0.0f;
        this.f141583q = -1;
        a(context, attributeSet, 0);
    }

    private void setCurDirection(int i16) {
        if (i16 == 1) {
            this.f141575f = a.LEFT;
            return;
        }
        if (i16 == 2) {
            this.f141575f = a.TOP;
        } else if (i16 == 3) {
            this.f141575f = a.RIGHT;
        } else {
            if (i16 != 4) {
                return;
            }
            this.f141575f = a.BOTTOM;
        }
    }

    private void setRelativePosition(float f16) {
        if (f16 < 0.2f) {
            this.f141576g = 0.2f;
        } else if (f16 > 0.8f) {
            this.f141576g = 0.8f;
        } else {
            this.f141576g = f16;
        }
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        int i17;
        this.f141574e = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p73.a.f325661a);
        float dimension = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f141579m = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.f141580n = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f141581o = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(7, 0);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        String string = typedArrayObtainStyledAttributes.getString(6);
        this.f141583q = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        setCurDirection(typedArrayObtainStyledAttributes.getInt(3, 3));
        setRelativePosition(typedArrayObtainStyledAttributes.getFraction(12, 1, 1, 0.3f));
        setCurThemeStyle(color);
        this.f141582p = typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        int i18 = this.f141579m;
        RelativeLayout relativeLayout = new RelativeLayout(this.f141574e);
        this.f141577h = relativeLayout;
        relativeLayout.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, (int) this.f141582p);
        this.f141577h.setBackground(new b(i18, dimension));
        TextView textView = new TextView(this.f141574e);
        this.f141573d = textView;
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(17);
        int i19 = i1.f287431c;
        layoutParams2.setMarginStart(i19);
        layoutParams2.setMarginEnd(i19);
        layoutParams2.topMargin = i19;
        layoutParams2.bottomMargin = i19;
        this.f141573d.setLayoutParams(layoutParams2);
        this.f141573d.setTextColor(color);
        this.f141573d.setTextSize(lk.b(this.f141574e, (int) dimension2));
        this.f141573d.setText(string);
        this.f141577h.addView(this.f141573d);
        ImageView imageView = new ImageView(this.f141574e);
        this.f141578i = imageView;
        imageView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) this.f141580n, (int) this.f141581o);
        int iOrdinal = this.f141575f.ordinal();
        if (iOrdinal == 0) {
            layoutParams.addRule(17, this.f141578i.getId());
            i17 = 90;
        } else if (iOrdinal == 1) {
            layoutParams.addRule(3, this.f141578i.getId());
            i17 = 180;
        } else if (iOrdinal != 3) {
            layoutParams3.addRule(17, this.f141577h.getId());
            i17 = 270;
        } else {
            layoutParams3.addRule(3, this.f141577h.getId());
            i17 = 0;
        }
        Context context2 = this.f141574e;
        Drawable drawableE = gk.e(context2, this.f141583q, context2.getResources().getColor(R.color.f35393an));
        int i26 = (int) this.f141580n;
        int i27 = (int) this.f141581o;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i27));
        arrayList.add(Integer.valueOf(i26));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/bubble/BubbleView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;FF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitalk/ui/widget/projector/bubble/BubbleView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;FF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableE.setBounds(0, 0, i26, i27);
        drawableE.draw(canvas);
        this.f141578i.setImageDrawable(new BitmapDrawable(x.s0(bitmapCreateBitmap, i17)));
        addView(this.f141578i, layoutParams3);
        addView(this.f141577h, layoutParams);
        this.f141577h.post(this);
        setClickable(true);
    }

    public float getRelative() {
        return this.f141576g;
    }

    @Override // java.lang.Runnable
    public void run() {
        int width = this.f141577h.getWidth();
        int height = this.f141577h.getHeight();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f141578i.getLayoutParams();
        int iOrdinal = this.f141575f.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            layoutParams.setMargins((int) ((width * this.f141576g) - (this.f141578i.getWidth() / 2)), 0, 0, 0);
        } else {
            layoutParams.setMargins(0, (int) ((height * this.f141576g) - (this.f141578i.getHeight() / 2)), 0, 0);
        }
        this.f141578i.setLayoutParams(layoutParams);
    }

    public void setCurThemeStyle(int i16) {
    }

    public BubbleView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f141580n = 0.0f;
        this.f141581o = 0.0f;
        this.f141582p = 0.0f;
        this.f141583q = -1;
        a(context, attributeSet, i16);
    }
}
