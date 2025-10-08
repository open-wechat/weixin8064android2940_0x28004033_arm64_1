package at0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f9034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f9035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.l lVar, c0 c0Var, Continuation continuation) {
        super(3, continuation);
        this.f9034e = lVar;
        this.f9035f = c0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        a aVar = new a(this.f9034e, this.f9035f, (Continuation) obj3);
        aVar.f9033d = (Throwable) obj2;
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.e("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "recreateCreation: err", (Throwable) this.f9033d);
        Result.Companion companion = Result.INSTANCE;
        this.f9034e.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        this.f9035f.f292771d = true;
        return f0.f319900a;
    }
}
