package ff3;

import bf3.l;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;
import ji5.p;
import kotlin.jvm.internal.o;
import nt0.kc;
import we3.n;
import wq4.d05;
import wq4.ok;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d05 f228701d;

    public e(d05 d05Var) {
        this.f228701d = d05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d05 d05Var = this.f228701d;
        long jMax = Math.max(d05Var.f396946e, kc.c() + 240000) + (p.i(new ji5.k(0, 30), hi5.e.f262034d) * 1000);
        jf3.f fVarKa = ((n) n0.c(n.class)).Ka();
        LinkedList<ok> biz_resps = d05Var.f396945d;
        o.f(biz_resps, "biz_resps");
        long jMin = Math.min(jMax, kc.c() + 3600000);
        r4 r4Var = fVarKa.f279651f;
        if (r4Var != null) {
            r4Var.y(fVarKa.f279652g, jMin);
            for (ok okVar : biz_resps) {
                StringBuilder sb6 = new StringBuilder();
                String str = fVarKa.f279653h;
                sb6.append(str);
                sb6.append(okVar.f406605d);
                r4Var.R(sb6.toString());
                String str2 = str + okVar.f406605d;
                com.tencent.mm.protobuf.g gVar = okVar.f406606e;
                r4Var.D(str2, gVar != null ? gVar.g() : null);
                r4Var.y(fVarKa.f279654i + okVar.f406605d, okVar.f406607f);
                r4Var.y(fVarKa.f279655m + okVar.f406605d, 0L);
            }
        }
        CdnLogic.setDownloadQuota(((n) n0.c(n.class)).Ka().I3(1), Math.min(jMax - kc.c(), 3600000L));
        o.f(biz_resps, "biz_resps");
        Iterator it = biz_resps.iterator();
        while (it.hasNext()) {
            if (((ok) it.next()).f406605d == 1) {
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                nVar.B.h(true);
            }
        }
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        l lVar = nVar2.f391484u;
        long jMin2 = Math.min(jMax - kc.c(), 3600000L);
        bf3.k kVar = lVar.f15070b;
        if (kVar != null) {
            kVar.sendEmptyMessageDelayed(2, jMin2);
        }
        m2.j("MicroMsg.PreDownloadCheckPLC", "pre download check end, get c2c quota:" + ((n) n0.c(n.class)).Ka().I3(1), null);
    }
}
