package aj2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import nt0.kc;
import rd5.t0;
import rg0.j1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f3998a = oh5.h.a(f.f3986d);

    public static final void a(l lVar, LinkedList linkedList, int i16, int i17) {
        lVar.getClass();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_SEARCH_PREFETCH_TIME_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 0L);
        long jA = kc.a();
        m2.j("FinderSearchRelPreLoader", "last " + jT + " interval 2000 cur " + jA + " objectSize " + linkedList.size(), null);
        long j16 = jT + ((long) 2000);
        if (j16 > jA) {
            ((t0) t0.f344539d).k(new h(lVar, linkedList, i16, i17), j16 - jA, "FinderSearchRelPreLoader");
        } else {
            m2.j("FinderSearchRelPreLoader", "doTask %d", Long.valueOf(jA));
            j1.u().d().x(y2Var, Long.valueOf(jA));
            al2 al2Var = new al2();
            al2Var.set(5, Integer.valueOf(i16));
            new qp2.a(linkedList, al2Var, i17).j().H(new j(i16));
        }
    }
}
