package at0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f9049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f9050f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(di5.l lVar, c0 c0Var, Continuation continuation) {
        super(3, continuation);
        this.f9049e = lVar;
        this.f9050f = c0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        g gVar = new g(this.f9049e, this.f9050f, (Continuation) obj3);
        gVar.f9048d = (Throwable) obj2;
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.e("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "startMovieCreation: err", (Throwable) this.f9048d);
        Result.Companion companion = Result.INSTANCE;
        this.f9049e.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        this.f9050f.f292771d = true;
        return f0.f319900a;
    }
}
