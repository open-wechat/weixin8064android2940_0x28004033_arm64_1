package dz0;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.oi3;

/* loaded from: classes.dex */
public final class n5 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f217289a;

    public n5(Continuation continuation) {
        this.f217289a = continuation;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        Result.Companion companion = Result.INSTANCE;
        this.f217289a.resumeWith(Result.m311constructorimpl(new oh5.o(Boolean.FALSE, -1L, "errorType=" + i16 + " errorCode=" + i17 + " msg=" + str)));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        Result.Companion companion = Result.INSTANCE;
        this.f217289a.resumeWith(Result.m311constructorimpl(new oh5.o(Boolean.TRUE, Long.valueOf(data.f406582d), "")));
    }
}
