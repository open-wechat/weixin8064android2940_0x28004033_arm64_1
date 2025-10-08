package gb2;

import md2.k4;
import oe2.o1;
import oe2.p1;
import oe2.s0;
import wq4.iz3;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xd2.p f237114d;

    /* renamed from: e */
    public final /* synthetic */ s f237115e;

    public q(xd2.p pVar, s sVar) {
        this.f237114d = pVar;
        this.f237115e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xd2.p pVar = this.f237114d;
        String str = pVar.f422733o;
        p1 p1Var = p1.f319052a;
        s sVar = this.f237115e;
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                sVar.getFinderLiveVideoLinkCoverBg().setVisibility(0);
                p1Var.e().c(new s0(str), sVar.getFinderLiveVideoLinkCoverBg(), p1Var.h(o1.f319039u));
                return;
            }
        }
        iz3 iz3Var = pVar.f422739u;
        if (iz3Var != null) {
            k4 k4Var = k4.f304092a;
            if (!k4Var.l2(iz3Var)) {
                iz3Var = null;
            }
            if (iz3Var != null) {
                sVar.getFinderLiveVideoLinkCoverBg().setVisibility(0);
                String strF1 = k4Var.f1(iz3Var);
                String str2 = strF1.length() > 0 ? strF1 : null;
                if (str2 != null) {
                    p1Var.e().c(new s0(str2), sVar.getFinderLiveVideoLinkCoverBg(), p1Var.h(o1.f319039u));
                }
            }
        }
    }
}
