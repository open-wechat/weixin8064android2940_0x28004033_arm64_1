package va3;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.bz;
import gf5.cz;
import java.util.LinkedList;
import ph5.n0;
import vj.v9;

/* loaded from: classes2.dex */
public final class c0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f380616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f380617e;

    public c0(g0 g0Var, di5.l lVar) {
        this.f380616d = g0Var;
        this.f380617e = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        com.tencent.mm.modelbase.n nVar = rr5.f66621b;
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        g0 g0Var = this.f380616d;
        m2.j(g0Var.m(), "getMMListenItem callback " + i16 + ", " + i17, null);
        g0Var.f380631n = false;
        if (i16 == 0 && i17 == 0) {
            try {
                if (!(nVar.f66604a instanceof v9)) {
                    return 0;
                }
                cz czVar = new cz();
                com.tencent.mm.protobuf.f fVar = nVar.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.api.ResponseProtoBufDelegate");
                cz from = czVar.parseFrom(((v9) fVar).f383318d);
                if (from.f239102d.isEmpty()) {
                    return 0;
                }
                LinkedList linkedList = from.f239102d;
                kotlin.jvm.internal.o.f(linkedList, "getItems(...)");
                bz bzVar = (bz) n0.V(linkedList);
                if (g0Var.f380640w && bzVar != null) {
                    this.f380617e.invoke(bzVar.f238716i[3] ? bzVar.f238712e : "");
                }
            } catch (Exception e16) {
                m2.e(g0Var.m(), "callback ex " + e16.getMessage(), null);
            }
        }
        return 0;
    }
}
