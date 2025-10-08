package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f418823d;

    /* renamed from: e, reason: collision with root package name */
    public Object f418824e;

    /* renamed from: f, reason: collision with root package name */
    public long f418825f;

    /* renamed from: g, reason: collision with root package name */
    public int f418826g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f418827h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m3 f418828i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f418829m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f418830n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(m3 m3Var, kotlin.jvm.internal.g0 g0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f418828i = m3Var;
        this.f418829m = g0Var;
        this.f418830n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k3 k3Var = new k3(this.f418828i, this.f418829m, this.f418830n, continuation);
        k3Var.f418827h = obj;
        return k3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k3) create((p2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.g0 g0Var;
        m3 m3Var;
        long j16;
        m3 m3Var2;
        float f16;
        float f17;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418826g;
        y1 y1Var = y1.Horizontal;
        int i17 = 1;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p2 p2Var = (p2) this.f418827h;
            m3 m3Var3 = this.f418828i;
            j3 j3Var = new j3(m3Var3, new i3(m3Var3, p2Var));
            q1 q1Var = m3Var3.f418871e;
            kotlin.jvm.internal.g0 g0Var2 = this.f418829m;
            long j17 = g0Var2.f292780d;
            y1 y1Var2 = m3Var3.f418867a;
            long j18 = this.f418830n;
            float fB = y1Var2 == y1Var ? i3.w.b(j18) : i3.w.c(j18);
            if (m3Var3.f418868b) {
                fB *= -1;
            }
            this.f418827h = m3Var3;
            this.f418823d = m3Var3;
            this.f418824e = g0Var2;
            this.f418825f = j17;
            this.f418826g = 1;
            obj = q1Var.a(j3Var, fB, this);
            if (obj == aVar) {
                return aVar;
            }
            g0Var = g0Var2;
            m3Var = m3Var3;
            j16 = j17;
            m3Var2 = m3Var;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j19 = this.f418825f;
            kotlin.jvm.internal.g0 g0Var3 = (kotlin.jvm.internal.g0) this.f418824e;
            m3 m3Var4 = (m3) this.f418823d;
            m3Var2 = (m3) this.f418827h;
            ResultKt.throwOnFailure(obj);
            g0Var = g0Var3;
            m3Var = m3Var4;
            j16 = j19;
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (m3Var2.f418868b) {
            fFloatValue *= -1;
        }
        if (m3Var.f418867a == y1Var) {
            i17 = 2;
            f17 = fFloatValue;
            f16 = 0.0f;
        } else {
            f16 = fFloatValue;
            f17 = 0.0f;
        }
        g0Var.f292780d = i3.w.a(j16, f17, f16, i17, null);
        return oh5.f0.f319900a;
    }
}
