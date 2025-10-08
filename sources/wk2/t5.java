package wk2;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f393087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(com.tencent.mm.sdk.platformtools.r4 r4Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f393087d = r4Var;
        this.f393088e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t5(this.f393087d, this.f393088e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t5 t5Var = (t5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f393087d;
        String[] strArrB = r4Var.b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        for (String str : strArrB) {
            if (!x8.T0(this.f393088e, r4Var.getLong(str, -1L))) {
                r4Var.remove(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
