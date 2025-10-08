package androidx.paging.compose;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import vh5.l;
import z4.j3;
import z4.o3;

/* loaded from: classes12.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f7386d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f7387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f7388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(2, continuation);
        this.f7388f = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f7388f, continuation);
        bVar.f7387e = obj;
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((j3) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f7386d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j3 j3Var = (j3) this.f7387e;
            d dVar = this.f7388f.f7393c;
            this.f7386d = 1;
            dVar.getClass();
            Object objA = dVar.f441717e.a(0, new o3(dVar, j3Var, null), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
