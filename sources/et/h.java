package et;

import bv4.n0;
import com.tencent.mm.storage.i8;
import hs.a0;
import sn0.f0;
import sn0.g0;
import xn4.w;

/* loaded from: classes7.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.m implements di5.l {
    public h(Object obj) {
        super(1, obj, k.class, "processState", "processState(Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rs.e p06 = (rs.e) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ((k) this.receiver).getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof rs.a)) {
            rs.a aVar = (rs.a) dVar;
            rs.f fVar = aVar.f348867b;
            kotlin.jvm.internal.o.g(fVar, "<set-?>");
            p06.f348875e = fVar;
            w wVar = aVar.f348868c;
            p06.f348876f = wVar;
            fVar.f348878e = wVar;
            f0 f0Var = g0.U0;
            rs.f fVar2 = aVar.f348867b;
            i8 i8VarK = f0Var.k(fVar2.t(), fVar2.p());
            if (i8VarK != null) {
                p06.f348875e.f348877d = ((ww.h) ((a0) n0.c(a0.class))).Na(i8VarK);
            }
        }
        return oh5.f0.f319900a;
    }
}
