package p95;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f325890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f325891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f325892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, long j16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f325890d = eVar;
        this.f325891e = j16;
        this.f325892f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f325890d, this.f325891e, this.f325892f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        e eVar = this.f325890d;
        if (eVar.f325896d && eVar.f325898f) {
            eVar.a(eVar.f325893a, eVar.f325894b, eVar.f325895c, this.f325891e, this.f325892f);
        }
        return f0.f319900a;
    }
}
