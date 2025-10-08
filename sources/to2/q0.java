package to2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ji2;

/* loaded from: classes2.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f366332d;

    /* renamed from: e */
    public /* synthetic */ Object f366333e;

    /* renamed from: f */
    public final /* synthetic */ r0 f366334f;

    /* renamed from: g */
    public final /* synthetic */ int f366335g;

    /* renamed from: h */
    public final /* synthetic */ int f366336h;

    /* renamed from: i */
    public final /* synthetic */ ji2 f366337i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, int i16, int i17, ji2 ji2Var, Continuation continuation) {
        super(2, continuation);
        this.f366334f = r0Var;
        this.f366335g = i16;
        this.f366336h = i17;
        this.f366337i = ji2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q0 q0Var = new q0(this.f366334f, this.f366335g, this.f366336h, this.f366337i, continuation);
        q0Var.f366333e = obj;
        return q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366332d;
        r0 r0Var = this.f366334f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f366333e;
            p0 p0Var = new p0(this.f366335g, r0Var, this.f366336h, this.f366337i);
            r0Var.f366346e = true;
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            j32.d dVar = new j32.d(p0Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), null, 4, null);
            this.f366332d = 1;
            if (dVar.i(false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        r0Var.f366346e = false;
        return oh5.f0.f319900a;
    }
}
