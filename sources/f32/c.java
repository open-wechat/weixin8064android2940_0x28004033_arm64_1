package f32;

import ah0.v;
import bv4.m;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.f3;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import oh5.l;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import qp2.u;
import rj.k;
import to2.i2;
import wq4.al2;
import wq4.cd2;
import wq4.nz0;
import wq4.oz0;
import wq4.q04;
import wq4.rq0;
import wq4.sm;

/* loaded from: classes2.dex */
public final class c extends u {

    /* renamed from: g */
    public final FinderItem f225769g;

    /* renamed from: h */
    public final g f225770h;

    /* renamed from: i */
    public final int f225771i;

    /* renamed from: m */
    public final o f225772m;

    /* renamed from: n */
    public u0 f225773n;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(FinderItem feed, long j16, g gVar, al2 al2Var, int i16, LinkedList linkedList, int i17, i iVar) {
        ArrayList arrayList;
        LinkedList list;
        long j17 = (i17 & 2) != 0 ? 0L : j16;
        g gVar2 = (i17 & 4) != 0 ? null : gVar;
        al2 al2Var2 = (i17 & 8) != 0 ? null : al2Var;
        int i18 = (i17 & 16) != 0 ? 0 : i16;
        LinkedList linkedList2 = (i17 & 32) != 0 ? null : linkedList;
        kotlin.jvm.internal.o.g(feed, "feed");
        super(al2Var2);
        this.f225769g = feed;
        this.f225770h = gVar2;
        this.f225771i = i18;
        nz0 nz0Var = new nz0();
        long id6 = feed.getFeedObject().getId();
        float f16 = j17 / 1000;
        q04 q04Var = (q04) n0.X(feed.getMediaList());
        int integer = q04Var != null ? q04Var.getInteger(3) : 0;
        int iC3 = ((i2) d05.u.f207372a.e(w6.class).a(i2.class)).C3(id6) + 1;
        i4 i4Var = i4.f235504a;
        nz0Var.set(1, i4Var.b(8560, al2Var2));
        nz0Var.set(2, Long.valueOf(id6));
        nz0Var.set(4, gVar2);
        nz0Var.set(3, Long.valueOf(j17));
        nz0Var.set(5, linkedList2);
        rq0 rq0Var = (rq0) nz0Var.getCustom(1);
        l lVar = new l(Integer.valueOf(al2Var2 != null ? al2Var2.getInteger(7) : 0), Long.valueOf(id6));
        m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i4Var.d(rq0Var, lVar, al2Var2, ((f3) mVarC).Jd(f16, integer, iC3, "", "", 0, "", 0, 0, 0L, 0));
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66576c = "/cgi-bin/micromsg-bin/findergetbulletcomment";
        lVar2.f66577d = 8560;
        lVar2.f66574a = nz0Var;
        lVar2.f66575b = new oz0();
        this.f225772m = lVar2.a();
        StringBuilder sb6 = new StringBuilder("pullType=");
        sb6.append(i18);
        sb6.append(", start_timestamp=");
        sb6.append(j17);
        sb6.append(", videoObjectId=");
        sb6.append(v.t(id6));
        sb6.append(" lastBuffer=");
        sb6.append(gVar2);
        sb6.append(" \u2018\u2019md5=");
        sb6.append(k.g(gVar2 != null ? gVar2.f181696a : null));
        sb6.append(" client_udf_kv = ");
        rq0 rq0Var2 = (rq0) nz0Var.getCustom(1);
        if (rq0Var2 == null || (list = rq0Var2.getList(7)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((cd2) it.next()).getString(5));
            }
        }
        sb6.append(arrayList);
        m2.j("Finder.NetSceneFinderGetBullet", sb6.toString(), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            StringBuilder sb6 = new StringBuilder("count:");
            sb6.append(O().size());
            sb6.append(" ,lastbuf ");
            f fVar = this.f225772m.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetBulletCommentResponse");
            g byteString = ((oz0) fVar).getByteString(2);
            sb6.append(k.g(byteString != null ? byteString.f181696a : null));
            sb6.append(" min:");
            sb6.append(Q());
            sb6.append(" max: ==>");
            sb6.append(P());
            StringBuffer stringBuffer = new StringBuffer(sb6.toString());
            int i19 = 0;
            for (Object obj : O()) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                sm smVar = (sm) obj;
                stringBuffer.append("# " + i19 + ':' + smVar.getString(2) + ',' + smVar.getInteger(4) + ", ");
                i19 = i26;
            }
            StringBuilder sb7 = new StringBuilder("getBulletList videoObjectId=");
            sb7.append(v.t(this.f225769g.getId()));
            sb7.append(' ');
            g gVar = this.f225770h;
            sb7.append(k.g(gVar != null ? gVar.f181696a : null));
            sb7.append(' ');
            sb7.append((Object) stringBuffer);
            m2.j("Finder.NetSceneFinderGetBullet", sb7.toString(), null);
        }
        u0 u0Var = this.f225773n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final List O() {
        f fVar = this.f225772m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetBulletCommentResponse");
        LinkedList list = ((oz0) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getComment_list(...)");
        return list;
    }

    public final long P() {
        f fVar = this.f225772m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetBulletCommentResponse");
        return ((oz0) fVar).getLong(4);
    }

    public final long Q() {
        f fVar = this.f225772m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetBulletCommentResponse");
        return ((oz0) fVar).getLong(3);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f225773n = u0Var;
        return dispatch(sVar, this.f225772m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8560;
    }
}
