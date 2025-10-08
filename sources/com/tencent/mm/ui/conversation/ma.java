package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class ma implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ na f194969d;

    public ma(na naVar) {
        this.f194969d = naVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        na naVar = this.f194969d;
        if (naVar.f195010d) {
            return;
        }
        int lastVisiblePosition = naVar.f195007a.getLastVisiblePosition();
        int firstVisiblePosition = naVar.f195007a.getFirstVisiblePosition();
        int i16 = lastVisiblePosition - firstVisiblePosition;
        if (firstVisiblePosition == naVar.f195013g) {
            return;
        }
        naVar.f195013g = firstVisiblePosition;
        int i17 = lastVisiblePosition + 1;
        for (int i18 = i17; i18 < naVar.f195008b.getCount() && i18 < (i16 * 1) + lastVisiblePosition; i18++) {
            try {
                naVar.f195008b.Q(i18);
            } catch (RuntimeException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreLoadHelper", e16, "Failed to preload MainUI avatars", new Object[0]);
                return;
            }
        }
        for (int i19 = firstVisiblePosition - 1; i19 >= 0 && i19 > firstVisiblePosition - (i16 * 1); i19--) {
            naVar.f195008b.Q(i19);
        }
        if (naVar.f195014h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreLoadHelper", "start preload conversation item", null);
            while (i17 < naVar.f195008b.getCount() && i17 < (i16 * 10) + lastVisiblePosition && !naVar.f195010d) {
                r3 r3Var = naVar.f195008b;
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) r3Var.getItem(i17);
                if (p3Var == null) {
                    r3Var.getClass();
                } else {
                    a4 a4VarA = r3Var.A(p3Var);
                    if (a4VarA.f194519d == null) {
                        a4VarA.f194519d = r3Var.N(p3Var, a4VarA, (int) r3Var.C, a4VarA.f194528m);
                        r3Var.D(p3Var, a4VarA);
                    }
                    if (a4VarA.f194518c == null) {
                        a4VarA.f194518c = r3Var.H(p3Var);
                    }
                    r3Var.f195175y.put(p3Var.l1(), a4VarA);
                }
                i17++;
            }
        }
    }
}
