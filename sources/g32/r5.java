package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.al2;
import wq4.c51;
import wq4.d51;
import wq4.hm2;
import wq4.ni2;
import wq4.pa6;
import wq4.rq0;
import wq4.sr2;
import wq4.vb5;
import wq4.vr2;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class r5 extends qp2.w {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235673g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235674h;

    /* renamed from: i */
    public final String f235675i;

    /* renamed from: m */
    public int f235676m;

    /* renamed from: n */
    public final String f235677n;

    /* renamed from: o */
    public final int f235678o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String topic, long j16, com.tencent.mm.protobuf.g gVar, Long l16, int i16, com.tencent.mm.protobuf.g gVar2, al2 al2Var, String str, ws3 ws3Var, int i17, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        String str2 = (i17 & 128) != 0 ? null : str;
        ws3 ws3Var2 = (i17 & 256) != 0 ? null : ws3Var;
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, Integer.valueOf(i16));
        c51Var.set(4, topic);
        c51Var.set(13, Long.valueOf(j16));
        c51Var.set(2, gVar2);
        c51Var.set(14, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(18, 1);
        c51Var.set(19, al2Var != null ? al2Var.getString(18) : null);
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(12, i4Var.m());
        Q(c51Var, str2);
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var2);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word init: " + topic + ", " + i16 + ", " + j16 + ", " + l16, null);
        this.f235678o = i16;
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, this.f235673g, bArr);
        String str2 = this.f235675i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "pullType " + this.f235676m + " selectedTag" + this.f235677n + ' ' + j42.i0.j(T()), null);
            com.tencent.mm.protobuf.f fVar = this.f235673g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
            d51 d51Var = (d51) fVar;
            zi2.a aVar = zi2.a.f445003a;
            ni2 ni2Var = (ni2) d51Var.getCustom(9);
            LinkedList list = d51Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            aVar.b(ni2Var, list, 817);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235674h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        al2 al2Var = this.f338769d;
        if (al2Var != null) {
            for (FinderObject finderObject : T()) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).se(finderObject, al2Var.getInteger(5), null);
            }
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        LinkedList linkedListT = T();
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListT, 10));
        Iterator it = linkedListT.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListRequest");
        rq0 rq0Var = (rq0) ((c51) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final void Q(c51 c51Var, String str) {
        if (str != null) {
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            c51Var.set(17, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        }
    }

    public final sr2 R() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
        vr2 vr2Var = (vr2) ((d51) fVar).getCustom(5);
        if (vr2Var != null) {
            return (sr2) vr2Var.getCustom(12);
        }
        return null;
    }

    public final int S() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
        return ((d51) fVar).getInteger(3);
    }

    public final LinkedList T() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
        LinkedList list = ((d51) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        return list;
    }

    public final int U() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListRequest");
        return ((c51) fVar).getInteger(3);
    }

    public final int V() {
        com.tencent.mm.protobuf.f fVar = this.f235673g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListRequest");
        return ((c51) fVar).getInteger(16);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        al2 al2Var = this.f338769d;
        f3Var.f230319m.put(al2Var != null ? al2Var.getInteger(5) : 0, Long.valueOf(kc.c()));
        this.f235674h = u0Var;
        return dispatch(sVar, this.f235673g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 817;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String topic, long j16, com.tencent.mm.protobuf.g gVar, Long l16, com.tencent.mm.protobuf.g gVar2, hm2 hm2Var, al2 al2Var, String str, ws3 ws3Var, int i16, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        String str2 = (i16 & 128) != 0 ? null : str;
        ws3 ws3Var2 = (i16 & 256) != 0 ? null : ws3Var;
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, 5);
        c51Var.set(4, topic);
        c51Var.set(13, Long.valueOf(j16));
        c51Var.set(2, gVar2);
        c51Var.set(14, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(10, hm2Var);
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(19, al2Var != null ? al2Var.getString(18) : null);
        c51Var.set(18, 1);
        c51Var.set(12, i4Var.m());
        Q(c51Var, str2);
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var2);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word init: " + topic + ", " + l16, null);
        this.f235678o = this.f235678o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String topic, long j16, Long l16, int i16, com.tencent.mm.protobuf.g gVar, al2 al2Var, String str, String str2, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3, ws3 ws3Var, int i17, kotlin.jvm.internal.i iVar) {
        String string;
        int i18;
        int integer;
        super(al2Var);
        String str3 = (i17 & 64) != 0 ? null : str;
        String str4 = (i17 & 128) != 0 ? null : str2;
        com.tencent.mm.protobuf.g gVar4 = (i17 & 256) != 0 ? null : gVar2;
        com.tencent.mm.protobuf.g gVar5 = (i17 & 512) != 0 ? null : gVar3;
        ws3 ws3Var2 = (i17 & 1024) != 0 ? null : ws3Var;
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, Integer.valueOf(i16));
        c51Var.set(4, topic);
        c51Var.set(13, Long.valueOf(j16));
        c51Var.set(2, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        if (str4 == null) {
            string = al2Var != null ? al2Var.getString(18) : null;
        } else {
            string = str4;
        }
        c51Var.set(19, string);
        c51Var.set(18, 1);
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(12, i4Var.m());
        c51Var.set(21, gVar4);
        c51Var.set(14, gVar5);
        Q(c51Var, str3);
        rq0 rq0Var = (rq0) c51Var.getCustom(1);
        if (al2Var != null) {
            i18 = 7;
            integer = al2Var.getInteger(7);
        } else {
            i18 = 7;
            integer = 0;
        }
        i4Var.h(rq0Var, ph5.b0.c(new oh5.l(Integer.valueOf(integer), Long.valueOf(c51Var.getLong(i18)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var2);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word init: " + topic + ", " + l16 + " finderUsername=" + str4, null);
        this.f235678o = i16;
    }

    public r5(int i16, long j16, Long l16, String str, int i17, com.tencent.mm.protobuf.g gVar, al2 al2Var, String str2, ws3 ws3Var) {
        super(al2Var);
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, Integer.valueOf(i16));
        c51Var.set(13, Long.valueOf(j16));
        c51Var.set(4, String.valueOf(j16));
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        if (!x8.K0(str)) {
            c51Var.set(11, 4);
        }
        c51Var.set(15, str == null ? "" : str);
        c51Var.set(2, gVar);
        c51Var.set(16, Integer.valueOf(i17));
        c51Var.set(19, al2Var != null ? al2Var.getString(18) : null);
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(18, 1);
        c51Var.set(12, i4Var.m());
        Q(c51Var, str2);
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get eventTopic init eventTopicId:" + j16 + ", " + l16 + " encryptedTopicId:" + str + " innerTabType:" + i17 + " pullType:" + this.f235676m, null);
        this.f235678o = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String topic, Long l16, com.tencent.mm.protobuf.g gVar, hm2 hm2Var, al2 al2Var, int i16, String str, int i17, ws3 ws3Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, 1);
        c51Var.set(4, topic);
        c51Var.set(2, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(18, 1);
        c51Var.set(10, hm2Var);
        c51Var.set(16, Integer.valueOf(i16));
        c51Var.set(19, al2Var != null ? al2Var.getString(18) : null);
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(20, Integer.valueOf(i17));
        c51Var.set(12, i4Var.m());
        Q(c51Var, str);
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word init: " + topic + ", " + l16, null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetTopicFeed", "NetSceneFinderGetTopicFeed get word req: " + c51Var.toJSON(), null);
        }
        this.f235678o = this.f235678o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String poiClassifyId, float f16, float f17, Long l16, com.tencent.mm.protobuf.g gVar, int i16, vb5 vb5Var, hm2 hm2Var, al2 al2Var, String str, ws3 ws3Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(poiClassifyId, "poiClassifyId");
        this.f235675i = "Finder.NetSceneFinderGetTopicFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 817;
        c51 c51Var = new c51();
        c51Var.set(3, 2);
        c51Var.set(4, poiClassifyId);
        c51Var.set(5, Float.valueOf(f16));
        c51Var.set(6, Float.valueOf(f17));
        c51Var.set(2, gVar);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(10, hm2Var);
        c51Var.set(11, 1);
        if (hm2Var != null) {
            c51Var.set(11, 2);
        }
        c51Var.set(19, al2Var != null ? al2Var.getString(18) : null);
        c51Var.set(18, 1);
        c51Var.set(8, Integer.valueOf(i16));
        Q(c51Var, str);
        if (vb5Var != null) {
            pa6 pa6Var = new pa6();
            LinkedList linkedList = new LinkedList();
            LinkedList list = vb5Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getTopic_list(...)");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(Long.valueOf(((vr2) it.next()).getLong(1)));
            }
            pa6Var.set(0, linkedList);
            c51Var.set(9, pa6Var);
            this.f235677n = ((vr2) vb5Var.getList(0).get(0)).getString(0);
        }
        i4 i4Var = i4.f235504a;
        c51Var.set(12, i4Var.m());
        c51Var.set(1, i4Var.b(817, al2Var));
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var);
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        this.f235673g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j(this.f235675i, "NetSceneFinderGetTopicFeed get poi init: " + poiClassifyId + ' ' + l16, null);
        this.f235678o = this.f235678o;
    }
}
