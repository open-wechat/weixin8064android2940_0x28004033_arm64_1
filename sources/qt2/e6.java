package qt2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f339801d;

    public e6(ImageView imageView) {
        this.f339801d = new WeakReference(imageView);
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView = (ImageView) this.f339801d.get();
        Drawable drawable = imageView == null ? null : imageView.getDrawable();
        if (!(drawable instanceof g6)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ThumbDrawable", "[tomys] ownerView is null or not a ThumbDrawable, ignore this task.", null);
            return;
        }
        g6 g6Var = (g6) drawable;
        String str = g6Var.f339831d;
        g6Var.f339829b = ft2.p0.g().f(g6Var.f339831d, g6Var.f339832e, g6Var.f339833f, g6Var.f339836i, g6Var.f339837j);
        Bitmap bitmap = g6Var.f339829b;
        if (bitmap == null || bitmap.isRecycled()) {
            ft2.p0.g().a(new f6(g6Var.f339828a, st2.a0.d(g6Var.f339831d, g6Var.f339836i, g6Var.f339835h)));
            ft2.p0.g().e(g6Var.f339831d, g6Var.f339834g, g6Var.f339832e, g6Var.f339833f, g6Var.f339836i, g6Var.f339835h, g6Var.f339837j);
        }
        g6Var.invalidateSelf();
    }
}
