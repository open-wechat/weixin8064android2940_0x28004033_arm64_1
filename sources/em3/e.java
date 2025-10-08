package em3;

import cm3.i;
import cm3.k;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import yq4.l0;
import yq4.n0;
import yq4.q;

/* loaded from: classes9.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public int f222100d;

    /* renamed from: e */
    public int f222101e;

    /* renamed from: f */
    public Object f222102f;

    /* renamed from: g */
    public int f222103g;

    /* renamed from: h */
    public final /* synthetic */ q f222104h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f222104h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f222104h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        yq4.f fVar;
        String str;
        Object objA;
        int i17;
        yq4.g gVar;
        uh5.a aVar = uh5.a.f373049d;
        int i18 = this.f222103g;
        k kVar = cm3.l.E;
        if (i18 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f222104h;
            n0 n0Var = qVar.f438802e;
            if (n0Var != null) {
                int i19 = n0Var.f438784d;
                l0 l0Var = qVar.f438801d;
                if (l0Var != null) {
                    i16 = l0Var.f438771e;
                    if (l0Var != null) {
                        int i26 = l0Var.f438772f;
                        if (n0Var == null) {
                            return null;
                        }
                        boolean z16 = false;
                        if (n0Var != null && n0Var.f438788h) {
                            z16 = true;
                        }
                        if (z16) {
                            return null;
                        }
                        if (i19 != 2) {
                            i iVarH = k.h(kVar, i16, i26, n0Var, null, 8, null);
                            if (iVarH == null) {
                                return null;
                            }
                            return new ul3.b(1, i16, i26, false, iVarH);
                        }
                        yq4.g gVar2 = n0Var.f438786f;
                        if (gVar2 != null && (fVar = gVar2.f438729d) != null) {
                            long j16 = fVar.f438718d;
                            if (fVar != null && (str = fVar.f438719e) != null) {
                                this.f222102f = gVar2;
                                this.f222100d = i16;
                                this.f222101e = i26;
                                this.f222103g = 1;
                                objA = h.a(j16, str, this);
                                if (objA == aVar) {
                                    return aVar;
                                }
                                i17 = i26;
                                gVar = gVar2;
                            }
                        }
                        return null;
                    }
                }
            }
            return null;
        }
        if (i18 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i17 = this.f222101e;
        int i27 = this.f222100d;
        yq4.g gVar3 = (yq4.g) this.f222102f;
        ResultKt.throwOnFailure(obj);
        i16 = i27;
        gVar = gVar3;
        objA = obj;
        a aVar2 = (a) objA;
        if (aVar2 == null) {
            return null;
        }
        return new ul3.b(2, i16, i17, aVar2.f222088b, kVar.d(i16, i17, gVar, aVar2.f222087a));
    }
}
