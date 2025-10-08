package jr0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p2 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f282819a;

    public p2(Continuation continuation) {
        this.f282819a = continuation;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        Result.Companion companion = Result.INSTANCE;
        this.f282819a.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        Result.Companion companion = Result.INSTANCE;
        this.f282819a.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
