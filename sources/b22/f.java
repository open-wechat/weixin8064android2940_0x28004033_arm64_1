package b22;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f11262d;

    /* renamed from: e */
    public final /* synthetic */ k f11263e;

    public f(ImageView imageView, k kVar) {
        this.f11262d = imageView;
        this.f11263e = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f11262d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = this.f11263e.L3(imageView.getWidth());
        imageView.setLayoutParams(layoutParams);
    }
}
