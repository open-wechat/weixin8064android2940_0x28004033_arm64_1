package y1;

import q2.c1;
import q2.r1;

/* loaded from: classes12.dex */
public abstract class k0 {
    public static final void a(p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal == 3) {
            pVar.a(j0.Inactive);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            pVar.a(j0.ActiveParent);
        }
    }

    public static final boolean b(p pVar) {
        p pVar2 = pVar.f428675g;
        if (pVar2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!c(pVar2, false)) {
            return false;
        }
        pVar.f428675g = null;
        return true;
    }

    public static final boolean c(p pVar, boolean z16) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        int iOrdinal = pVar.f428674f.ordinal();
        j0 j0Var = j0.Inactive;
        if (iOrdinal == 0) {
            pVar.a(j0Var);
        } else {
            if (iOrdinal == 1) {
                if (b(pVar)) {
                    pVar.a(j0Var);
                }
                return false;
            }
            if (iOrdinal == 2) {
                if (!z16) {
                    return z16;
                }
                pVar.a(j0Var);
                return z16;
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    if (b(pVar)) {
                        pVar.a(j0.Deactivated);
                    }
                    return false;
                }
                if (iOrdinal != 5) {
                    throw new oh5.j();
                }
            }
        }
        return true;
    }

    public static final void d(p pVar) {
        q2.w wVar;
        r1 r1Var;
        k focusManager;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        int iOrdinal = pVar.f428674f.ordinal();
        j0 j0Var = j0.Deactivated;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                pVar.a(j0.DeactivatedParent);
                return;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 5) {
                    return;
                }
                pVar.a(j0Var);
                return;
            }
        }
        c1 c1Var = pVar.f428682q;
        if (c1Var != null && (wVar = c1Var.f332354h) != null && (r1Var = wVar.f332488m) != null && (focusManager = r1Var.getFocusManager()) != null) {
            ((m) focusManager).a(true);
        }
        pVar.a(j0Var);
    }

    public static final void e(p pVar) {
        j0 j0Var;
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            j0Var = j0.Active;
        } else if (iOrdinal == 2) {
            j0Var = j0.Captured;
        } else {
            if (iOrdinal == 3 || iOrdinal == 4) {
                throw new IllegalStateException("Granting focus to a deactivated node.".toString());
            }
            if (iOrdinal != 5) {
                throw new oh5.j();
            }
            j0Var = j0.Active;
        }
        pVar.a(j0Var);
    }

    public static final void f(p pVar) {
        q2.w wVar;
        kotlin.jvm.internal.o.g(pVar, "<this>");
        c1 c1Var = pVar.f428682q;
        if (((c1Var == null || (wVar = c1Var.f332354h) == null) ? null : wVar.f332488m) == null) {
            pVar.f428683r = true;
            return;
        }
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (b(pVar)) {
                    e(pVar);
                    return;
                }
                return;
            } else if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                if (iOrdinal != 5) {
                    return;
                }
                p pVar2 = pVar.f428672d;
                if (pVar2 != null) {
                    g(pVar2, pVar);
                    return;
                } else {
                    if (h(pVar)) {
                        e(pVar);
                        return;
                    }
                    return;
                }
            }
        }
        i iVar = pVar.f428676h;
        if (iVar != null) {
            iVar.c();
        }
    }

    public static final boolean g(p pVar, p pVar2) {
        if (!pVar.f428673e.f(pVar2)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = pVar.f428674f.ordinal();
        if (iOrdinal == 0) {
            pVar.a(j0.ActiveParent);
            pVar.f428675g = pVar2;
            e(pVar2);
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    a(pVar);
                    boolean zG = g(pVar, pVar2);
                    d(pVar);
                    return zG;
                }
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        throw new oh5.j();
                    }
                    p pVar3 = pVar.f428672d;
                    if (pVar3 == null && h(pVar)) {
                        pVar.a(j0.Active);
                        return g(pVar, pVar2);
                    }
                    if (pVar3 != null && g(pVar3, pVar)) {
                        return g(pVar, pVar2);
                    }
                } else {
                    if (pVar.f428675g == null) {
                        pVar.f428675g = pVar2;
                        e(pVar2);
                        return true;
                    }
                    if (b(pVar)) {
                        pVar.f428675g = pVar2;
                        e(pVar2);
                        return true;
                    }
                }
            }
        } else if (b(pVar)) {
            pVar.f428675g = pVar2;
            e(pVar2);
            return true;
        }
        return false;
    }

    public static final boolean h(p pVar) {
        q2.w wVar;
        r1 r1Var;
        c1 c1Var = pVar.f428682q;
        if (c1Var == null || (wVar = c1Var.f332354h) == null || (r1Var = wVar.f332488m) == null) {
            throw new IllegalStateException("Owner not initialized.".toString());
        }
        return r1Var.requestFocus();
    }
}
