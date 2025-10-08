package hm2;

import gf5.c30;
import gl.dd;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes2.dex */
public final class d implements gm2.a {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f263357a = y0.b();

    @Override // gm2.a
    public void a(WeakReference contextReference, dd mention, c30 bypassMessage) {
        o.g(contextReference, "contextReference");
        o.g(mention, "mention");
        o.g(bypassMessage, "bypassMessage");
        l.d(this.f263357a, null, null, new c(bypassMessage, contextReference, mention, null), 3, null);
    }
}
