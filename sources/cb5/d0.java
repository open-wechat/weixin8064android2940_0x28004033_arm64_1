package cb5;

import eb5.a1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.q0;

/* loaded from: classes14.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f21878d;

    /* renamed from: e, reason: collision with root package name */
    public int f21879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f21880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bb5.g f21881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f21882h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, bb5.g gVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f21880f = f0Var;
        this.f21881g = gVar;
        this.f21882h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f21880f, this.f21881g, this.f21882h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        Object objF;
        Object objF2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f21879e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        bb5.g gVar = this.f21881g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f0 f0Var2 = this.f21880f;
            boolean z17 = f0Var2.f21904b;
            boolean z18 = f0Var2.f21905c;
            wa5.l lVar = f0Var2.f21906d;
            boolean z19 = f0Var2.f21907e;
            wa5.l lVar2 = f0Var2.f21908f;
            boolean zB = gVar.b(4);
            boolean zB2 = gVar.b(2);
            boolean zB3 = gVar.b(1);
            gVar.f14107a.d(new c0(this.f21882h, z17, z18, lVar, z19, lVar2, zB, zB2, zB3));
            if (!z17 && !z18) {
                if (zB && z19) {
                    z16 = zB3;
                    lVar2 = lVar;
                } else if (!zB2 || lVar2 == null) {
                    z16 = zB3;
                    lVar2 = null;
                } else {
                    z16 = zB3;
                }
                this.f21878d = z16;
                this.f21879e = 1;
                a1 a1Var = gVar.f14109c;
                a1Var.getClass();
                objF = y0.f(new eb5.i0(a1Var, lVar2, null), this);
                if (objF == aVar) {
                    return aVar;
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objF2 = obj;
            if (!((Boolean) objF2).booleanValue()) {
                gVar.f14109c.f(0);
            }
            return f0Var;
        }
        boolean z26 = this.f21878d;
        ResultKt.throwOnFailure(obj);
        z16 = z26;
        objF = obj;
        if (!((Boolean) objF).booleanValue()) {
            if (z16) {
                long j16 = this.f21882h;
                this.f21879e = 2;
                q0 q0Var = q0.f327432d;
                a1 a1Var2 = gVar.f14109c;
                a1Var2.getClass();
                objF2 = y0.f(new eb5.b0(a1Var2, j16, q0Var, null), this);
                if (objF2 == aVar) {
                    return aVar;
                }
                if (!((Boolean) objF2).booleanValue()) {
                }
            }
            gVar.f14109c.f(0);
        }
        return f0Var;
    }
}
