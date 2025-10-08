package g32;

import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b3 implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f235372a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f235373b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f235374c;

    public b3(p2 p2Var, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f235372a = p2Var;
        this.f235373b = c0Var;
        this.f235374c = continuation;
    }

    @Override // g32.p2
    public void a(int i16, int i17, String str, s2 resp, List interceptors) {
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        this.f235372a.a(i16, i17, str, resp, interceptors);
        kotlin.jvm.internal.c0 c0Var = this.f235373b;
        if (!c0Var.f292771d) {
            this.f235374c.resumeWith(Result.m311constructorimpl(resp));
        }
        c0Var.f292771d = true;
    }
}
