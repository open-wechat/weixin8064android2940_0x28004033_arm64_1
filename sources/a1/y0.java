package a1;

import java.util.List;

/* loaded from: classes12.dex */
public final class y0 implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.b0 f337a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.d f338b;

    /* renamed from: c, reason: collision with root package name */
    public List f339c;

    public y0() {
        androidx.compose.foundation.lazy.layout.b0 b0Var = new androidx.compose.foundation.lazy.layout.b0();
        this.f337a = b0Var;
        this.f338b = b0Var;
    }

    public void a(Object obj, Object obj2, di5.q content) {
        kotlin.jvm.internal.o.g(content, "content");
        this.f337a.a(1, new m(obj != null ? new v0(obj) : null, new w0(obj2), q1.i.c(1604220427, true, new x0(content))));
    }

    public void b(int i16, di5.l lVar, di5.l contentType, di5.r itemContent) {
        kotlin.jvm.internal.o.g(contentType, "contentType");
        kotlin.jvm.internal.o.g(itemContent, "itemContent");
        this.f337a.a(i16, new m(lVar, contentType, itemContent));
    }
}
