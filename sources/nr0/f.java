package nr0;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.gif.k;
import fj0.h;
import kotlin.jvm.internal.o;
import mj0.n;

/* loaded from: classes15.dex */
public final class f extends mj0.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n holder) {
        super(holder);
        o.g(holder, "holder");
    }

    @Override // mj0.f
    public boolean b(Object obj, n viewWeakHolder) {
        k resource = (k) obj;
        o.g(resource, "resource");
        o.g(viewWeakHolder, "viewWeakHolder");
        View viewB = viewWeakHolder.b();
        ImageView imageView = viewB instanceof ImageView ? (ImageView) viewB : null;
        if (imageView == null) {
            return false;
        }
        Object obj2 = viewWeakHolder.f305593b.f356742a;
        imageView.setImageMatrix(null);
        if (obj2 instanceof sj0.d) {
            imageView.addOnLayoutChangeListener(new e(obj2, imageView));
        }
        imageView.setImageDrawable(resource);
        resource.start();
        return true;
    }

    @Override // mj0.f
    public int c() {
        return this.f305578a.f305594c;
    }

    @Override // mj0.f
    public void d(n viewWeakHolder, h request) {
        o.g(viewWeakHolder, "viewWeakHolder");
        o.g(request, "request");
    }
}
