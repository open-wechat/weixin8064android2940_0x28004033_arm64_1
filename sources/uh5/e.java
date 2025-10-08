package uh5;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import th5.l;

/* loaded from: classes12.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public int f373060d;

    /* renamed from: e */
    public final /* synthetic */ p f373061e;

    /* renamed from: f */
    public final /* synthetic */ Object f373062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Continuation continuation, l lVar, p pVar, Object obj) {
        super(continuation, lVar);
        this.f373061e = pVar;
        this.f373062f = obj;
        o.e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // vh5.a
    public Object invokeSuspend(Object obj) {
        int i16 = this.f373060d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f373060d = 2;
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        this.f373060d = 1;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f373061e;
        o.e(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        m0.e(pVar, 2);
        return pVar.invoke(this.f373062f, this);
    }
}
