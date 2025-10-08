package kk5;

import java.util.HashSet;

/* loaded from: classes14.dex */
public abstract class d0 {
    public static final nk5.i a(w2 w2Var, nk5.i iVar, HashSet hashSet) {
        nk5.i iVarA;
        nk5.i iVarL;
        nk5.m mVarP = w2Var.P(iVar);
        if (!hashSet.add(mVarP)) {
            return null;
        }
        nk5.n nVarN0 = w2Var.n0(mVarP);
        if (nVarN0 != null) {
            nk5.i iVarS = w2Var.S(nVarN0);
            iVarA = a(w2Var, iVarS, hashSet);
            if (iVarA == null) {
                return null;
            }
            boolean z16 = w2Var.T(w2Var.P(iVarS)) || ((iVarS instanceof nk5.j) && w2Var.j0((nk5.j) iVarS));
            if ((iVarA instanceof nk5.j) && w2Var.j0((nk5.j) iVarA) && w2Var.E(iVar) && z16) {
                iVarL = w2Var.L(iVarS);
            } else if (!w2Var.E(iVarA) && w2Var.N(iVar)) {
                iVarL = w2Var.L(iVarA);
            }
            return iVarL;
        }
        if (!w2Var.T(mVarP)) {
            return iVar;
        }
        nk5.i iVarN = w2Var.n(iVar);
        if (iVarN == null || (iVarA = a(w2Var, iVarN, hashSet)) == null) {
            return null;
        }
        if (w2Var.E(iVar)) {
            return w2Var.E(iVarA) ? iVar : ((iVarA instanceof nk5.j) && w2Var.j0((nk5.j) iVarA)) ? iVar : w2Var.L(iVarA);
        }
        return iVarA;
    }
}
