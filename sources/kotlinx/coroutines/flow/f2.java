package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f292898d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292899e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f292900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f292901g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(di5.q qVar, Continuation continuation) {
        super(3, continuation);
        this.f292901g = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        f2 f2Var = new f2(this.f292901g, (Continuation) obj3);
        f2Var.f292899e = (k) obj;
        f2Var.f292900f = (Object[]) obj2;
        return f2Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f292898d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (k) this.f292899e;
            Object[] objArr = (Object[]) this.f292900f;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            this.f292899e = kVar;
            this.f292898d = 1;
            obj = this.f292901g.invoke(obj2, obj3, this);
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
            kVar = (k) this.f292899e;
            ResultKt.throwOnFailure(obj);
        }
        this.f292899e = null;
        this.f292898d = 2;
        if (kVar.emit(obj, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
