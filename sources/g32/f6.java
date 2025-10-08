package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import pp2.l8;
import wq4.al2;
import wq4.kw5;
import wq4.rq0;
import wq4.yg2;
import wq4.zg2;

/* loaded from: classes2.dex */
public final class f6 extends qp2.w {

    /* renamed from: g */
    public final int f235456g;

    /* renamed from: h */
    public final long f235457h;

    /* renamed from: i */
    public final String f235458i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f235459m;

    /* renamed from: n */
    public com.tencent.mm.modelbase.u0 f235460n;

    /* renamed from: o */
    public int f235461o;

    public /* synthetic */ f6(kw5 kw5Var, l8 l8Var, com.tencent.mm.protobuf.g gVar, Integer num, al2 al2Var, int i16, int i17, long j16, String str, int i18, kotlin.jvm.internal.i iVar) {
        this(kw5Var, l8Var, gVar, (i18 & 8) != 0 ? null : num, (i18 & 16) != 0 ? null : al2Var, (i18 & 32) != 0 ? 0 : i16, (i18 & 64) != 0 ? 0 : i17, (i18 & 128) != 0 ? 0L : j16, (i18 & 256) != 0 ? "" : str);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiStream", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        StringBuilder sb6 = new StringBuilder("server increatment size:");
        com.tencent.mm.modelbase.o oVar = this.f235459m;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse");
        sb6.append(((zg2) fVar).getList(1).size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiStream", sb6.toString(), null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse");
            Objects.toString(((zg2) fVar2).toJSON());
        }
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse");
            Iterator it = Q().iterator();
            while (it.hasNext()) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg((FinderObject) it.next(), this.f338769d);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235460n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        List listQ = Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235459m.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamRequest");
        rq0 rq0Var = (rq0) ((yg2) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final List Q() {
        com.tencent.mm.protobuf.f fVar = this.f235459m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse");
        LinkedList list = ((zg2) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        return list;
    }

    public final zg2 R() {
        com.tencent.mm.protobuf.f fVar = this.f235459m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiStreamResponse");
        return (zg2) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235460n = u0Var;
        return dispatch(sVar, this.f235459m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5225;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(kw5 location, l8 fromType, com.tencent.mm.protobuf.g gVar, Integer num, al2 al2Var, int i16, int i17, long j16, String bypassBuffer) {
        oh5.o oVar;
        super(al2Var);
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(fromType, "fromType");
        kotlin.jvm.internal.o.g(bypassBuffer, "bypassBuffer");
        this.f235456g = i17;
        this.f235457h = j16;
        this.f235458i = bypassBuffer;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5225;
        yg2 yg2Var = new yg2();
        yg2Var.set(1, i4.f235504a.b(5225, al2Var));
        yg2Var.set(6, location.getString(5));
        yg2Var.set(3, Float.valueOf(location.getFloat(0)));
        yg2Var.set(4, Float.valueOf(location.getFloat(1)));
        yg2Var.set(12, location.getString(4));
        String string = location.getString(3);
        String string2 = location.getString(15);
        String string3 = location.getString(2);
        if (string == null || string.length() == 0) {
            oVar = new oh5.o(string == null ? "" : string, string2 == null ? "" : string2, string3 == null ? "" : string3);
        } else {
            kotlin.jvm.internal.o.d(string);
            String strR = !(string2 == null || string2.length() == 0) ? wk5.i0.r(string, string2, "", false) : string;
            strR = string3 == null || string3.length() == 0 ? strR : wk5.i0.r(strR, string3, "", false);
            while (wk5.i0.w(strR, " \u00b7 ", false)) {
                strR = wk5.n0.T(strR, " \u00b7 ");
            }
            if (wk5.n0.y(strR, " \u00b7 ", false)) {
                oVar = new oh5.o(string, string2 == null ? "" : string2, string3 == null ? "" : string3);
            } else {
                oVar = new oh5.o(strR, string2 == null ? "" : string2, string3 == null ? "" : string3);
            }
        }
        String str = (String) oVar.f319915d;
        String str2 = (String) oVar.f319916e;
        String str3 = (String) oVar.f319917f;
        yg2Var.set(11, str);
        yg2Var.set(13, str3);
        yg2Var.set(14, str2);
        yg2Var.set(8, Integer.valueOf(fromType.ordinal()));
        yg2Var.set(2, gVar);
        yg2Var.set(10, Integer.valueOf(i16));
        yg2Var.set(5, i4.f235504a.m());
        yg2Var.set(18, Integer.valueOf(this.f235456g));
        yg2Var.set(7, Long.valueOf(this.f235457h));
        yg2Var.set(19, this.f235458i);
        if (num != null) {
            yg2Var.set(8, Integer.valueOf(num.intValue()));
        }
        lVar.f66574a = yg2Var;
        lVar.f66577d = 5225;
        lVar.f66575b = new zg2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoistream";
        this.f235459m = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiStream", "poi_name=" + location.getString(3) + " poiAddress=" + location.getString(4) + " City=" + location.getString(2) + " country=" + location.getString(15) + "poiId=" + location.getString(5), null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            yg2Var.getInteger(18);
            Objects.toString(yg2Var.toJSON());
        }
    }
}
