package g32;

import java.util.LinkedList;
import wq4.kd;
import wq4.oh5;
import wq4.tz0;
import wq4.uz0;

/* loaded from: classes.dex */
public final class j0 extends qp2.j {

    /* renamed from: t */
    public final String f235517t;

    public j0(int i16, com.tencent.mm.protobuf.g gVar) {
        super(null, null, 3, null);
        this.f235517t = "Finder.CgiFinderGetCollectionWatchingList";
        tz0 tz0Var = new tz0();
        tz0Var.set(1, i4.f235504a.b(12120, this.f338750n));
        tz0Var.set(2, Integer.valueOf(i16));
        tz0Var.set(3, gVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tz0Var;
        uz0 uz0Var = new uz0();
        uz0Var.set(0, new kd());
        kd kdVar = (kd) uz0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = uz0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcollectionwatchinglist";
        lVar.f66577d = 12120;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        uz0 resp = (uz0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" size ");
        LinkedList list = resp.getList(1);
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235517t, sb6.toString(), null);
    }
}
