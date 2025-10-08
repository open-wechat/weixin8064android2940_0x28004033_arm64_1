package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class dw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f430489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f430490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(com.tencent.mm.sdk.platformtools.r4 r4Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f430489d = r4Var;
        this.f430490e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dw(this.f430489d, this.f430490e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        dw dwVar = (dw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dwVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f430489d;
        String[] strArrB = r4Var.b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        for (String str : strArrB) {
            long j16 = r4Var.getLong(str, -1L);
            if (j16 > 0 && this.f430490e - j16 > 604800000) {
                r4Var.remove(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
