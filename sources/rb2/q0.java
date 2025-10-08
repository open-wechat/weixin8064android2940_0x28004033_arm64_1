package rb2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import g32.i4;
import gl.d4;
import java.util.List;
import md2.j4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.o4;
import wq4.jp1;
import wq4.kd;
import wq4.l11;
import wq4.m11;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class q0 extends n {

    /* renamed from: t */
    public final o4 f344030t;

    /* renamed from: u */
    public final String f344031u;

    /* renamed from: v */
    public final JSONObject f344032v;

    /* renamed from: w */
    public final JSONObject f344033w;

    /* renamed from: x */
    public final l11 f344034x;

    public /* synthetic */ q0(String str, o4 o4Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? null : o4Var);
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        m11 resp = (m11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderObject finderObject = (FinderObject) resp.getCustom(1);
        return finderObject != null ? ph5.b0.c(FinderItem.Companion.a(finderObject, 0)) : ph5.p0.f327427d;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var = (rq0) this.f344034x.getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f344032v;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344033w;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        jp1 liveInfo;
        m11 resp = (m11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344031u;
        Long lValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "GetLastObject result:" + ah0.b0.g(resp), null);
        }
        JSONObject jSONObject = this.f344032v;
        FinderObject finderObject = (FinderObject) resp.getCustom(1);
        if (finderObject != null && (liveInfo = finderObject.getLiveInfo()) != null) {
            lValueOf = Long.valueOf(liveInfo.getLong(0));
        }
        jSONObject.put("liveId", lValueOf);
        o4 o4Var = this.f344030t;
        if (o4Var != null) {
            o4Var.a(i16, i17, str, resp);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String username, o4 o4Var) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f344030t = o4Var;
        this.f344031u = "Finder.CgiFinderLiveGetLastObject";
        this.f344032v = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f344033w = jSONObject;
        l11 l11Var = new l11();
        this.f344034x = l11Var;
        l11Var.set(2, username);
        l11Var.set(1, i4.f235504a.a(6482));
        l11Var.set(5, j4.d(j4.f304079a, null, null, 3, null));
        jSONObject.put(d4.COL_USERNAME, username);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l11Var;
        m11 m11Var = new m11();
        m11Var.set(0, new kd());
        kd kdVar = (kd) m11Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlatestliveobject";
        lVar.f66577d = 6482;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetLastObject", "CgiFinderLiveGetLastObject init username:" + l11Var.getString(2), null);
    }
}
