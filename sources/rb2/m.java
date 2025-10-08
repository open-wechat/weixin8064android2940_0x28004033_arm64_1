package rb2;

import com.tencent.mm.autogen.events.CreateLiveEvent;
import com.tencent.mm.autogen.mmdata.rpt.AndroidFinderLivePostReportStruct;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import dl.p3;
import g32.i4;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.g3;
import md2.j4;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.e4;
import qb2.nc;
import wq4.al2;
import wq4.bh1;
import wq4.df1;
import wq4.dv0;
import wq4.ev0;
import wq4.hs6;
import wq4.hu1;
import wq4.i35;
import wq4.iz3;
import wq4.jp1;
import wq4.k52;
import wq4.kd;
import wq4.l35;
import wq4.nh5;
import wq4.o17;
import wq4.o60;
import wq4.oh5;
import wq4.rq0;
import wq4.s62;

/* loaded from: classes3.dex */
public final class m extends y {
    public final JSONObject A;

    /* renamed from: u, reason: collision with root package name */
    public final bh1 f344008u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f344009v;

    /* renamed from: w, reason: collision with root package name */
    public final String f344010w;

    /* renamed from: x, reason: collision with root package name */
    public final l f344011x;

    /* renamed from: y, reason: collision with root package name */
    public final dv0 f344012y;

