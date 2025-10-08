package ft0;

import a1.f1;
import a1.h0;
import a1.q0;
import j1.p4;
import j1.r4;
import j1.u2;
import java.util.Iterator;
import ph5.n0;
import vk5.d0;
import vk5.j0;

/* loaded from: classes12.dex */
public final class c extends r {

    /* renamed from: a */
    public final f1 f233315a;

    /* renamed from: b */
    public final di5.p f233316b;

    /* renamed from: c */
    public final u2 f233317c;

    public c(f1 lazyListState, di5.p snapOffsetForItem, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 4) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(lazyListState, "lazyListState");
        kotlin.jvm.internal.o.g(snapOffsetForItem, "snapOffsetForItem");
        this.f233315a = lazyListState;
        this.f233316b = snapOffsetForItem;
        this.f233317c = r4.c(Integer.valueOf(i16), null, 2, null);
    }

    @Override // ft0.r
    public boolean a() {
        f1 f1Var = this.f233315a;
        a1.n nVar = (a1.n) n0.i0(f1Var.f().b());
        if (nVar != null) {
            q0 q0Var = (q0) nVar;
            if (q0Var.f296b < f1Var.f().a() - 1 || q0Var.f295a + q0Var.f298d > e()) {
                return true;
            }
        }
        return false;
    }

    @Override // ft0.r
    public boolean b() {
        a1.n nVar = (a1.n) n0.X(this.f233315a.f().b());
        if (nVar == null) {
            return false;
        }
        q0 q0Var = (q0) nVar;
        return q0Var.f296b > 0 || q0Var.f295a < 0;
    }

    @Override // ft0.r
    public int c(int i16) {
        Object objInvoke;
        int iB;
        int iIntValue;
        j0 j0Var = (j0) d0.n(n0.H(this.f233315a.f().b()), b.f233314d);
        Iterator it = j0Var.f384141a.iterator();
        while (true) {
            if (!it.hasNext()) {
                objInvoke = null;
                break;
            }
            objInvoke = j0Var.f384142b.invoke(it.next());
            if (((s) objInvoke).a() == i16) {
                break;
            }
        }
        s sVar = (s) objInvoke;
        di5.p pVar = this.f233316b;
        if (sVar != null) {
            iB = ((q0) ((d) sVar).f233318a).f295a;
            iIntValue = ((Number) pVar.invoke(this, sVar)).intValue();
        } else {
            s sVarD = d();
            if (sVarD == null) {
                return 0;
            }
            iB = fi5.d.b((i16 - sVarD.a()) * f()) + ((q0) ((d) sVarD).f233318a).f295a;
            iIntValue = ((Number) pVar.invoke(this, sVarD)).intValue();
        }
        return iB - iIntValue;
    }

    @Override // ft0.r
    public s d() {
        j0 j0Var = (j0) d0.n(n0.H(this.f233315a.f().b()), b.f233314d);
        Iterator it = j0Var.f384141a.iterator();
        Object obj = null;
        while (it.hasNext()) {
            Object objInvoke = j0Var.f384142b.invoke(it.next());
            s sVar = (s) objInvoke;
            if (((q0) ((d) sVar).f233318a).f295a <= ((Number) this.f233316b.invoke(this, sVar)).intValue()) {
                obj = objInvoke;
            }
        }
        return (s) obj;
    }

    @Override // ft0.r
    public int e() {
        return this.f233315a.f().f() - ((Number) ((p4) this.f233317c).getValue()).intValue();
    }

    public final float f() {
        Object next;
        f1 f1Var = this.f233315a;
        h0 h0VarF = f1Var.f();
        if (h0VarF.b().isEmpty()) {
            return -1.0f;
        }
        Iterator it = h0VarF.b().iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i16 = ((q0) ((a1.n) next)).f295a;
                do {
                    Object next3 = it.next();
                    int i17 = ((q0) ((a1.n) next3)).f295a;
                    if (i16 > i17) {
                        next = next3;
                        i16 = i17;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        a1.n nVar = (a1.n) next;
        if (nVar == null) {
            return -1.0f;
        }
        Iterator it5 = h0VarF.b().iterator();
        if (it5.hasNext()) {
            next2 = it5.next();
            if (it5.hasNext()) {
                a1.n nVar2 = (a1.n) next2;
                int i18 = ((q0) nVar2).f295a + ((q0) nVar2).f298d;
                do {
                    Object next4 = it5.next();
                    a1.n nVar3 = (a1.n) next4;
                    int i19 = ((q0) nVar3).f295a + ((q0) nVar3).f298d;
                    if (i18 < i19) {
                        next2 = next4;
                        i18 = i19;
                    }
                } while (it5.hasNext());
            }
        }
        a1.n nVar4 = (a1.n) next2;
        if (nVar4 == null) {
            return -1.0f;
        }
        q0 q0Var = (q0) nVar;
        q0 q0Var2 = (q0) nVar4;
        int i26 = q0Var.f295a;
        int i27 = q0Var2.f295a;
        if (Math.max(i26 + q0Var.f298d, i27 + q0Var2.f298d) - Math.min(i26, i27) == 0) {
            return -1.0f;
        }
        h0 h0VarF2 = f1Var.f();
        int i28 = 0;
        if (h0VarF2.b().size() >= 2) {
            q0 q0Var3 = (q0) ((a1.n) h0VarF2.b().get(0));
            i28 = ((q0) ((a1.n) h0VarF2.b().get(1))).f295a - (q0Var3.f298d + q0Var3.f295a);
        }
        return (r2 + i28) / h0VarF.b().size();
    }
}
