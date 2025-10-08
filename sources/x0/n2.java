package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418880d;

    /* renamed from: e */
    public /* synthetic */ Object f418881e;

    /* renamed from: f */
    public final /* synthetic */ float f418882f;

    /* renamed from: g */
    public final /* synthetic */ v0.o f418883g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418884h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(float f16, v0.o oVar, kotlin.jvm.internal.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f418882f = f16;
        this.f418883g = oVar;
        this.f418884h = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n2 n2Var = new n2(this.f418882f, this.f418883g, this.f418884h, continuation);
        n2Var.f418881e = obj;
        return n2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((p2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        v0.v vVarC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418880d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p2 p2Var = (p2) this.f418881e;
            v0.o oVar = this.f418883g;
            m2 m2Var = new m2(this.f418884h, p2Var);
            this.f418880d = 1;
            v0.v2 v2Var = v0.p3.f377572a;
            Float f16 = new Float(0.0f);
            Float f17 = new Float(this.f418882f);
            v0.w2 w2Var = (v0.w2) v2Var;
            v0.v vVar = (v0.v) w2Var.f377644a.invoke(new Float(0.0f));
            if (vVar == null) {
                v0.v vVar2 = (v0.v) w2Var.f377644a.invoke(f16);
                kotlin.jvm.internal.o.g(vVar2, "<this>");
                vVarC = vVar2.c();
            } else {
                vVarC = vVar;
            }
            v0.v vVar3 = vVarC;
            Object objA = v0.y1.a(new v0.q(v2Var, f16, vVar3, 0L, 0L, false, 56, null), new v0.z1(oVar, v2Var, f16, f17, vVar3), Long.MIN_VALUE, new v0.p1(m2Var, v2Var), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
