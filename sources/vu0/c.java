package vu0;

import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f386191a;

    /* renamed from: b, reason: collision with root package name */
    public final int f386192b;

    public c(ImageView imageView, String str) {
        this.f386191a = new WeakReference(imageView);
        if (imageView != null) {
            this.f386192b = imageView.hashCode();
        } else {
            this.f386192b = hashCode();
        }
    }

    public ImageView a() {
        ImageView imageView;
        WeakReference weakReference = this.f386191a;
        if (weakReference == null || (imageView = (ImageView) weakReference.get()) == null) {
            return null;
        }
        return imageView;
    }
}
