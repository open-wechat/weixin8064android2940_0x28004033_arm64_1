package at0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f9052e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f9053f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(c0 c0Var, di5.l lVar, Continuation continuation) {
        super(3, continuation);
        this.f9052e = c0Var;
        this.f9053f = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        h hVar = new h(this.f9052e, this.f9053f, (Continuation) obj3);
        hVar.f9051d = (Throwable) obj2;
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f9051d;
        StringBuilder sb6 = new StringBuilder("startMovieCreation: ");
        sb6.append(th6 == null);
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", sb6.toString(), null);
        if (th6 == null && !this.f9052e.f292771d) {
            Result.Companion companion = Result.INSTANCE;
            this.f9053f.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
        }
        return f0.f319900a;
    }
}
