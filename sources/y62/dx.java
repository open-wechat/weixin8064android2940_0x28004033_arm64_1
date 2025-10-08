package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.e42;
import wq4.wy6;

/* loaded from: classes3.dex */
public final class dx extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e42 f430492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gx f430493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(e42 e42Var, gx gxVar, Continuation continuation) {
        super(2, continuation);
        this.f430492e = e42Var;
        this.f430493f = gxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dx(this.f430492e, this.f430493f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((dx) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430491d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yi.j jVarA = pe2.d.f326752a.a();
            wy6 wy6Var = (wy6) this.f430492e.getCustom(0);
            if (wy6Var == null || (string = wy6Var.getString(1)) == null) {
                string = "";
            }
            String str = this.f430493f.f430778m;
            this.f430491d = 1;
            obj = ((cy0.m) jVarA).j(string, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
