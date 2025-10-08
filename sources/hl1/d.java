package hl1;

import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes6.dex */
public final class d extends a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f263151a = new d();

    @Override // hl1.e
    public boolean a(gl1.b request) {
        o.g(request, "request");
        return true;
    }

    @Override // hl1.e
    public boolean b(gl1.b request, gl1.a callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new c(request, callback));
        return true;
    }

    @Override // hl1.e
    public String name() {
        return "MicroMsg.HttpContentFetcher";
    }
}
