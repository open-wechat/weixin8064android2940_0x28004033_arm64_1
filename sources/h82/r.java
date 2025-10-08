package h82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.rk1;

/* loaded from: classes7.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f259859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk1 f259860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f259861f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(rk1 rk1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f259860e = rk1Var;
        this.f259861f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f259860e, this.f259861f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259859d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder();
            rk1 rk1Var = this.f259860e;
            sb6.append(rk1Var.getInteger(0));
            sb6.append("-anchor_url");
            String string = sb6.toString();
            String string2 = rk1Var.getString(3);
            this.f259859d = 1;
            obj = x.a(string, string2, this.f259861f, this);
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
