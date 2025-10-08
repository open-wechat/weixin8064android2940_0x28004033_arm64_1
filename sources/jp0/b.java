package jp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f281646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f281647e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f281648f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, p pVar, Continuation continuation) {
        super(2, continuation);
        this.f281647e = hVar;
        this.f281648f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f281647e, this.f281648f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f281646d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.f281647e;
            oq0.n nVar = hVar.f281659f;
            p pVar = this.f281648f;
            nVar.d(pVar.f281677a);
            this.f281646d = 1;
            if (hVar.f281659f.c(pVar.f281677a, false, this) == aVar) {
                return aVar;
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
