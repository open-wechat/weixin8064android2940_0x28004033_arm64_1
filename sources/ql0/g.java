package ql0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f337930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f337932f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f337933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x xVar, byte[] bArr, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f337931e = xVar;
        this.f337932f = bArr;
        this.f337933g = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f337931e, this.f337932f, this.f337933g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337930d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            am0.j jVar = this.f337931e.f337972m.f4315b;
            cm0.p pVar = this.f337931e.f337973n;
            byte[] bArr = this.f337932f;
            int i17 = jVar.f4312a;
            int i18 = jVar.f4313b;
            this.f337930d = 1;
            if (pVar.l(bArr, i17, i18, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Continuation continuation = this.f337933g;
        Result.Companion companion = Result.INSTANCE;
        f0 f0Var = f0.f319900a;
        continuation.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
