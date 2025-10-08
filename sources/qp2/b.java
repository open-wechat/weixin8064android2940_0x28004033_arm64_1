package qp2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.al2;
import wq4.c51;
import wq4.d51;
import wq4.hm2;

/* loaded from: classes2.dex */
public final class b extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String topic, int i16, Long l16, com.tencent.mm.protobuf.g gVar, hm2 hm2Var, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(topic, "topic");
        c51 c51Var = new c51();
        c51Var.set(3, Integer.valueOf(i16));
        c51Var.set(4, topic);
        c51Var.set(2, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(10, hm2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        k(lVar.a());
        m2.j("Finder.CgiFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word init: " + topic + ", " + l16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        d51 resp = (d51) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.CgiFinderGetTopicFeed", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
