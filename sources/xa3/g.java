package xa3;

import android.widget.ImageView;
import bv4.n0;

/* loaded from: classes10.dex */
public final class g implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f421911a;

    /* renamed from: b, reason: collision with root package name */
    public final String f421912b;

    public g(String thumbPath, String videoPath) {
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f421911a = thumbPath;
        this.f421912b = videoPath;
    }

    @Override // xa3.n
    public void b(ImageView thumbView, z10.a aVar) {
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        y10.j0 j0Var = (y10.j0) n0.c(y10.j0.class);
        ((at2.i) j0Var).aa(thumbView, 2, this.f421911a, this.f421912b, r5.hashCode(), -1, aVar, 0L);
    }
}
