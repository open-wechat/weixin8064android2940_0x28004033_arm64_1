package wr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f416736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f416737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f416738f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d dVar, n nVar, Continuation continuation) {
        super(2, continuation);
        this.f416737e = dVar;
        this.f416738f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f416737e, this.f416738f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f416736d;
        d dVar = this.f416737e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = dVar.f416721c * 1000;
            this.f416736d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        n.a(this.f416738f, dVar.f416720b, dVar, true);
        return f0.f319900a;
    }
}
