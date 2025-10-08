package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class y9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterCgiResponse f217537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(di5.l lVar, FlutterCgiResponse flutterCgiResponse, Continuation continuation) {
        super(2, continuation);
        this.f217536d = lVar;
        this.f217537e = flutterCgiResponse;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y9(this.f217536d, this.f217537e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y9 y9Var = (y9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f217536d.invoke(Result.m310boximpl(Result.m311constructorimpl(this.f217537e)));
        return oh5.f0.f319900a;
    }
}
