package xa3;

import android.widget.ImageView;
import bv4.n0;

/* loaded from: classes10.dex */
public final class i implements n {

    /* renamed from: a */
    public final d f421918a;

    public i(d videoInfo) {
        kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
        this.f421918a = videoInfo;
    }

    @Override // xa3.n
    public void b(ImageView thumbView, z10.a aVar) {
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        y10.j0 j0Var = (y10.j0) n0.c(y10.j0.class);
        d dVar = this.f421918a;
        ((at2.i) j0Var).aa(thumbView, 2, dVar.f421884e, dVar.a(), dVar.hashCode(), -1, aVar, 0L);
    }
}
