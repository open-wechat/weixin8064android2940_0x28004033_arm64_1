package un3;

import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes7.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f374415a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f374416b = h.a(b.f374413d);

    @Override // un3.a
    public void a(e request, oe0.a aVar) {
        o.g(request, "request");
        new sn3.a(request, aVar).j().i(new c(request));
    }

    @Override // un3.a
    public boolean b(e request) {
        o.g(request, "request");
        return ((Boolean) ((n) f374416b).getValue()).booleanValue() && request.f374423g != null;
    }

    @Override // un3.a
    public String name() {
        return "ScanCodeOcrNormalReporter";
    }
}
