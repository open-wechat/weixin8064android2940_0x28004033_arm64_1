package ql0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f337950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f337952f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f337951e = xVar;
        this.f337952f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f337951e, this.f337952f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337950d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x xVar = this.f337951e;
            cm0.p pVar = xVar.f337973n;
            c cVar = this.f337952f;
            pVar.f25102m = cVar;
            if ((xVar.f337974o != null) && cVar != null) {
                this.f337950d = 1;
                if (cVar.a(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
