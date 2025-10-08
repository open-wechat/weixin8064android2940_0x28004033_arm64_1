package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f353855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(int i16, long j16, Continuation continuation) {
        super(2, continuation);
        this.f353854d = i16;
        this.f353855e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f353854d, this.f353855e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a2 a2Var = (a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = i2.f353906c;
        de4.z zVarV = aVar2 != null ? aVar2.v(this.f353854d) : null;
        com.tencent.mm.plugin.voipmp.platform.k kVar = i2.f353905b;
        if (kVar != null) {
            kVar.h(this.f353855e, zVarV);
        }
        return oh5.f0.f319900a;
    }
}
