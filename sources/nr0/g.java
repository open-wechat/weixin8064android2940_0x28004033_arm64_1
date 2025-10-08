package nr0;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.gif.k;
import kotlin.jvm.internal.o;
import mj0.n;

/* loaded from: classes15.dex */
public final class g extends gj0.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(sj0.a reqValue, c configuration) {
        super(reqValue, configuration);
        o.g(reqValue, "reqValue");
        o.g(configuration, "configuration");
    }

    @Override // fj0.b
    public void b(ImageView imageView, boolean z16) {
        o.g(imageView, "imageView");
    }

    @Override // fj0.b
    public void c(ImageView imageView) {
        o.g(imageView, "imageView");
        Drawable drawable = imageView.getDrawable();
        k kVar = drawable instanceof k ? (k) drawable : null;
        if (kVar != null) {
            kVar.stop();
        }
        if (this.f247293l == null) {
            this.f247293l = new f(new n(imageView, this.f247282a));
        }
        f();
    }
}
