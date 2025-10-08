package g32;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mf2;
import wq4.ms0;
import wq4.nf2;
import wq4.ns0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class w5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f235780g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235781h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235782i;

    /* renamed from: m, reason: collision with root package name */
    public final JSONObject f235783m;

    /* renamed from: n, reason: collision with root package name */
    public final JSONObject f235784n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f235785o;

    /* renamed from: p, reason: collision with root package name */
    public final String f235786p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public w5(String username, List cmdList, boolean z16, int i16, String str, Long l16, String str2, int i17, kotlin.jvm.internal.i iVar) throws JSONException {
        super(null, 1, null);
        ?? r76 = (i17 & 4) != 0 ? 0 : z16;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        str = (i17 & 16) != 0 ? null : str;
        l16 = (i17 & 32) != 0 ? null : l16;
        str2 = (i17 & 64) != 0 ? null : str2;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdList, "cmdList");
        this.f235780g = "Finder.NetSceneFinderOplog";
        this.f235783m = new JSONObject();
        this.f235784n = new JSONObject();
        this.f235786p = "";
        this.f235786p = username;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3870;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderoplog";
        mf2 mf2Var = new mf2();
        mf2Var.set(1, username);
        if (i16 != 0) {
            mf2Var.set(5, Integer.valueOf(i16));
        }
        if (!(str == null || str.length() == 0)) {
            mf2Var.set(6, str);
        }
        mf2Var.getList(2).addAll(cmdList);
        i4 i4Var = i4.f235504a;
        mf2Var.set(3, i4Var.a(3870));
        rq0 rq0Var = (rq0) mf2Var.getCustom(3);
        kotlin.jvm.internal.o.d(rq0Var);
        rq0Var.set(1, Integer.valueOf((int) r76));
        if (str2 != null && l16 != null) {
            i4Var.i((rq0) mf2Var.getCustom(3), l16.longValue(), str2);
        }
        lVar.f66574a = mf2Var;
        lVar.f66575b = new nf2();
        this.f235781h = lVar.a();
        synchronized (cmdList) {
            Iterator it = cmdList.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                ms0 ms0Var = (ms0) it.next();
                this.f235784n.put("req" + i18, ms0Var.getInteger(0));
                i18++;
            }
        }
        this.f235784n.put("isMegaVideo", (boolean) r76);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235780g, "NetSceneFinderOplog init ", null);
    }

    @Override // qp2.u, sp2.j
    public JSONObject C() {
        return this.f235783m;
    }

    @Override // qp2.u
    public boolean L() {
        return !this.f235785o;
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws JSONException {
        String str2 = this.f235780g;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "retList " + O().size(), null);
        JSONObject jSONObject = this.f235783m;
        jSONObject.put("retsize", O().size());
        int i19 = 0;
        for (ns0 ns0Var : O()) {
            jSONObject.put("resp" + i19, ns0Var.getInteger(1));
            jSONObject.put("respm" + i19, ns0Var.getString(2));
            i19++;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235782i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        for (ns0 ns0Var2 : O()) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "retCode " + ns0Var2.getInteger(1) + " retMsg " + ns0Var2.getString(2), null);
            if (!this.f235785o) {
                xp2.d dVar = xp2.d.f425846a;
                int integer = ns0Var2.getInteger(1);
                String string = ns0Var2.getString(2);
                if (!x8.K0(string)) {
                    if (integer == -5002) {
                        if (string != null) {
                            dVar.o(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
                    } else if (integer == -5001) {
                        if (string != null) {
                            dVar.n(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
                    } else if (integer == -4019) {
                        if (string != null) {
                            dVar.m(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 6L, 1L, false);
                    } else if (integer == -4017) {
                        if (string != null) {
                            dVar.m(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 2L, 1L, false);
                    } else if (integer == -4007) {
                        if (string != null) {
                            dVar.m(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 1L, 1L, false);
                    } else if (integer != -4006) {
                        dVar.e(4, integer, string);
                    } else {
                        if (string != null) {
                            dVar.m(string);
                        }
                        ql3.f.INSTANCE.idkeyStat(1264L, 0L, 1L, false);
                    }
                }
            }
        }
    }

    public final List O() {
        com.tencent.mm.modelbase.o oVar = this.f235781h;
        kotlin.jvm.internal.o.d(oVar);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOplogResponse");
        LinkedList list = ((nf2) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getRetList(...)");
        return list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235782i = u0Var;
        return dispatch(sVar, this.f235781h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3870;
    }

    @Override // qp2.u, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.u, sp2.j
    public JSONObject y() {
        return this.f235784n;
    }
}
