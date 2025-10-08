package cm3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import tl3.o;
import yq4.a0;
import yq4.e0;
import yq4.l0;
import yq4.n0;

/* loaded from: classes9.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f25302d;

    /* renamed from: e, reason: collision with root package name */
    public int f25303e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f25304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f25304f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f25304f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objA;
        long j16;
        Object objG;
        a0 a0Var;
        n0 n0Var;
        em3.a aVar;
        FinderObject finderObject;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f25303e;
        k kVar = l.E;
        l0 l0Var = this.f25304f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (l0Var.f438770d == 1) {
                e0 e0Var = l0Var.f438773g;
                if (e0Var == null) {
                    return null;
                }
                int i17 = e0Var.f438716d;
                this.f25303e = 1;
                objG = kotlinx.coroutines.l.g(p1.f293216c, new o(i17, null), this);
                if (objG == aVar2) {
                    return aVar2;
                }
                a0Var = (a0) objG;
                if (a0Var != null) {
                    return k.h(kVar, l0Var.f438771e, l0Var.f438772f, n0Var, null, 8, null);
                }
            } else {
                yq4.f fVar = l0Var.f438774h;
                if (fVar != null) {
                    long j17 = fVar.f438718d;
                    if (fVar != null && (str = fVar.f438719e) != null) {
                        this.f25302d = j17;
                        this.f25303e = 2;
                        objA = em3.h.a(j17, str, this);
                        if (objA == aVar2) {
                            return aVar2;
                        }
                        j16 = j17;
                        aVar = (em3.a) objA;
                        if (aVar != null) {
                            return k.c(kVar, l0Var.f438771e, l0Var.f438772f, finderObject, j16, null, null, false, 112, null);
                        }
                    }
                }
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            objG = obj;
            a0Var = (a0) objG;
            if (a0Var != null && (n0Var = a0Var.f438692d) != null) {
                return k.h(kVar, l0Var.f438771e, l0Var.f438772f, n0Var, null, 8, null);
            }
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j18 = this.f25302d;
            ResultKt.throwOnFailure(obj);
            j16 = j18;
            objA = obj;
            aVar = (em3.a) objA;
            if (aVar != null && (finderObject = aVar.f222087a) != null) {
                return k.c(kVar, l0Var.f438771e, l0Var.f438772f, finderObject, j16, null, null, false, 112, null);
            }
        }
        return null;
    }
}
