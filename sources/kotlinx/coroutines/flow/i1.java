package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f292940d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292941e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f292942f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f292943g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(di5.p pVar, Continuation continuation) {
        super(3, continuation);
        this.f292943g = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        i1 i1Var = new i1(this.f292943g, (Continuation) obj3);
        i1Var.f292941e = (k) obj;
        i1Var.f292942f = obj2;
        return i1Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f292940d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (k) this.f292941e;
            Object obj2 = this.f292942f;
            this.f292941e = kVar;
            this.f292940d = 1;
            obj = this.f292943g.invoke(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            kVar = (k) this.f292941e;
            ResultKt.throwOnFailure(obj);
        }
        this.f292941e = null;
        this.f292940d = 2;
        if (kVar.emit(obj, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
