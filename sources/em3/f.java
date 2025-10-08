package em3;

import cm3.i;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.f0;
import tl3.i0;
import vh5.l;
import yq4.n0;

/* loaded from: classes9.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f222105d;

    /* renamed from: e, reason: collision with root package name */
    public int f222106e;

    public f(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new f((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i iVarD;
        n0 n0Var;
        yq4.f0 f0Var;
        yq4.g gVar;
        yq4.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f222106e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String strS = w1.s();
            o.f(strS, "getUsernameFromUserInfo(...)");
            if (i0.d(strS) != null) {
                String strS2 = w1.s();
                o.f(strS2, "getUsernameFromUserInfo(...)");
                iVarD = i0.d(strS2);
                if (iVarD == null) {
                    return null;
                }
                n0 n0Var2 = iVarD.f25281f;
                Integer num = n0Var2 != null ? new Integer(n0Var2.f438784d) : null;
                if (num != null && num.intValue() == 2) {
                    n0 n0Var3 = iVarD.f25281f;
                    if (n0Var3 == null || (gVar = n0Var3.f438786f) == null || (fVar = gVar.f438729d) == null) {
                        return null;
                    }
                    long j16 = fVar.f438718d;
                    String str = fVar.f438719e;
                    if (str == null) {
                        return null;
                    }
                    this.f222105d = iVarD;
                    this.f222106e = 1;
                    obj = h.a(j16, str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else if (num != null && num.intValue() == 1 && (n0Var = iVarD.f25281f) != null && (f0Var = n0Var.f438785e) != null && f0Var.f438720d != null) {
                    return new ul3.b(1, (int) iVarD.f25277b, (int) iVarD.f25278c, false, iVarD);
                }
            }
            return null;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i iVar = (i) this.f222105d;
        ResultKt.throwOnFailure(obj);
        iVarD = iVar;
        a aVar2 = (a) obj;
        if (aVar2 == null) {
            return null;
        }
        iVarD.f25279d = aVar2.f222087a;
        boolean z16 = aVar2.f222088b;
        if (z16) {
            return null;
        }
        return new ul3.b(2, (int) iVarD.f25277b, (int) iVarD.f25278c, z16, iVarD);
    }
}
