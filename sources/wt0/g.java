package wt0;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class g extends w {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Drawable f417024h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, ImageView imageView, b bVar2, String str, e0 e0Var, Drawable drawable) {
        super(imageView, bVar2, str, e0Var, null);
        this.f417024h = drawable;
    }

    @Override // wt0.u
    public void d() {
        Drawable drawable;
        WeakReference weakReference = this.f417043d;
        if (((ImageView) weakReference.get()) == null || (drawable = this.f417024h) == null) {
            return;
        }
        ((ImageView) weakReference.get()).setImageDrawable(drawable);
    }
}
