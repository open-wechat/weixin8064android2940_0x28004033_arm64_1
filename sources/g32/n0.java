package g32;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.a7;
import wq4.al2;
import wq4.h56;
import wq4.hd3;
import wq4.hm2;
import wq4.id3;
import wq4.ig1;
import wq4.j43;
import wq4.jg1;
import wq4.jp1;
import wq4.kd3;
import wq4.n41;
import wq4.ni2;
import wq4.o41;
import wq4.p41;
import wq4.r26;
import wq4.rq0;
import wq4.sr0;
import wq4.u06;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class n0 extends qp2.o {

    /* renamed from: t */
    public final long f235575t;

    /* renamed from: u */
    public final int f235576u;

    /* renamed from: v */
    public final int f235577v;

    /* renamed from: w */
    public long f235578w;

    /* renamed from: x */
    public final String f235579x;

    /* renamed from: y */
    public int f235580y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:339:0x02f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n0(long r32, java.lang.String r34, int r35, com.tencent.mm.protobuf.g r36, java.lang.String r37, int r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, com.tencent.mm.protobuf.g r42, wq4.al2 r43, float r44, float r45, int r46, int r47, java.lang.Integer r48, wq4.s26 r49, com.tencent.mm.protobuf.g r50, wq4.ss0 r51, int r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, com.tencent.mm.protobuf.g r56, wq4.ws3 r57, java.lang.String r58, wq4.xm2 r59, int r60, kotlin.jvm.internal.i r61) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.n0.<init>(long, java.lang.String, int, com.tencent.mm.protobuf.g, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.protobuf.g, wq4.al2, float, float, int, int, java.lang.Integer, wq4.s26, com.tencent.mm.protobuf.g, wq4.ss0, int, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.protobuf.g, wq4.ws3, java.lang.String, wq4.xm2, int, kotlin.jvm.internal.i):void");
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        p41 resp = (p41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListReq");
        rq0 rq0Var = (rq0) ((o41) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final void D(o41 o41Var) {
        o41Var.set(14, i4.f235504a.m());
        o41Var.set(25, md2.j4.f304079a.b());
        if (o41Var.getInteger(27) != 2) {
            fk2.p1.f230543a.m(this.f235576u, true);
        }
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        this.f235578w = SystemClock.elapsedRealtime();
        return super.j();
    }

    @Override // qp2.j, iq1.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public String getF116354h() {
        return "3688+" + ah0.v.t(this.f235575t) + '+' + this.f235580y + '+' + this.f235577v;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList list;
        jp1 liveInfo;
        String string;
        oh5.f0 f0Var;
        p41 resp = (p41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        com.tencent.mm.protobuf.f fVar2 = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetRelatedListReq");
        int integer = ((o41) fVar2).getInteger(27);
        int i18 = this.f235576u;
        if (integer != 2) {
            fk2.p1 p1Var = fk2.p1.f230543a;
            p1Var.m(i18, false);
            p1Var.h(i18, false);
        }
        String fromScene = this.f235579x;
        com.tencent.mm.sdk.platformtools.m2.j(fromScene, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(fromScene, "feedId=" + ah0.v.t(this.f235575t) + " tabType=" + i18 + ", " + j42.i0.j(resp.getList(1)), null);
            zi2.a aVar = zi2.a.f445003a;
            ni2 ni2Var = (ni2) resp.getCustom(5);
            LinkedList list2 = resp.getList(1);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            aVar.b(ni2Var, list2, 3688);
            if (integer != 2) {
                fk2.p1.f230543a.a(i18, resp.getList(1).size());
                LinkedList<FinderObject> list3 = resp.getList(1);
                kotlin.jvm.internal.o.f(list3, "getObject(...)");
                for (FinderObject finderObject : list3) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.d(finderObject);
                    f3Var.Kg(finderObject, this.f338750n);
                }
                kd3 kd3Var = (kd3) resp.getCustom(14);
                if (kd3Var != null) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MP_PREFETCH_INTERVAL_SEC_INT_SYNC, Integer.valueOf(kd3Var.getInteger(0)));
                    id3 id3Var = (id3) kd3Var.getCustom(1);
                    if (id3Var != null) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MP_PREFETCH_TYPE_INT_SYNC, Integer.valueOf(id3Var.getInteger(1)));
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MP_PREFETCH_TYPE_INT_SYNC, 0);
                    }
                    if (kd3Var.getInteger(2) >= 0) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SHARE_PREFETCH_LAST_FEED_OUNT_INT_SYNC, Integer.valueOf(kd3Var.getInteger(2)));
                    }
                    StringBuilder sb6 = new StringBuilder("onCgiEnd: save prefetch config, prefetch_last_feed_count=");
                    sb6.append(kd3Var.getInteger(2));
                    sb6.append(", mp_prefetch_valid_time=");
                    sb6.append(kd3Var.getInteger(0));
                    sb6.append(", prefetch_type=");
                    id3 id3Var2 = (id3) kd3Var.getCustom(1);
                    sb6.append(id3Var2 != null ? Integer.valueOf(id3Var2.getInteger(1)) : null);
                    sb6.append(", pull_type=");
                    sb6.append(this.f235580y);
                    sb6.append(", hasMore=");
                    sb6.append(resp.getInteger(3));
                    com.tencent.mm.sdk.platformtools.m2.j(fromScene, sb6.toString(), null);
                }
            }
            if (this.f235578w > 0 && (list = resp.getList(1)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    FinderObject finderObject2 = (FinderObject) obj;
                    kotlin.jvm.internal.o.d(finderObject2);
                    if (j42.i0.i(finderObject2) == 9) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FinderObject finderObject3 = (FinderObject) it.next();
                    jp1 liveInfo2 = finderObject3.getLiveInfo();
                    String string2 = liveInfo2 != null ? liveInfo2.getString(3) : null;
                    if (!(string2 == null || string2.length() == 0) && (liveInfo = finderObject3.getLiveInfo()) != null) {
                        a7 a7Var = (a7) bv4.n0.c(a7.class);
                        jp1 liveInfo3 = finderObject3.getLiveInfo();
                        if (liveInfo3 == null || (string = liveInfo3.getString(3)) == null) {
                            string = "";
                        }
                        liveInfo.set(3, ((f12.s1) a7Var).da("FinderGetRelatedList", string, this.f235578w));
                    }
                }
            }
            r26 r26Var = (r26) resp.getCustom(20);
            int integer2 = r26Var != null ? r26Var.getInteger(0) : 0;
            kotlin.jvm.internal.o.g(fromScene, "fromScene");
            boolean zY = ah0.v.y(integer2, 2);
            com.tencent.mm.sdk.platformtools.m2.j("LikeIconAnimationHelper", "updateSvrEnableLikeTemplate scene: " + fromScene + ", disableAnimation: " + zY, null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIKE_ANIMATION_SVR_DISABLE_BOOLEAN_SYNC, Boolean.valueOf(zY));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(u06 u06Var, al2 al2Var, o41 request) {
        int i16;
        long j16;
        ig1 ig1Var;
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(request, "request");
        this.f235579x = "Finder.CgiFinderGetFeedRelList";
        long j17 = request.getLong(3);
        this.f235575t = j17;
        String string = request.getString(7);
        int integer = request.getInteger(4);
        this.f235576u = integer;
        sr0 sr0Var = (sr0) request.getCustom(12);
        String string2 = sr0Var != null ? sr0Var.getString(0) : null;
        int integer2 = request.getInteger(9);
        this.f235577v = integer2;
        String string3 = request.getString(15);
        String string4 = request.getString(16);
        String string5 = request.getString(18);
        com.tencent.mm.protobuf.g byteString = request.getByteString(19);
        o41 o41Var = new o41();
        o41Var.set(2, request.getByteString(2));
        o41Var.set(3, Long.valueOf(request.getLong(3)));
        o41Var.set(4, Integer.valueOf(request.getInteger(4)));
        o41Var.set(7, request.getString(7));
        o41Var.set(8, request.getString(8));
        o41Var.set(9, Integer.valueOf(request.getInteger(9)));
        o41Var.set(10, request.getString(10));
        o41Var.set(11, (hm2) request.getCustom(11));
        o41Var.set(12, (sr0) request.getCustom(12));
        o41Var.set(13, request.getByteString(13));
        o41Var.set(15, request.getString(15));
        o41Var.set(16, request.getString(16));
        o41Var.set(17, (n41) request.getCustom(17));
        o41Var.set(18, request.getString(18));
        o41Var.set(19, request.getByteString(19));
        o41Var.set(20, (h56) request.getCustom(20));
        o41Var.set(21, (j43) request.getCustom(21));
        o41Var.set(22, request.getList(22));
        o41Var.set(23, (hd3) request.getCustom(23));
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        o41Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        i4 i4Var = i4.f235504a;
        o41Var.set(1, i4Var.b(3688, al2Var));
        i4Var.h((rq0) request.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(integer2), Long.valueOf(j17))), null);
        rq0 rq0Var = (rq0) o41Var.getCustom(1);
        rq0 rq0Var2 = (rq0) request.getCustom(1);
        i4Var.j(rq0Var, rq0Var2 != null ? (ws3) rq0Var2.getCustom(13) : null);
        o41Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        o41Var.getList(22).add(u06Var);
        D(o41Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3688;
        lVar.f66574a = o41Var;
        lVar.f66575b = new p41();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrelatedlist";
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("[init1] fromUserName=");
        sb6.append(string3);
        sb6.append(",toUserName=");
        sb6.append(string4);
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(j17));
        sb6.append(" tabType=");
        sb6.append(integer);
        sb6.append(" commentScene=");
        sb6.append(al2Var != null ? al2Var.getInteger(5) : 0);
        sb6.append(" category=");
        sb6.append(string2);
        sb6.append(" nonceId=");
        sb6.append(string);
        sb6.append(" lastBuffer=");
        sb6.append(o41Var.getByteString(2));
        sb6.append(" scene=");
        sb6.append(integer2);
        sb6.append(" sessionId=");
        sb6.append(string5);
        sb6.append(" sessionBuffer=");
        sb6.append(byteString != null);
        sb6.append(" get_column_feed_info=");
        j43 j43Var = (j43) o41Var.getCustom(21);
        if (j43Var != null) {
            i16 = 0;
            j16 = j43Var.getLong(0);
        } else {
            i16 = 0;
            j16 = 0;
        }
        sb6.append(ah0.v.t(j16));
        sb6.append(", switch_column_info=");
        h56 h56Var = (h56) o41Var.getCustom(20);
        sb6.append(ah0.v.t(h56Var != null ? h56Var.getLong(i16) : 0L));
        sb6.append(" get_related_column_topic_info=");
        hd3 hd3Var = (hd3) o41Var.getCustom(23);
        sb6.append(ah0.v.t(hd3Var != null ? hd3Var.getLong(i16) : 0L));
        sb6.append(",speed=");
        jg1 jg1Var = (jg1) request.getCustom(25);
        sb6.append((jg1Var == null || (ig1Var = (ig1) jg1Var.getCustom(i16)) == null) ? null : Integer.valueOf(ig1Var.getInteger(i16)));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetFeedRelList", sb6.toString(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(com.tencent.mm.protobuf.g gVar, int i16, List list, j43 j43Var, al2 al2Var, ws3 ws3Var, String str, int i17, kotlin.jvm.internal.i iVar) {
        int i18;
        Long lValueOf;
        ig1 ig1Var;
        rq0 rq0Var;
        super(null, null, 3, null);
        j43 j43Var2 = (i17 & 8) != 0 ? null : j43Var;
        ws3 ws3Var2 = (i17 & 32) != 0 ? null : ws3Var;
        String str2 = (i17 & 64) != 0 ? null : str;
        this.f235579x = "Finder.CgiFinderGetFeedRelList";
        o41 o41Var = new o41();
        long j16 = o41Var.getLong(3);
        this.f235575t = j16;
        String string = o41Var.getString(7);
        int integer = o41Var.getInteger(4);
        this.f235576u = integer;
        sr0 sr0Var = (sr0) o41Var.getCustom(12);
        String string2 = sr0Var != null ? sr0Var.getString(0) : null;
        String string3 = o41Var.getString(15);
        String string4 = o41Var.getString(16);
        String string5 = o41Var.getString(18);
        com.tencent.mm.protobuf.g byteString = o41Var.getByteString(19);
        this.f235577v = i16;
        o41Var.set(9, Integer.valueOf(i16));
        if (list != null) {
            o41Var.getList(22).addAll(list);
        }
        o41Var.set(2, gVar);
        o41Var.set(21, j43Var2);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        o41Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        i4 i4Var = i4.f235504a;
        o41Var.set(1, i4Var.b(3688, al2Var));
        o41Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        o41Var.set(14, i4Var.m());
        D(o41Var);
        i4Var.h((rq0) o41Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i16), Long.valueOf(j16))), null);
        i4Var.j((rq0) o41Var.getCustom(1), ws3Var2);
        if (!(str2 == null || str2.length() == 0) && (rq0Var = (rq0) o41Var.getCustom(1)) != null) {
            rq0Var.set(14, str2);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3688;
        lVar.f66574a = o41Var;
        lVar.f66575b = new p41();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetrelatedlist";
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("[init2] fromUserName=");
        sb6.append(string3);
        sb6.append(", toUserName=");
        sb6.append(string4);
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(j16));
        sb6.append(" tabType=");
        sb6.append(integer);
        sb6.append(" commentScene=");
        sb6.append(al2Var != null ? al2Var.getInteger(5) : 0);
        sb6.append(" category=");
        sb6.append(string2);
        sb6.append(" nonceId=");
        sb6.append(string);
        sb6.append(" lastBuffer=");
        sb6.append(o41Var.getByteString(2));
        sb6.append(" scene=");
        sb6.append(i16);
        sb6.append(" sessionId=");
        sb6.append(string5);
        sb6.append(" sessionBuffer=");
        sb6.append(byteString != null);
        sb6.append(" get_column_feed_info=");
        j43 j43Var3 = (j43) o41Var.getCustom(21);
        if (j43Var3 != null) {
            i18 = 0;
            lValueOf = Long.valueOf(j43Var3.getLong(0));
        } else {
            i18 = 0;
            lValueOf = null;
        }
        sb6.append(lValueOf);
        sb6.append(", switch_column_info=");
        h56 h56Var = (h56) o41Var.getCustom(20);
        sb6.append(h56Var != null ? Long.valueOf(h56Var.getLong(i18)) : null);
        sb6.append(" cardBuffer=");
        sb6.append(gVar);
        sb6.append("get_related_column_topic_info=");
        hd3 hd3Var = (hd3) o41Var.getCustom(23);
        sb6.append(hd3Var != null ? Long.valueOf(hd3Var.getLong(0)) : null);
        sb6.append(" stats=");
        sb6.append(o41Var.getList(22).size());
        sb6.append(",speed=");
        jg1 jg1Var = (jg1) o41Var.getCustom(25);
        sb6.append((jg1Var == null || (ig1Var = (ig1) jg1Var.getCustom(0)) == null) ? null : Integer.valueOf(ig1Var.getInteger(0)));
        sb6.append(", source_type:");
        sb6.append(ws3Var2 != null ? Integer.valueOf(ws3Var2.getInteger(0)) : null);
        sb6.append(" , source_buffer:");
        sb6.append(ws3Var2 != null ? ws3Var2.getString(1) : null);
        sb6.append(", lastgmsgid: ");
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetFeedRelList", sb6.toString(), null);
    }
}
