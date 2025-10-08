package xa3;

import android.widget.ImageView;

/* loaded from: classes10.dex */
public interface n {
    static /* synthetic */ void a(n nVar, ImageView imageView, z10.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachThumb");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        nVar.b(imageView, aVar);
    }

    void b(ImageView imageView, z10.a aVar);
}
