package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterCgiResponse f217455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(di5.l lVar, FlutterCgiResponse flutterCgiResponse, Continuation continuation) {
        super(2, continuation);
        this.f217454d = lVar;
        this.f217455e = flutterCgiResponse;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v9(this.f217454d, this.f217455e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v9 v9Var = (v9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f217454d.invoke(Result.m310boximpl(Result.m311constructorimpl(this.f217455e)));
        return oh5.f0.f319900a;
    }
}
