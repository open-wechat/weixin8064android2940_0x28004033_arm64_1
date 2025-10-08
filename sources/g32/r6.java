package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.bt2;
import wq4.cd2;
import wq4.ct2;
import wq4.rq0;
import wq4.vr2;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class r6 extends qp2.w implements f11.b {
    public int A;
    public bt2 B;

    /* renamed from: g */
    public final String f235679g;

    /* renamed from: h */
    public final long f235680h;

    /* renamed from: i */
    public boolean f235681i;

    /* renamed from: m */
    public final String f235682m;

    /* renamed from: n */
    public final boolean f235683n;

    /* renamed from: o */
    public final com.tencent.mm.modelbase.o f235684o;

    /* renamed from: p */
    public com.tencent.mm.modelbase.u0 f235685p;

    /* renamed from: q */
    public List f235686q;

    /* renamed from: r */
    public boolean f235687r;

    /* renamed from: s */
    public boolean f235688s;

    /* renamed from: t */
    public final int f235689t;

    /* renamed from: u */
    public LinkedList f235690u;

    /* renamed from: v */
    public int f235691v;

    /* renamed from: w */
    public int f235692w;

    /* renamed from: x */
    public int f235693x;

    /* renamed from: y */
    public int f235694y;

    /* renamed from: z */
    public int f235695z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    public r6(String req_username, long j16, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var, int i17, long j17, boolean z16, String str, long j18, Integer num, Long l16, String str2, boolean z17, boolean z18, Long l17, boolean z19, ws3 ws3Var, int i18, kotlin.jvm.internal.i iVar) {
        long j19;
        boolean z26;
        boolean z27;
        String string;
        LinkedList list;
        cd2 cd2Var;
        rq0 rq0Var;
        super(al2Var);
        long j26 = (i18 & 2) != 0 ? 0L : j16;
        com.tencent.mm.protobuf.g gVar2 = (i18 & 4) != 0 ? null : gVar;
        int i19 = (i18 & 8) != 0 ? 0 : i16;
        int i26 = (i18 & 32) != 0 ? 0 : i17;
        long j27 = (i18 & 64) != 0 ? 0L : j17;
        boolean z28 = (i18 & 128) != 0 ? false : z16;
        String biz_username = (i18 & 256) != 0 ? "" : str;
        long j28 = (i18 & 512) != 0 ? 0L : j18;
        Integer num2 = (i18 & 1024) != 0 ? 0 : num;
        Long l18 = (i18 & 2048) != 0 ? 0L : l16;
        String liveNoticeId = (i18 & 4096) != 0 ? "" : str2;
        int i27 = i19;
        boolean z29 = (i18 & 8192) != 0 ? false : z17;
        Long l19 = l18;
        boolean z36 = (i18 & 16384) != 0 ? false : z18;
        Long l26 = (i18 & 32768) != 0 ? 0L : l17;
        boolean z37 = z36;
        ?? r122 = (i18 & 65536) != 0 ? 0 : z19;
        ws3 ws3Var2 = (i18 & 131072) != 0 ? null : ws3Var;
        kotlin.jvm.internal.o.g(req_username, "req_username");
        kotlin.jvm.internal.o.g(biz_username, "biz_username");
        kotlin.jvm.internal.o.g(liveNoticeId, "liveNoticeId");
        this.f235679g = req_username;
        this.f235680h = j27;
        this.f235681i = z28;
        this.f235682m = biz_username;
        this.f235683n = r122;
        this.f235687r = true;
        this.f235690u = new LinkedList();
        b32.s1 s1VarB = b32.h.f11556a.b(req_username);
        String str3 = s1VarB != null ? s1VarB.field_firstPageMD5 : null;
        str3 = str3 == null ? "" : str3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpage";
        lVar.f66577d = 3736;
        ct2 ct2Var = new ct2();
        ct2Var.set(1, req_username);
        ct2Var.set(2, Long.valueOf(j26));
        ct2Var.set(3, str3);
        ct2Var.set(4, np2.c.f(al2Var));
        ct2Var.set(11, Integer.valueOf(i26));
        ct2Var.set(10, Long.valueOf(j27));
        i4 i4Var = i4.f235504a;
        ct2Var.set(6, i4Var.b(3736, al2Var));
        rq0 rq0Var2 = (rq0) ct2Var.getCustom(6);
        if (rq0Var2 == null) {
            j19 = j27;
        } else {
            j19 = j27;
            rq0Var2.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        ct2Var.set(21, Integer.valueOf((int) r122));
        if (z29 && (rq0Var = (rq0) ct2Var.getCustom(6)) != null) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 524288));
        }
        ct2Var.set(5, Integer.valueOf((wk5.i0.o(ct2Var.getString(1), ct2Var.getString(4), false, 2, null) || ((Boolean) a20.f118939a.q0().p()).booleanValue()) ? 1 : 0));
        ct2Var.set(7, gVar2);
        ct2Var.set(9, i4Var.m());
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        ct2Var.set(14, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        ct2Var.set(15, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        ct2Var.set(16, Integer.valueOf(num2 != null ? num2.intValue() : 0));
        ct2Var.set(17, Long.valueOf(l19 != null ? l19.longValue() : 0L));
        ct2Var.set(19, liveNoticeId);
        ct2Var.set(20, Long.valueOf(l26 != null ? l26.longValue() : 0L));
        long jLongValue = 0;
        if (j28 != 0) {
            jLongValue = j28;
        } else if (l19 != null) {
            jLongValue = l19.longValue();
        }
        ct2Var.set(12, Long.valueOf(jLongValue));
        if (biz_username.length() > 0) {
            ct2Var.set(8, Integer.valueOf(j28 != 0 ? 23 : 24));
            ct2Var.set(13, biz_username);
        }
        if (z37) {
            ct2Var.set(8, 33);
        }
        bt2 bt2Var = this.B;
        if (bt2Var != null) {
            ct2Var.set(22, bt2Var);
        }
        if (ct2Var.getInteger(8) == 0) {
            ct2Var.set(8, Integer.valueOf(al2Var != null ? al2Var.getInteger(8) : 0));
        }
        long j29 = (!i4Var.p() || j28 == 0 || j28 == -1) ? j19 : j28;
        rq0 rq0Var3 = (rq0) ct2Var.getCustom(6);
        rq0 rq0Var4 = (rq0) ct2Var.getCustom(6);
        i4Var.h(rq0Var3, ph5.b0.c(new oh5.l(Integer.valueOf(rq0Var4 != null ? rq0Var4.getInteger(1) : 0), Long.valueOf(j29))), al2Var);
        i4Var.j((rq0) ct2Var.getCustom(6), ws3Var2);
        ct2Var.set(26, 1L);
        if (i27 == 98) {
            z26 = false;
            ct2Var.set(24, 2);
        } else if (i27 != 99) {
            z26 = false;
            ct2Var.set(24, 0);
            ct2Var.set(7, gVar2);
        } else {
            z26 = false;
            ct2Var.set(24, 1);
            ct2Var.set(25, gVar2);
        }
        a20 a20Var = a20.f118939a;
        a20Var.k0().j();
        if (((Boolean) a20Var.k0().p()).booleanValue() && r122 != 0) {
            ct2Var.set(26, Long.valueOf(ct2Var.getLong(26) | 4));
        }
        FinderUserPageResponse finderUserPageResponse = new FinderUserPageResponse();
        lVar.f66574a = ct2Var;
        lVar.f66575b = finderUserPageResponse;
        this.f235684o = lVar.a();
        this.f235689t = i27;
        StringBuilder sb6 = new StringBuilder("NetSceneFinderUserPage init maxId ");
        sb6.append(j26);
        sb6.append(" username ");
        sb6.append(req_username);
        sb6.append(" pullType ");
        sb6.append(i27);
        sb6.append(" fpMD5 ");
        sb6.append(str3);
        sb6.append(" scene ");
        sb6.append(num2);
        sb6.append(",clickFeedId:");
        sb6.append(ah0.v.t(j28));
        sb6.append(",firstSessionBuffer is null:");
        rq0 rq0Var5 = (rq0) ct2Var.getCustom(6);
        if (rq0Var5 == null || (list = rq0Var5.getList(7)) == null || (cd2Var = (cd2) ph5.n0.X(list)) == null) {
            z27 = true;
            string = null;
        } else {
            z27 = true;
            string = cd2Var.getString(1);
        }
        sb6.append(string == null ? z27 : z26);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderUserPage", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01aa  */
    @Override // qp2.w, qp2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N(int r32, int r33, int r34, java.lang.String r35, com.tencent.mm.network.v0 r36, byte[] r37) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.r6.N(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        List listW = W();
        if (listW == null) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(listW, 10));
        Iterator it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageRequest");
        rq0 rq0Var = (rq0) ((ct2) fVar).getCustom(6);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public com.tencent.mm.protobuf.g Q() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        return ((FinderUserPageResponse) fVar).getLastBuffer();
    }

    public final long R() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageRequest");
        return ((ct2) fVar).getLong(2);
    }

    public final String S() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        return ((FinderUserPageResponse) fVar).getPreload_buffer();
    }

    public final LinkedList T() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        LinkedList<vr2> usualTopics = ((FinderUserPageResponse) fVar).getUsualTopics();
        kotlin.jvm.internal.o.f(usualTopics, "getUsualTopics(...)");
        return usualTopics;
    }

    public final com.tencent.mm.protobuf.g U() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        return ((FinderUserPageResponse) fVar).getUp_lastbuffer();
    }

    public FinderContact V() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        return ((FinderUserPageResponse) fVar).getContact();
    }

    public final List W() {
        com.tencent.mm.protobuf.f fVar = this.f235684o.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
        return ((FinderUserPageResponse) fVar).getObject();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235685p = u0Var;
        return dispatch(sVar, this.f235684o, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3736;
    }
}
