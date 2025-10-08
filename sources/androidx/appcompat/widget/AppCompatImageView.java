package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: d */
    public final d0 f5223d;

    /* renamed from: e */
    public final j0 f5224e;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            d0Var.a();
        }
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            j0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            return d0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        o2 o2Var;
        j0 j0Var = this.f5224e;
        if (j0Var == null || (o2Var = j0Var.f5474b) == null) {
            return null;
        }
        return o2Var.f5525a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        o2 o2Var;
        j0 j0Var = this.f5224e;
        if (j0Var == null || (o2Var = j0Var.f5474b) == null) {
            return null;
        }
        return o2Var.f5526b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return ((this.f5224e.f5473a.getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            d0Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            d0Var.f(i16);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            j0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            j0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i16) {
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            j0Var.c(i16);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            j0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            d0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f5223d;
        if (d0Var != null) {
            d0Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            if (j0Var.f5474b == null) {
                j0Var.f5474b = new o2();
            }
            o2 o2Var = j0Var.f5474b;
            o2Var.f5525a = colorStateList;
            o2Var.f5528d = true;
            j0Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        j0 j0Var = this.f5224e;
        if (j0Var != null) {
            if (j0Var.f5474b == null) {
                j0Var.f5474b = new o2();
            }
            o2 o2Var = j0Var.f5474b;
            o2Var.f5526b = mode;
            o2Var.f5527c = true;
            j0Var.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        n2.a(context);
        d0 d0Var = new d0(this);
        this.f5223d = d0Var;
        d0Var.d(attributeSet, i16);
        j0 j0Var = new j0(this);
        this.f5224e = j0Var;
        j0Var.b(attributeSet, i16);
    }
}
