package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f292871d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292872e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f292873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.t f292874g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Continuation continuation, di5.t tVar) {
        super(3, continuation);
        this.f292874g = tVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        c2 c2Var = new c2((Continuation) obj3, this.f292874g);
        c2Var.f292872e = (k) obj;
        c2Var.f292873f = (Object[]) obj2;
        return c2Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f292871d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (k) this.f292872e;
            Object[] objArr = (Object[]) this.f292873f;
            di5.t tVar = this.f292874g;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            this.f292872e = kVar;
            this.f292871d = 1;
            obj = tVar.I(obj2, obj3, obj4, obj5, obj6, this);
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
            kVar = (k) this.f292872e;
            ResultKt.throwOnFailure(obj);
        }
        this.f292872e = null;
        this.f292871d = 2;
        if (kVar.emit(obj, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
