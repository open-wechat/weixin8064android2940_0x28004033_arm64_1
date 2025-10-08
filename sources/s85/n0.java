package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f353932d = p0Var;
        this.f353933e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f353932d, this.f353933e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n0 n0Var = (n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x85.h hVar = this.f353932d.f353954n;
        String str = this.f353933e;
        if (str == null) {
            str = "";
        }
        hVar.getClass();
        if (!kotlin.jvm.internal.o.b(str, "")) {
            hVar.f421547c.A(str);
        }
        return oh5.f0.f319900a;
    }
}
