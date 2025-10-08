package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f382594d;

    /* renamed from: e */
    public final /* synthetic */ l5 f382595e;

    /* renamed from: f */
    public final /* synthetic */ boolean f382596f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(boolean z16, l5 l5Var, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f382594d = z16;
        this.f382595e = l5Var;
        this.f382596f = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j5(this.f382594d, this.f382595e, this.f382596f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j5 j5Var = (j5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l5 l5Var = this.f382595e;
        boolean z16 = this.f382594d;
        if (!z16) {
            boolean z17 = l5Var.f382616e;
            boolean z18 = this.f382596f;
            if (z17 && !z18 && l5Var.f382617f == 1) {
                l5Var.f382615d.f298283e.setLightTorch(false);
            }
            if (l5Var.f382616e && z18) {
                l5Var.f382615d.f298283e.setLightTorch(false);
            }
        } else if (l5Var.f382617f == 2) {
            l5Var.f382615d.f298283e.setLightTorch(z16);
        }
        return oh5.f0.f319900a;
    }
}
