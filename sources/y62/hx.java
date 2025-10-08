package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jr4;

/* loaded from: classes3.dex */
public final class hx extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jr4 f430865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sx f430866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx(jr4 jr4Var, sx sxVar, Continuation continuation) {
        super(2, continuation);
        this.f430865e = jr4Var;
        this.f430866f = sxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hx(this.f430865e, this.f430866f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hx) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430864d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zA = x52.nl.f420402a.a(s65.x5.G1);
            sx sxVar = this.f430866f;
            jr4 jr4Var = this.f430865e;
            if (zA) {
                yi.j jVarA = pe2.d.f326752a.a();
                String string = jr4Var.getString(0);
                str = string != null ? string : "";
                String str2 = sxVar.f431738m;
                this.f430864d = 1;
                obj = ((cy0.m) jVarA).j(str, str2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                yi.j jVarA2 = pe2.d.f326752a.a();
                String string2 = jr4Var.getString(0);
                str = string2 != null ? string2 : "";
                String str3 = sxVar.f431738m;
                this.f430864d = 2;
                obj = ((cy0.m) jVarA2).h(str, str3, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
