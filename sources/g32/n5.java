package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.o7;
import wq4.a02;
import wq4.al2;
import wq4.c22;
import wq4.ct0;
import wq4.ig1;
import wq4.jg1;
import wq4.n00;
import wq4.n21;
import wq4.o21;
import wq4.rq0;
import wq4.y71;

/* loaded from: classes2.dex */
public final class n5 extends qp2.w {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235586g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235587h;

    /* renamed from: i */
    public final String f235588i;

    /* renamed from: m */
    public n21 f235589m;

    /* renamed from: n */
    public int f235590n;

    /* renamed from: o */
    public int f235591o;

    /* renamed from: p */
    public final long f235592p;

    /* renamed from: q */
    public int f235593q;

    /* renamed from: r */
    public boolean f235594r;

    /* renamed from: s */
    public final JSONObject f235595s;

    /* renamed from: t */
    public final JSONObject f235596t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(long j16, String nonceId, String sessionBuffer, com.tencent.mm.protobuf.g gVar, int i16, float f16, float f17, rq0 baseRequest, y71 y71Var, al2 contextObj, ct0 ct0Var, LinkedList linkedList, int i17, a02 a02Var, c22 c22Var) throws JSONException {
        String string;
        n00 n00Var;
        String string2;
        ig1 ig1Var;
        super(contextObj);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sessionBuffer, "sessionBuffer");
        kotlin.jvm.internal.o.g(baseRequest, "baseRequest");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f235588i = "NetSceneFinderGetLiveRelatedList";
        JSONObject jSONObject = new JSONObject();
        this.f235595s = jSONObject;
        this.f235596t = new JSONObject();
        this.f235592p = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6479;
        this.f235589m = new n21();
        R().set(3, Long.valueOf(j16));
        R().set(4, nonceId);
        R().set(5, Float.valueOf(f16));
        R().set(6, Float.valueOf(f17));
        R().set(2, gVar);
        R().set(10, sessionBuffer);
        R().set(1, baseRequest);
        R().set(7, Integer.valueOf(i16));
        R().set(11, y71Var);
        R().set(14, ct0Var);
        R().set(16, Integer.valueOf(this.f235591o));
        n21 n21VarR = R();
        md2.j4 j4Var = md2.j4.f304079a;
        n21VarR.set(17, j4Var.b());
        R().set(18, linkedList);
        R().set(19, Integer.valueOf(i17));
        R().set(8, i4.f235504a.m());
        R().set(9, md2.j4.d(j4Var, null, new LinkedList(((f12.j2) ((o7) bv4.n0.c(o7.class))).aa("FinderGetLiveRelated")), 1, null));
        R().set(24, a02Var);
        LinkedList list = c22Var != null ? c22Var.getList(0) : null;
        if (!(list == null || list.isEmpty())) {
            R().set(20, c22Var != null ? c22Var.getList(0) : null);
            R().set(21, c22Var != null ? c22Var.getByteString(1) : null);
            R().set(22, c22Var != null ? c22Var.getByteString(2) : null);
        }
        lVar.f66574a = R();
        lVar.f66575b = new o21();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliverelatedlist";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f235586g = oVarA;
        if (this.f235593q == 3) {
            oVarA.setIsUserCmd(true);
        }
        jSONObject.put("object_id", j16);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        StringBuilder sb6 = new StringBuilder("realInit feedId ");
        sb6.append(j16);
        sb6.append("  category  lastBuffer relScene:");
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(gVar);
        sb6.append(" tab_tips_path=");
        sb6.append(y71Var != null ? y71Var.getString(3) : null);
        sb6.append("  tabTipsByPassInfo=");
        sb6.append((y71Var != null ? y71Var.getByteString(2) : null) != null);
        sb6.append(" objectId=");
        sb6.append(y71Var != null ? Long.valueOf(y71Var.getLong(0)) : null);
        sb6.append(" isUserCmd=");
        sb6.append(oVarA.getIsUserCmd());
        sb6.append(" pullType:");
        sb6.append(R().getInteger(16));
        sb6.append(" speed=");
        jg1 jg1Var = (jg1) R().getCustom(17);
        sb6.append((jg1Var == null || (ig1Var = (ig1) jg1Var.getCustom(0)) == null) ? null : Integer.valueOf(ig1Var.getInteger(0)));
        sb6.append(" readStatSize:");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(" cur_object_index:");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetLiveRelatedList", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetLiveRelatedList", "refObjectId:".concat(ah0.v.t(a02Var != null ? a02Var.getLong(9) : 0L)), null);
        String str = "";
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetLiveRelatedList", "ref_comment_scene:".concat((a02Var == null || (n00Var = (n00) a02Var.getCustom(16)) == null || (string2 = n00Var.getString(2)) == null) ? "" : string2), null);
        StringBuilder sb7 = new StringBuilder("comm_by_pass:");
        sb7.append(ct0Var != null ? Integer.valueOf(ct0Var.getInteger(0)) : null);
        sb7.append(", ");
        sb7.append(ct0Var != null ? ct0Var.getByteString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetLiveRelatedList", sb7.toString(), null);
        if (a02Var != null && (string = a02Var.getString(5)) != null) {
            str = string;
        }
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetLiveRelatedList", "chnl_expose_type:".concat(str), null);
    }

    @Override // qp2.u, sp2.j
    public JSONObject C() {
        return this.f235596t;
    }

    @Override // qp2.u
    public List K() {
        return ph5.b0.c(new oh5.l("pull_type", String.valueOf(R().getInteger(16))));
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws JSONException {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String str2 = hashCode() + " errType " + i17 + ", errCode " + i18 + ", errMsg " + str + ", pullType:" + this.f235591o;
        String str3 = this.f235588i;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "feedId " + this.f235592p + ", " + j42.i0.j(Q()), null);
            this.f235596t.put("count", Q().size());
            com.tencent.mm.modelbase.o oVar = this.f235586g;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("rr");
                throw null;
            }
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
            if (((o21) fVar).getBoolean(7)) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "setHasShowFinderLoadMoreScrollFlag now", null);
                md2.j4 j4Var = md2.j4.f304079a;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_SERVER_FLAG_BOOLEAN_SYNC, Boolean.TRUE);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235587h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.modelbase.o oVar = this.f235586g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
        LinkedList<FinderObject> list = ((o21) fVar).getList(1);
        if (list == null) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        rq0 rq0Var = (rq0) R().getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final LinkedList Q() {
        com.tencent.mm.modelbase.o oVar = this.f235586g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
        LinkedList list = ((o21) fVar).getList(1);
        return list == null ? new LinkedList() : list;
    }

    public final n21 R() {
        n21 n21Var = this.f235589m;
        if (n21Var != null) {
            return n21Var;
        }
        kotlin.jvm.internal.o.o("request");
        throw null;
    }

    public final boolean S() {
        com.tencent.mm.modelbase.o oVar = this.f235586g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
        return ((o21) fVar).getInteger(3) != 0;
    }

    public final void T(int i16) {
        this.f235591o = i16;
        R().set(16, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j(this.f235588i, hashCode() + " setReqPullType " + i16, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235587h = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f235586g;
        if (oVar != null) {
            return dispatch(sVar, oVar, this);
        }
        kotlin.jvm.internal.o.o("rr");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6479;
    }

    @Override // qp2.u, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.u, sp2.j
    public JSONObject y() {
        return this.f235595s;
    }
}
