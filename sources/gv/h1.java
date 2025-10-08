package gv;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import yt.p2;

/* loaded from: classes8.dex */
public final class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f256276d;

    /* renamed from: e */
    public final /* synthetic */ fv.s f256277e;

    public h1(i1 i1Var, fv.s sVar) {
        this.f256276d = i1Var;
        this.f256277e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p2 p2Var = (p2) bv4.n0.c(p2.class);
        i1 i1Var = this.f256276d;
        List<bu0.l> listAa = ((av.b) p2Var).aa(i1Var.Ia());
        String strHb = i1Var.hb();
        StringBuilder sb6 = new StringBuilder("initFrameSet size:");
        LinkedList linkedList = (LinkedList) listAa;
        sb6.append(linkedList.size());
        sb6.append(", with strategy ");
        fv.s sVar = this.f256277e;
        sb6.append(sVar);
        m2.j(strHb, sb6.toString(), null);
        if (linkedList.size() > 0) {
            int iOrdinal = sVar.ordinal();
            if (iOrdinal == 0) {
                i1.aa(i1Var, 3, ((bu0.l) linkedList.get(0)).f17882b, ((bu0.l) linkedList.get(0)).f17883c);
            } else {
                if (iOrdinal != 1) {
                    return;
                }
                for (bu0.l lVar : listAa) {
                    i1.aa(i1Var, 3, lVar.f17882b, lVar.f17883c);
                }
            }
        }
    }
}
