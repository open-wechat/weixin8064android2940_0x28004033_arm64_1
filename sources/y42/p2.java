package y42;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f429670d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f429671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f429672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(long j16, Continuation continuation) {
        super(2, continuation);
        this.f429672f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p2 p2Var = new p2(this.f429672f, continuation);
        p2Var.f429671e = obj;
        return p2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f429670d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f429671e;
            StringBuilder sb6 = new StringBuilder("preloadTopicInfo: preload topic eventTopicId = ");
            long j16 = this.f429672f;
            sb6.append(j16);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb6.toString(), null);
            o2 o2Var = new o2(j16);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            rp2.a aVar2 = new rp2.a(o2Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), null, 4, null);
            this.f429670d = 1;
            if (iq1.l.h(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
