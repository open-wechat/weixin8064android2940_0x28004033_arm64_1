package rb2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.live.plugin.m9;
import com.tencent.mm.plugin.finder.live.plugin.s3;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.protocal.protobuf.FinderContact;
import de2.k4;
import g32.i4;
import gl.d4;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.l8;
import qb2.nc;
import tw4.u7;
import wq4.hx3;
import wq4.jp1;
import wq4.kd;
import wq4.l35;
import wq4.l81;
import wq4.m81;
import wq4.na4;
import wq4.oh5;
import wq4.xa1;
import yc2.y2;

/* loaded from: classes3.dex */
public final class b extends y {

    /* renamed from: u */
    public final a f343932u;

    /* renamed from: v */
    public final String f343933v;

    /* renamed from: w */
    public final JSONObject f343934w;

    /* renamed from: x */
    public final JSONObject f343935x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, long j17, String str, byte[] bArr, int i16, xa1 msg, a aVar) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f343932u = aVar;
        this.f343933v = "Finder.CgiFinderAcceptLiveMic";
        l81 l81Var = new l81();
        this.f343934w = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f343935x = jSONObject;
        l81Var.set(4, Long.valueOf(j16));
        l81Var.set(1, i4.f235504a.a(6852));
        l81Var.set(5, Long.valueOf(j17));
        l81Var.set(6, str);
        l81Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        l81Var.set(8, np2.c.f(this.f338750n));
        l81Var.set(7, Integer.valueOf(i16));
        l81Var.set(3, msg);
        jSONObject.put("liveId", j16);
        jSONObject.put("objectId", j17);
        jSONObject.put(d4.COL_USERNAME, l81Var.getString(8));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l81Var;
        m81 m81Var = new m81();
        m81Var.set(0, new kd());
        kd kdVar = (kd) m81Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m81Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveacceptmicwithaudience";
        lVar.f66577d = 6852;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343934w;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343935x;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws JSONException, Resources.NotFoundException {
        jp1 jp1Var;
        k4 startUIC;
        l35 l35Var;
        ei0.v0 v0Var;
        String string = str;
        m81 resp = (m81) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343933v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + string + " thread=" + Thread.currentThread(), null);
        a aVar = this.f343932u;
        if (aVar != null) {
            i72.e eVar = (i72.e) aVar;
            StringBuilder sb6 = new StringBuilder("acceptLinkMic ");
            xd2.p pVar = eVar.f267714a;
            sb6.append(pVar.f422722d);
            sb6.append(' ');
            sb6.append(pVar.f422719a);
            sb6.append(" errCode:");
            sb6.append(i17);
            sb6.append(" errType:");
            sb6.append(i16);
            sb6.append(" errMsg:");
            sb6.append(string);
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", sb6.toString(), null);
            boolean z16 = true;
            i72.h hVar = eVar.f267715b;
            if (i17 == 0 && i16 == 0) {
                List list = ((zd2.p2) hVar.business(zd2.p2.class)).f443992v;
                kotlin.jvm.internal.o.d(list);
                ah0.v.F(list, new zd2.o2(pVar));
                list.add(pVar);
                com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "safeAddReportAudienceMicUserList , user = " + pVar, null);
                u8 u8Var = u8.f97112a;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 60L);
                if (pVar.f422723e == 1) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434102f, "", -1, -1);
                } else {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434103g, "", -1, -1);
                }
                qa2.s.f334078a.e(3, pVar.f422719a, "");
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                yc2.m2 m2Var = yc2.m2.f434115r;
                FinderContact finderContact = (FinderContact) eVar.f267716c.getCustom(0);
                String username = finderContact != null ? finderContact.getUsername() : null;
                y2[] y2VarArr = y2.f434704d;
                yc2.i2[] i2VarArr = yc2.i2.f433985d;
                h0Var.rd(m2Var, username, 2, 2);
                s9 s9Var = (s9) hVar.E3(s9.class);
                if (s9Var != null) {
                    ah0.v.V(new m9(s9Var, pVar.f422719a, 0));
                }
                md2.k4 k4Var = md2.k4.f304092a;
                String str2 = pVar.f422719a;
                if (str2 == null) {
                    str2 = "";
                }
                int iJ5 = ((zd2.v0) hVar.business(zd2.v0.class)).j5();
                xd2.p pVarV3 = ((zd2.d4) hVar.business(zd2.d4.class)).V3();
                if (k4Var.n3(str2, iJ5, false, pVarV3 != null ? pVarV3.f422724f : null) && (v0Var = nc.f334685c) != null) {
                    v0Var.H0(false);
                }
                com.tencent.mm.protobuf.g byteString = resp.getByteString(4);
                if (byteString != null) {
                    hx3 hx3Var = new hx3();
                    byte[] bArr = byteString.f181696a;
                    if (bArr != null) {
                        try {
                            hx3Var.parseFrom(bArr);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        }
                    }
                    na4 na4Var = hx3Var.f401125g;
                    if (na4Var != null && (l35Var = na4Var.f405538g) != null) {
                        int i18 = l35Var.f403718d * 60;
                        com.tencent.mm.sdk.platformtools.m2.j(pVar.F, "set payDuration : " + i18, null);
                        pVar.I = i18;
                    }
                }
                ((zd2.d4) hVar.business(zd2.d4.class)).x4(pVar);
                ((zd2.d4) hVar.business(zd2.d4.class)).f443702q.clear();
                s3 s3Var = (s3) hVar.E3(s3.class);
                if (s3Var != null) {
                    s3Var.C1();
                }
            } else {
                if (string != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    string = null;
                }
                if (i17 == -200074) {
                    Context contextB3 = hVar.B3();
                    if (string == null) {
                        string = hVar.B3().getResources().getString(R.string.dm7);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                    }
                    u7.makeText(contextB3, string, 0).show();
                } else {
                    Context contextB32 = hVar.B3();
                    if (string == null) {
                        string = hVar.B3().getResources().getString(R.string.lun);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                    }
                    u7.makeText(contextB32, string, 0).show();
                    zd2.x0 x0Var = (zd2.x0) hVar.business(zd2.x0.class);
                    long j16 = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onAnchorAcceptMicFail errCode: " + i17 + " errType: " + i16 + " liveId: " + j16, null);
                    u8 u8Var2 = u8.f97112a;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 62L);
                    ah0.z.a(np2.b.f313277b, "mic_anchorAcceptMicFail", false, null, null, false, false, new l8(i17, i16, j16), 60, null);
                }
                zb2.h.f443354a.c(pVar.f422724f);
                kc kcVar = hVar.f208501e;
                com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
                if (t1Var != null && (startUIC = t1Var.getStartUIC()) != null) {
                    k4.H(startUIC, eVar.f267714a, 1, false, false, i72.a.f267661d, 12, null);
                }
                List list2 = ((zd2.d4) hVar.business(zd2.d4.class)).A;
                kotlin.jvm.internal.o.f(list2, "<get-linkMicUserInfoList>(...)");
                String str3 = eVar.f267717d;
                ah0.v.F(list2, new i72.b(str3));
                List list3 = ((zd2.d4) hVar.business(zd2.d4.class)).f443698o;
                if (list3 != null) {
                    ah0.v.F(list3, new i72.c(str3));
                }
                pVar.f422730l = 0;
            }
            ah0.v.V(new i72.d(hVar));
        }
    }
}
