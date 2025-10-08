package uh5;

import di5.l;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import vh5.j;

/* loaded from: classes12.dex */
public final class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public int f373053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f373054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Continuation continuation, l lVar) {
        super(continuation);
        this.f373054e = lVar;
        o.e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // vh5.a
    public Object invokeSuspend(Object obj) {
        int i16 = this.f373053d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f373053d = 2;
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        this.f373053d = 1;
        ResultKt.throwOnFailure(obj);
        l lVar = this.f373054e;
        o.e(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
        m0.e(lVar, 1);
        return lVar.invoke(this);
    }
}
