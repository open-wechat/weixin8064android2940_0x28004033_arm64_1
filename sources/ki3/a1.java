package ki3;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a1 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f289935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f289936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, Continuation continuation) {
        super(1, continuation);
        this.f289936e = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new a1(this.f289936e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((a1) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289935d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar = this.f289936e.f289977g;
            this.f289935d = 1;
            obj = lVar.invoke(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar2 = (oh5.l) obj;
        return new kk3.m0((List) lVar2.f319907d, (List) lVar2.f319908e);
    }
}
