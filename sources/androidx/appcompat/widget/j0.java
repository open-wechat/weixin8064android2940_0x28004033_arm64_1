package androidx.appcompat.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public class j0 {

    /* renamed from: a */
    public final ImageView f5473a;

    /* renamed from: b */
    public o2 f5474b;

    public j0(ImageView imageView) {
        this.f5473a = imageView;
    }

    public void a() {
        o2 o2Var;
        ImageView imageView = this.f5473a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = y0.f5597a;
        }
        if (drawable == null || (o2Var = this.f5474b) == null) {
            return;
        }
        h0.m(drawable, o2Var, imageView.getDrawableState());
    }

    public void b(AttributeSet attributeSet, int i16) {
        int i17;
        ImageView imageView = this.f5473a;
        q2 q2VarL = q2.l(imageView.getContext(), attributeSet, g0.a.f234461g, i16, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (i17 = q2VarL.i(1, -1)) != -1 && (drawable = h0.a.a(imageView.getContext(), i17)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = y0.f5597a;
            }
            if (q2VarL.k(2)) {
                androidx.core.widget.j.c(imageView, q2VarL.b(2));
            }
            if (q2VarL.k(3)) {
                androidx.core.widget.j.d(imageView, y0.c(q2VarL.h(3, -1), null));
            }
        } finally {
            q2VarL.m();
        }
    }

    public void c(int i16) {
        ImageView imageView = this.f5473a;
        if (i16 != 0) {
            Drawable drawableA = h0.a.a(imageView.getContext(), i16);
            if (drawableA != null) {
                Rect rect = y0.f5597a;
            }
            imageView.setImageDrawable(drawableA);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
