package fv4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;

/* loaded from: classes11.dex */
public class c extends Drawable.ConstantState {

    /* renamed from: a */
    public final Picture f233862a;

    /* renamed from: b */
    public Bitmap f233863b;

    /* renamed from: c */
    public final int f233864c;

    public c(Picture picture, int i16) {
        this.f233862a = picture;
        this.f233864c = i16;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new d(this.f233862a, this.f233864c);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return newDrawable();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        return newDrawable();
    }
}
