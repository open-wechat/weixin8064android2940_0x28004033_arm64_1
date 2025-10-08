package xv4;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f427908a;

    public e(Continuation continuation) {
        this.f427908a = continuation;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        o.g(projectId, "projectId");
        Result.Companion companion = Result.INSTANCE;
        this.f427908a.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        o.g(projectId, "projectId");
        o.g(name, "name");
        Result.Companion companion = Result.INSTANCE;
        this.f427908a.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
