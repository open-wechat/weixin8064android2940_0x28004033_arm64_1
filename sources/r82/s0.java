package r82;

import kotlin.coroutines.Continuation;
import wq4.pz3;

/* loaded from: classes3.dex */
public final class s0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ o2 f343304d;

    public s0(o2 o2Var) {
        this.f343304d = o2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Boolean boolValueOf;
        ae2.a aVar = (ae2.a) obj;
        if (aVar != null) {
            o2 o2Var = this.f343304d;
            o2Var.getClass();
            StringBuilder sb6 = new StringBuilder("checkAnchorOptionState: ");
            boolean z16 = aVar.f2580a;
            sb6.append(z16);
            sb6.append(" isPause: ");
            ae2.i iVar = o2Var.e4().f2613n;
            if (iVar != null) {
                pz3 pz3Var = iVar.f2629c;
                boolValueOf = Boolean.valueOf(pz3Var != null && pz3Var.f407825o);
            } else {
                boolValueOf = null;
            }
            sb6.append(boolValueOf);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
            ae2.i iVar2 = o2Var.e4().f2613n;
            if (iVar2 != null) {
                pz3 pz3Var2 = iVar2.f2629c;
                if (z16) {
                    if (!(pz3Var2 != null && pz3Var2.f407825o)) {
                        ah0.v.V(new s(iVar2, o2Var));
                    }
                } else {
                    if (pz3Var2 != null && pz3Var2.f407825o) {
                        ah0.v.V(new t(iVar2, o2Var));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
