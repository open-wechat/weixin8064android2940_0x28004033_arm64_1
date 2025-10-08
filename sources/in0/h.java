package in0;

import com.tencent.mm.sdk.platformtools.m2;
import hn0.r;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r view) {
        super(view);
        o.g(view, "view");
    }

    @Override // in0.d
    public void i(pm0.c renderer) {
        o.g(renderer, "renderer");
        super.i(renderer);
        renderer.f328725q = new g(renderer, this);
        m2.j(this.f271216b, "setPreviewRenderer: " + renderer.hashCode(), null);
    }
}
