package wr;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import dl.jt;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.g9;
import nt0.n8;
import nt0.u6;

/* loaded from: classes7.dex */
public class g5 extends com.tencent.mm.sdk.event.n {
    public g5() {
        super(0);
    }

    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [dm.g, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v34 */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        Iterator it;
        jt jtVar;
        String str;
        String str2;
        String str3;
        int i16;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z16;
        int i17;
        WXMediaMessage wXMediaMessage;
        String str8;
        String str9;
        rn0.q qVar;
        String str10;
        rn0.q qVar2;
        com.tencent.mm.pluginsdk.model.app.d dVarA;
        WXMediaMessage wXMediaMessage2;
        boolean z17;
        String strB;
        SendAppMsgEvent sendAppMsgEvent = (SendAppMsgEvent) iEvent;
        n7 n7Var = n7.f50963f;
        ArrayList arrayListP1 = x8.P1(sendAppMsgEvent.f52091g.f213312d.split(","));
        jt jtVar2 = sendAppMsgEvent.f52091g;
        String str11 = jtVar2.f213325q;
        int size = arrayListP1.size();
        SparseIntArray sparseIntArray = b45.c1.f11997a;
        if (!TextUtils.isEmpty(str11)) {
            int iHashCode = str11.hashCode();
            SparseIntArray sparseIntArray2 = b45.c1.f11997a;
            synchronized (sparseIntArray2) {
                sparseIntArray2.put(iHashCode, Math.max(size, 1));
            }
        }
        Iterator it5 = arrayListP1.iterator();
        while (it5.hasNext()) {
            String str12 = (String) it5.next();
            if (x8.K0(jtVar2.f213316h)) {
                WXMediaMessage wXMediaMessage3 = jtVar2.f213309a;
                String str13 = jtVar2.f213310b;
                String str14 = jtVar2.f213311c;
                int i18 = jtVar2.f213313e;
                String str15 = jtVar2.f213314f;
                String str16 = jtVar2.f213315g;
                String str17 = jtVar2.f213317i;
                String str18 = jtVar2.f213318j;
                String str19 = jtVar2.f213319k;
                String str20 = jtVar2.f213320l;
                String str21 = jtVar2.f213325q;
                String str22 = jtVar2.f213326r;
                String str23 = jtVar2.f213321m;
                it = it5;
                String str24 = jtVar2.f213322n;
                String str25 = jtVar2.f213323o;
                String str26 = jtVar2.f213324p;
                jtVar = jtVar2;
                rn0.q qVar3 = new rn0.q();
                nt0.i2 i2VarC = nt0.k2.d().c(str21, true);
                if (i2VarC.a("hasFinderElement")) {
                    str2 = str22;
                    rn0.g gVar = new rn0.g();
                    str = str23;
                    gVar.f347274b = i2VarC.e("hasFinderElement", 0);
                    String strF = i2VarC.f("lastGMsgId", "");
                    if (strF == null) {
                        strF = "";
                    }
                    gVar.f347275c = strF;
                    qVar3.f(gVar);
                } else {
                    str = str23;
                    str2 = str22;
                }
                if (i2VarC.a("_DATA_CENTER_ITEM_SHOW_TYPE") || i2VarC.a("_DATA_CENTER_NEED_SHOW_SOURCE_INFO")) {
                    int iE = i2VarC.e("_DATA_CENTER_ITEM_SHOW_TYPE", -1);
                    str3 = str17;
                    String str27 = "_DATA_CENTER_COVER_URL";
                    i16 = i18;
                    if (iE != -1 || i2VarC.d("_DATA_CENTER_IS_MP_SHARE_VIDEO", false) || i2VarC.d("_DATA_CENTER_NEED_SHOW_SOURCE_INFO", false)) {
                        rn0.f fVar = new rn0.f();
                        fVar.f347255b = iE;
                        str4 = str14;
                        str5 = str13;
                        fVar.f347261h = i2VarC.e("_DATA_CENTER_IS_PAY_SUBSCRIBE", 0);
                        fVar.f347266m = i2VarC.d("_DATA_CENTER_NEED_SHOW_SOURCE_INFO", false) ? 1 : 0;
                        str6 = "_DATA_CENTER_VIDEO_PLAY_URL";
                        if (rn0.f.f(iE)) {
                            fVar.f347263j = i2VarC.f("_DATA_CENTER_VID", "");
                            str7 = "_DATA_CENTER_VID";
                            z16 = false;
                            fVar.f347256c = i2VarC.e("_DATA_CENTER_PUB_TIME", 0);
                            fVar.f347257d = i2VarC.e("_DATA_CENTER__DULATION", 0);
                            fVar.f347258e = i2VarC.e("_DATA_CENTER_VIDEO_WIDTH", 0);
                            fVar.f347259f = i2VarC.e("_DATA_CENTER_VIDEO_HEIGHT", 0);
                            fVar.f347262i = i2VarC.e("_DATA_CENTER_FUNC_FLAG", 0);
                            if (!i2VarC.f("_DATA_CENTER_BIZ_COVER_PIC_IMAGE_URL", "").isEmpty()) {
                                fVar.f347267n = i2VarC.f("_DATA_CENTER_BIZ_COVER_PIC_IMAGE_URL", "");
                                fVar.f347268o = i2VarC.e("_DATA_CENTER_BIZ_COVER_PIC_WIDTH", 0);
                                fVar.f347269p = i2VarC.e("_DATA_CENTER_BIZ_COVER_PIC_HEIGHT", 0);
                                fVar.f347271r = i2VarC.f("_DATA_CENTER_BIZ_IS_FINDER_CONTACT", "0");
                            }
                        } else {
                            str7 = "_DATA_CENTER_VID";
                            z16 = false;
                        }
                        if (i2VarC.d("_DATA_CENTER_IS_MP_SHARE_VIDEO", z16)) {
                            fVar.f347264k = true;
                            rn0.g1 g1Var = new rn0.g1();
                            fVar.f347265l = g1Var;
                            g1Var.f399823p = str15;
                            g1Var.f399824q = str16;
                            g1Var.f399816f = i2VarC.f(str7, "");
                            fVar.f347265l.f399815e = i2VarC.f(str6, "");
                            str27 = "_DATA_CENTER_COVER_URL";
                            fVar.f347265l.f399818h = i2VarC.f(str27, "");
                            str9 = str16;
                            fVar.f347265l.f399814d = i2VarC.f("_DATA_CENTER_VIDEO_MP_URL", "");
                            rn0.g1 g1Var2 = fVar.f347265l;
                            str8 = "_DATA_CENTER_VIDEO_MP_URL";
                            g1Var2.f399817g = wXMediaMessage3.title;
                            wXMediaMessage = wXMediaMessage3;
                            i17 = 0;
                            g1Var2.f399819i = i2VarC.e("_DATA_CENTER__DULATION", 0);
                            fVar.f347265l.f399820m = i2VarC.e("_DATA_CENTER_VIDEO_WIDTH", 0);
                            fVar.f347265l.f399821n = i2VarC.e("_DATA_CENTER_VIDEO_HEIGHT", 0);
                        } else {
                            str27 = "_DATA_CENTER_COVER_URL";
                            i17 = 0;
                            wXMediaMessage = wXMediaMessage3;
                            str8 = "_DATA_CENTER_VIDEO_MP_URL";
                            str9 = str16;
                        }
                        if (iE == 8 && !i2VarC.f("_DATA_CENTER_BIZ_COVER_PIC_IMAGE_URL", "").isEmpty()) {
                            fVar.f347267n = i2VarC.f("_DATA_CENTER_BIZ_COVER_PIC_IMAGE_URL", "");
                            fVar.f347268o = i2VarC.e("_DATA_CENTER_BIZ_COVER_PIC_WIDTH", i17);
                            fVar.f347269p = i2VarC.e("_DATA_CENTER_BIZ_COVER_PIC_HEIGHT", i17);
                            fVar.f347270q = i2VarC.e("_DATA_CENTER_BIZ_PIC_COUNT", i17);
                            fVar.f347271r = i2VarC.f("_DATA_CENTER_BIZ_IS_FINDER_CONTACT", "0");
                        }
                        rn0.q qVar4 = qVar3;
                        qVar4.f(fVar);
                        qVar = qVar4;
                    } else {
                        wXMediaMessage = wXMediaMessage3;
                        str8 = "_DATA_CENTER_VIDEO_MP_URL";
                        str5 = str13;
                        str4 = str14;
                        str9 = str16;
                        str6 = "_DATA_CENTER_VIDEO_PLAY_URL";
                        qVar = qVar3;
                    }
                    qVar.f347499y = i2VarC.f(str27, "");
                    str10 = str5;
                    qVar2 = qVar;
                } else {
                    wXMediaMessage = wXMediaMessage3;
                    str8 = "_DATA_CENTER_VIDEO_MP_URL";
                    str10 = str13;
                    str4 = str14;
                    i16 = i18;
                    str9 = str16;
                    str3 = str17;
                    str6 = "_DATA_CENTER_VIDEO_PLAY_URL";
                    qVar2 = qVar3;
                }
                qVar2.f347415d = str10;
                String str28 = str4;
                qVar2.G = str28;
                qVar2.f347471r = i16;
                qVar2.f347487v = str15;
                qVar2.f347491w = str9;
                qVar2.F1 = str3;
                qVar2.G1 = str18;
                qVar2.H1 = str19;
                qVar2.I1 = str20;
                String str29 = str;
                qVar2.J1 = str29;
                qVar2.V1 = str2;
                ?? r46 = 0;
                WXMediaMessage wXMediaMessage4 = wXMediaMessage;
                String strW = com.tencent.mm.pluginsdk.model.app.t0.w(qVar2, wXMediaMessage4, null, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", eo.k.c() + " content url:" + qVar2.f347439j + " lowUrl:" + qVar2.f347443k + " attachlen:" + qVar2.f347447l + " attachid:" + qVar2.f347459o + " attach file:" + strW + " webViewReqId: " + str29 + " msgSvrId: " + str24 + " talkerUsername: " + str25 + " snsLocalId: " + str26, null);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(System.currentTimeMillis());
                sb6.append("");
                String string = sb6.toString();
                if (x8.K0(strW)) {
                    dVarA = null;
                } else {
                    dVarA = com.tencent.mm.pluginsdk.model.app.t0.a(string, qVar2, strW);
                    if (dVarA == null) {
                        eo.k.a();
                    }
                    z17 = true;
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
                }
                i8 i8Var = new i8();
                if (dVarA != null) {
                    StringBuilder sb7 = new StringBuilder("");
                    wXMediaMessage2 = wXMediaMessage4;
                    sb7.append(dVarA.systemRowid);
                    qVar2.f347459o = sb7.toString();
                    if (qVar2.f347435i == 6 && x8.K0(qVar2.f347475s)) {
                        qVar2.f347475s = hu0.c3.Ka().d(dVarA.field_fileFullPath);
                    }
                    r46 = 0;
                } else {
                    wXMediaMessage2 = wXMediaMessage4;
                }
                i8Var.g1(rn0.q.t(qVar2, r46, r46));
                i8Var.C1(1);
                i8Var.G1(str12);
                i8Var.h1(g9.o(str12));
                i8Var.p1(1);
                i8Var.setType(com.tencent.mm.pluginsdk.model.app.t0.p(qVar2));
                String strAa = ((dv0.k1) ((r53.w3) bv4.n0.c(r53.w3.class))).aa(i8Var);
                if (!x8.K0(str26)) {
                    uv.f0 f0Var = (uv.f0) bv4.n0.c(uv.f0.class);
                    u6 u6Var = new u6();
                    u6Var.f314489d = str26;
                    strAa = ((tv.y) f0Var).ga(strAa, u6Var);
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
                } else if (!x8.K0(str24) && !x8.K0(str25)) {
                    strAa = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).fa(strAa, str24, str25);
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
                }
                if (!x8.K0(strAa)) {
                    i8Var.r3(strAa);
                }
                long jKa = ((k8) n8.b().v()).Ka(i8Var);
                eo.k.c();
                if (jKa < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + "insert msg failed :" + jKa, null);
                    eo.k.a();
                    z17 = true;
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", eo.k.a() + " new msg inserted to db , local id = " + jKa, null);
                    i8Var.setMsgId(jKa);
                    WXMediaMessage wXMediaMessage5 = wXMediaMessage2;
                    byte[] bArr = wXMediaMessage5.thumbData;
                    if (bArr != null && bArr.length > 0) {
                        int i19 = qVar2.f347435i;
                        boolean z18 = i19 == 2;
                        if (i19 == 68 && oy4.l.b(RepairerConfigMvvmItem_AskShare.class)) {
                            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                            strB = com.tencent.mm.modelimage.c2.ya().u6(i8Var, wXMediaMessage5.thumbData, Bitmap.CompressFormat.PNG, false, 480, 480);
                        } else {
                            strB = com.tencent.mm.pluginsdk.model.app.t0.B(i8Var, wXMediaMessage5.thumbData, z18, Bitmap.CompressFormat.PNG, false);
                        }
                        eo.k.c();
                        if (!x8.K0(strB)) {
                            sn0.f0 f0Var2 = sn0.g0.U0;
                            if (!f0Var2.c(v55.s0.b(i8Var.getType(), null))) {
                                i8Var.m1(strB);
                                f0Var2.s(i8Var.V0(), jKa, i8Var);
                            }
                        }
                    }
                    MsgRetransmitUI.G6(str12, Long.valueOf(jKa));
                    if (i8Var.P2()) {
                        String str30 = (String) rg0.j1.u().d().l(2, "");
                        aw0.t2 t2Var = new aw0.t2();
                        t2Var.f9980q = str12;
                        t2Var.f9982s = str30;
                        t2Var.f9973j = i8Var.getCreateTime();
                        t2Var.f9965c = i8Var.P0();
                        t2Var.f9986w = i8Var.j();
                        t2Var.q(i2VarC.f(str6, ""), i2VarC.e("_DATA_CENTER__DULATION", 0), wXMediaMessage5.title, i2VarC.f(str8, ""), "", "", "");
                        t2Var.E.f411254i = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ya(i8Var, v55.w.f378984i, i8Var.I0());
                        String strH = t2Var.h();
                        rj.l lVar = aw0.u2.f10015c;
                        String strA = aw0.a3.a(strH);
                        if (sn0.g0.U0.i()) {
                            i8Var.m1(strA);
                        }
                        t2Var.f9977n = i8Var.getMsgId();
                        t2Var.n(i8Var.V0());
                        t2Var.f9961a = strA;
                        t2Var.p(111);
                        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                        aw0.m2.ya().u(t2Var);
                    }
                    rn0.t tVar = new rn0.t();
                    tVar.field_xml = i8Var.j();
                    tVar.field_title = wXMediaMessage5.title;
                    tVar.field_type = wXMediaMessage5.mediaObject.type();
                    tVar.field_description = wXMediaMessage5.description;
                    tVar.field_msgId = jKa;
                    tVar.field_source = str28;
                    tVar.field_msgSvrId = i8Var.P0();
                    tVar.field_msgTalker = i8Var.V0();
                    com.tencent.mm.pluginsdk.model.app.l5.sa().insert(tVar);
                    if (dVarA != null) {
                        dVarA.field_msgInfoId = jKa;
                        dVarA.field_msgInfoTalker = i8Var.V0();
                        z17 = true;
                        com.tencent.mm.pluginsdk.model.app.t0.m(true);
                        dVarA.field_status = 101;
                        com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarA, new String[0]);
                        com.tencent.mm.pluginsdk.model.app.t0.R(i8Var, dVarA, com.tencent.mm.pluginsdk.model.app.t0.n(str24, str25));
                    } else {
                        z17 = true;
                        com.tencent.mm.pluginsdk.model.app.l5.ma().getClass();
                        n8.e().g(new com.tencent.mm.pluginsdk.model.app.x3(str12, jKa, str21, null));
                    }
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
                }
            } else {
                com.tencent.mm.pluginsdk.model.app.t0.F(jtVar2.f213309a, jtVar2.f213310b, jtVar2.f213311c, str12, jtVar2.f213313e, jtVar2.f213316h, null, 0, null, null, jtVar2.f213321m, jtVar2.f213322n, jtVar2.f213323o, jtVar2.f213324p);
                ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
                jtVar = jtVar2;
                it = it5;
                z17 = true;
            }
            it5 = it;
            jtVar2 = jtVar;
        }
        return false;
    }
}
