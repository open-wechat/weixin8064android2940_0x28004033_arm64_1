package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.l0;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import y45.c3;

/* loaded from: classes8.dex */
public class ThreeDotsLoadingView extends FrameLayout {

    /* renamed from: o, reason: collision with root package name */
    public static int f198049o = -16777216;

    /* renamed from: d, reason: collision with root package name */
    public int f198050d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f198051e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f198052f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f198053g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f198054h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f198055i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f198056m;

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f198057n;

    public ThreeDotsLoadingView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198050d = f198049o;
        this.f198051e = false;
        this.f198052f = false;
        this.f198057n = new c3(this);
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        this.f198053g = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.bpi, (ViewGroup) this, true);
        int color = context.getResources().getColor(R.color.f35552f5);
        f198049o = color;
        this.f198050d = color;
        this.f198054h = (ImageView) this.f198053g.findViewById(R.id.ily);
        this.f198055i = (ImageView) this.f198053g.findViewById(R.id.ilz);
        this.f198056m = (ImageView) this.f198053g.findViewById(R.id.f42084im0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l0.f86495c);
            this.f198050d = typedArrayObtainStyledAttributes.getColor(0, f198049o);
            typedArrayObtainStyledAttributes.recycle();
        }
        d();
    }

    public final AnimationDrawable b(int i16, float[] fArr) {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        m2.j("ThreeDotsLoadingView", "AnimationDrawable hash:" + animationDrawable.hashCode(), null);
        animationDrawable.setOneShot(false);
        for (float f16 : fArr) {
            animationDrawable.addFrame(c(i16, f16), 300);
        }
        return animationDrawable;
    }

    public final Drawable c(int i16, float f16) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(32);
        shapeDrawable.setIntrinsicWidth(32);
        shapeDrawable.getPaint().setColor(i16);
        shapeDrawable.getPaint().setAlpha((int) (f16 * 255.0f));
        return shapeDrawable;
    }

    public final void d() {
        this.f198054h.setImageDrawable(c(this.f198050d, 0.5f));
        this.f198055i.setImageDrawable(c(this.f198050d, 0.4f));
        this.f198056m.setImageDrawable(c(this.f198050d, 0.3f));
    }

    public void e() {
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.b(this)) {
            this.f198052f = true;
        } else {
            if (this.f198051e) {
                return;
            }
            this.f198051e = true;
            d();
            postDelayed(this.f198057n, 300L);
        }
    }

    public void f() {
        this.f198052f = false;
        if (this.f198051e) {
            this.f198051e = false;
            removeCallbacks(this.f198057n);
            if (this.f198054h.getDrawable() instanceof AnimationDrawable) {
                ((AnimationDrawable) this.f198054h.getDrawable()).stop();
                ((AnimationDrawable) this.f198055i.getDrawable()).stop();
                ((AnimationDrawable) this.f198056m.getDrawable()).stop();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f198052f) {
            this.f198052f = false;
            e();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        this.f198054h.setAlpha(f16);
        this.f198055i.setAlpha(f16);
        this.f198056m.setAlpha(f16);
        if (getBackground() != null) {
            getBackground().setAlpha(Math.round(f16 * 255.0f));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (8 == i16 || 4 == i16) {
            f();
        }
        super.setVisibility(i16);
    }

    public ThreeDotsLoadingView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198050d = f198049o;
        this.f198051e = false;
        this.f198052f = false;
        this.f198057n = new c3(this);
        a(context, attributeSet);
    }
}
