package qt2;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class f6 implements ft2.n0 {

    /* renamed from: a */
    public final WeakReference f339817a;

    /* renamed from: b */
    public final String f339818b;

    public f6(ImageView imageView, String str) {
        this.f339817a = new WeakReference(imageView);
        this.f339818b = str;
    }

    @Override // ft2.n0
    public String a() {
        return this.f339818b;
    }

    @Override // ft2.n0
    public void b(String str) {
        ImageView imageView;
        Drawable drawableC = c();
        boolean z16 = drawableC instanceof g6;
        WeakReference weakReference = this.f339817a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ThumbDrawable", "drawable [%s] in ownerRef [%s] is not a ThumbDrawable, ignore.", drawableC, weakReference);
            return;
        }
        g6 g6Var = (g6) drawableC;
        if (!st2.a0.d(g6Var.f339831d, g6Var.f339836i, g6Var.f339835h).equals(str) || (imageView = (ImageView) weakReference.get()) == null) {
            return;
        }
        imageView.post(new e6(imageView));
    }

    public final Drawable c() {
        ImageView imageView = (ImageView) this.f339817a.get();
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public boolean equals(Object obj) {
        Drawable drawableC;
        if (obj == null) {
            return false;
        }
        Drawable drawableC2 = c();
        if (!(obj instanceof f6)) {
            if (obj instanceof g6) {
                drawableC = (Drawable) obj;
            }
            return false;
        }
        drawableC = ((f6) obj).c();
        if (drawableC2 != null && drawableC != null) {
            return drawableC2.equals(drawableC);
        }
        return false;
    }

    public int hashCode() {
        Drawable drawableC = c();
        return drawableC != null ? drawableC.hashCode() : super.hashCode();
    }

    public String toString() {
        return "decodeTaskKey:" + this.f339818b + " ownerRef:" + this.f339817a;
    }
}