    /* renamed from: z, reason: collision with root package name */
    public final JSONObject f344013z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public m(String str, FinderObjectDesc finderObjectDesc, com.tencent.mm.protobuf.g gVar, k52 k52Var, int i16, int i17, LinkedList visibilityList, LinkedList visibilityRoomList, LinkedList visibilityUserList, LinkedList luckyMoneyChatroomList, String str2, String str3, int i18, o17 o17Var, bh1 bh1Var, boolean z16, byte[] bArr, int i19, al2 al2Var, iz3 iz3Var, Boolean bool, int i26, long j16, hu1 hu1Var, int i27, int i28, l35 l35Var, o60 o60Var, l callback, int i29, kotlin.jvm.internal.i iVar) throws JSONException {
        byte[] bytes;
        int i36;
        com.tencent.mm.protobuf.g gVar2;
        int i37;
        String string;
        k52 k52Var2;
        byte[] bArr2;
        int i38;
        LinkedList list;
        super(null, 1, null);
        com.tencent.mm.protobuf.g gVar3 = (i29 & 4) != 0 ? null : gVar;
        int i39 = (i29 & 32) != 0 ? 0 : i17;
        o17 o17Var2 = (i29 & 8192) != 0 ? null : o17Var;
        bh1 bh1Var2 = (i29 & 16384) != 0 ? null : bh1Var;
        ?? r152 = (32768 & i29) != 0 ? 0 : z16;
        byte[] bArr3 = (i29 & 65536) != 0 ? null : bArr;
        al2 al2Var2 = (i29 & 262144) != 0 ? null : al2Var;
        int i46 = (i29 & 2097152) != 0 ? 0 : i26;
        int i47 = (i29 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? 0 : i27;
        int i48 = (i29 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0 : i28;
        l35 l35Var2 = (i29 & 67108864) != 0 ? null : l35Var;
        o60 o60Var2 = (i29 & 134217728) != 0 ? o60.CREATELIVEPAGEMODE_DEFAULT_MODE : o60Var;
        kotlin.jvm.internal.o.g(visibilityList, "visibilityList");
        kotlin.jvm.internal.o.g(visibilityRoomList, "visibilityRoomList");
        kotlin.jvm.internal.o.g(visibilityUserList, "visibilityUserList");
        kotlin.jvm.internal.o.g(luckyMoneyChatroomList, "luckyMoneyChatroomList");
        kotlin.jvm.internal.o.g(callback, "callback");
        o60 o60Var3 = o60Var2;
        this.f344008u = bh1Var2;
        this.f344009v = r152;
        this.f344010w = "Finder.CgiFinderCreateLive";
        this.f344011x = callback;
        dv0 dv0Var = new dv0();
        this.f344012y = dv0Var;
        this.f344013z = new JSONObject();
        this.A = new JSONObject();
        dv0Var.f397653d = i4.f235504a.b(3686, al2Var2);
        dv0Var.K = j4.d(j4.f304079a, null, null, 3, null);
        dv0Var.f397655f = finderObjectDesc;
        dv0Var.f397660n = gVar3;
        StringBuilder sb6 = new StringBuilder();
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        sb6.append(rj.k.g(bytes));
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        dv0Var.f397656g = sb6.toString();
        dv0Var.f397654e = str;
        dv0Var.f397662p = k52Var;
        dv0Var.U = l35Var2;
        if (!k4.f304092a.O1((hu1Var != null ? hu1Var.getInteger(0) : 0) == 3)) {
            dv0Var.M = i39;
            dv0Var.f397663q = i16;
            dv0Var.f397664r = visibilityList;
            dv0Var.f397666t = visibilityRoomList;
            dv0Var.f397667u = visibilityUserList;
        }
        dv0Var.f397665s = luckyMoneyChatroomList;
        dv0Var.I = str2;
        dv0Var.S = i47;
        dv0Var.f397668v = str3;
        dv0Var.f397659m = i18;
        dv0Var.C = o17Var2;
        dv0Var.G = r152;
        byte[] bArr4 = bArr3;
        if (bArr4 != null) {
            i36 = 0;
            gVar2 = new com.tencent.mm.protobuf.g(bArr4, 0, bArr4.length);
        } else {
            i36 = 0;
            gVar2 = null;
        }
        dv0Var.F = gVar2;
        dv0Var.f397652J = i19;
        dv0Var.P = i46;
        if (bh1Var2 != null) {
            int integer = bh1Var2.getInteger(i36);
            if (integer == 2 || integer == 8 || integer == 16) {
                dv0Var.f397669w = bh1Var2.getInteger(0);
                dv0Var.f397670x = bh1Var2.getInteger(1);
                s62 s62Var = (s62) bh1Var2.getCustom(2);
                dv0Var.f397672z = s62Var != null ? s62Var.getList(0) : null;
                s62 s62Var2 = (s62) bh1Var2.getCustom(2);
                dv0Var.A = s62Var2 != null ? s62Var2.getList(1) : null;
                s62 s62Var3 = (s62) bh1Var2.getCustom(2);
                if (s62Var3 == null || (list = s62Var3.getList(3)) == null) {
                    i38 = 0;
                } else {
                    ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((df1) it.next()).getString(0));
                    }
                    i38 = 0;
                    dv0Var.E = new LinkedList(arrayList);
                }
                dv0 dv0Var2 = this.f344012y;
                dv0Var2.f397663q = i38;
                dv0Var2.L = (i35) this.f344008u.getCustom(3);
            }
        }
        this.f344012y.N = (j4.f304079a.F(k4.f304092a.T1(hu1Var)) && kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) ? 1 : 0;
        this.f344012y.Q = j16;
        try {
            this.A.put(d4.COL_USERNAME, str);
            this.A.put(ClientInfoTable.Columns.CLIENTID, this.f344012y.f397656g);
            JSONObject jSONObject = this.A;
            k52 k52Var3 = this.f344012y.f397662p;
            jSONObject.put("tagId", k52Var3 != null ? Integer.valueOf(k52Var3.getInteger(0)) : null);
            JSONObject jSONObject2 = this.A;
            k52 k52Var4 = this.f344012y.f397662p;
            jSONObject2.put("tagName", k52Var4 != null ? k52Var4.getString(1) : null);
            this.A.put("visibilityMode", this.f344012y.f397663q);
            this.A.put("beautyData", qb2.b.f334173a.a());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f344010w, e16.toString(), null);
        }
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(xc3.r.INSTANCE.l());
        hs6Var.f401007f = nh5Var;
        rq0 rq0Var = this.f344012y.f397653d;
        if (rq0Var != null) {
            rq0Var.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
        }
        yo3.l.INSTANCE.b(540999692);
        dv0 dv0Var3 = this.f344012y;
        dv0Var3.H = iz3Var;
        dv0Var3.R = hu1Var;
        dv0Var3.T = i48;
        dv0Var3.V = o60Var3 != null ? o60Var3.f406326d : 0;
        zd2.z0 z0Var = (zd2.z0) nc.f334681a.i(zd2.z0.class);
        if (z0Var != null && (bArr2 = z0Var.f444375v) != null) {
            this.f344012y.W = new com.tencent.mm.protobuf.g(bArr2, 0, bArr2.length);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        dv0 dv0Var4 = this.f344012y;
        lVar.f66574a = dv0Var4;
        ev0 ev0Var = new ev0();
        ev0Var.set(0, new kd());
        kd kdVar = (kd) ev0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ev0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreatelive";
        lVar.f66577d = 3686;
        k(lVar.a());
        StringBuilder sb7 = new StringBuilder("CgiFinderCreateLive init ");
        sb7.append(dv0Var4.f397656g);
        sb7.append(',');
        sb7.append(dv0Var4.f397654e);
        sb7.append(", liveEntranceType:");
        sb7.append(dv0Var4.f397652J);
        sb7.append(", ");
        sb7.append(dv0Var4.f397655f);
        sb7.append(", tag:[");
        k52 k52Var5 = dv0Var4.f397662p;
        if (k52Var5 != null) {
            i37 = 1;
            string = k52Var5.getString(1);
        } else {
            i37 = 1;
            string = null;
        }
        sb7.append(string);
        sb7.append('-');
        k52 k52Var6 = dv0Var4.f397662p;
        sb7.append((k52Var6 == null || (k52Var2 = (k52) k52Var6.getCustom(3)) == null) ? null : k52Var2.getString(i37));
        sb7.append("], visibility_mode:");
        sb7.append(dv0Var4.f397663q);
        sb7.append(", visible_username_list:");
        sb7.append(dv0Var4.f397667u);
        sb7.append(", visibility_file_id_list:");
        sb7.append(dv0Var4.f397664r);
        sb7.append(", visible_chatroom_id_list:");
        sb7.append(dv0Var4.f397666t);
        sb7.append(", luckyMoneyChatroom:");
        sb7.append(dv0Var4.f397665s);
        sb7.append(", gameAppId:");
        sb7.append(dv0Var4.f397668v);
        sb7.append(", gameVersionType:");
        o17 o17Var3 = dv0Var4.C;
        sb7.append(o17Var3 != null ? Integer.valueOf(o17Var3.getInteger(0)) : null);
        sb7.append(", scene:");
        sb7.append(dv0Var4.f397659m);
        sb7.append(",liveChargePost:[");
        sb7.append(qd2.a.f335566a.k(this.f344008u));
        sb7.append("], acknowledgeSpamMsg:");
        sb7.append(this.f344009v);
        com.tencent.mm.sdk.platformtools.m2.j(this.f344010w, sb7.toString(), null);
        dv0 req = this.f344012y;
        kotlin.jvm.internal.o.g(req, "req");
        String string2 = req.toJSON().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        String strR = wk5.i0.r(string2, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostReporter", "[reportCreateLive] data = ".concat(strR), null);
        AndroidFinderLivePostReportStruct androidFinderLivePostReportStruct = new AndroidFinderLivePostReportStruct();
        androidFinderLivePostReportStruct.p("createLive");
        androidFinderLivePostReportStruct.q(strR);
        androidFinderLivePostReportStruct.k();
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f344013z;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.A;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        FinderContact contact;
        ev0 resp = (ev0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344010w;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "CgiFinderCreateLive result:" + ah0.b0.g(resp), null);
            FinderObject finderObject = (FinderObject) resp.getCustom(1);
            if (finderObject != null && (contact = finderObject.getContact()) != null) {
                b32.g.m(b32.h.f11556a, contact, false, 2, null);
            }
        }
        qb2.u0 u0Var = (qb2.u0) this.f344011x;
        u0Var.getClass();
        e4 e4Var = u0Var.f334965a;
        boolean zM3 = ((zd2.x0) e4Var.l(zd2.x0.class)).M3();
        String str4 = e4Var.f334293d;
        if (!zM3 && !((zd2.v0) e4Var.l(zd2.v0.class)).T4()) {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "current live status " + ((zd2.v0) e4Var.l(zd2.v0.class)).X1 + " is illegal", null);
            return;
        }
        di5.u uVar = u0Var.f334966b;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "launch live room failed", null);
            if (i17 != -200008) {
                if (uVar != null) {
                    Boolean bool = Boolean.FALSE;
                    uVar.K(bool, bool, "", Integer.valueOf(i16), Integer.valueOf(i17), str == null ? "" : str, resp);
                    return;
                }
                return;
            }
            if (uVar != null) {
                Boolean bool2 = Boolean.FALSE;
                Boolean bool3 = Boolean.TRUE;
                String string = resp.getString(2);
                uVar.K(bool2, bool3, string == null ? "" : string, Integer.valueOf(i16), Integer.valueOf(i17), str == null ? "" : str, resp);
                return;
            }
            return;
        }
        FinderObject finderObject2 = (FinderObject) resp.getCustom(1);
        jp1 liveInfo = finderObject2 != null ? finderObject2.getLiveInfo() : null;
        zd2.x0 x0Var = (zd2.x0) e4Var.l(zd2.x0.class);
        if (liveInfo == null) {
            liveInfo = new jp1();
        }
        x0Var.X3(liveInfo);
        ((zd2.v0) e4Var.l(zd2.v0.class)).Y5((FinderObject) resp.getCustom(1));
        zd2.x0 x0Var2 = (zd2.x0) e4Var.l(zd2.x0.class);
        FinderObject finderObject3 = (FinderObject) resp.getCustom(1);
        x0Var2.c4(finderObject3 != null ? finderObject3.getId() : 0L);
        zd2.x0 x0Var3 = (zd2.x0) e4Var.l(zd2.x0.class);
        FinderObject finderObject4 = (FinderObject) resp.getCustom(1);
        String objectNonceId = finderObject4 != null ? finderObject4.getObjectNonceId() : null;
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        x0Var3.f444321u = objectNonceId;
        ((zd2.l1) e4Var.l(zd2.l1.class)).E3((hu1) ((g3) ((zd2.z0) e4Var.l(zd2.z0.class)).f444362f).getValue());
        CreateLiveEvent createLiveEvent = new CreateLiveEvent();
        FinderObject finderObject5 = (FinderObject) resp.getCustom(1);
        p3 p3Var = createLiveEvent.f51423g;
        p3Var.f213811a = finderObject5;
        p3Var.f213812b = ((zd2.l1) e4Var.l(zd2.l1.class)).f443920y;
        createLiveEvent.e();
        if (uVar != null) {
            uVar.K(Boolean.TRUE, Boolean.FALSE, "", Integer.valueOf(i16), Integer.valueOf(i17), str == null ? "" : str, resp);
        }
    }
}
