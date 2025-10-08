package wg1;

import bv4.m;
import bv4.n0;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.w6;
import gf5.c0;
import gf5.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.n8;
import oh3.g2;
import oh5.l;
import rn0.q;
import rn0.t;
import wq4.zk0;
import xn4.h0;
import xn4.w;
import yg1.n;

/* loaded from: classes7.dex */
public final class e implements b {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b8  */
    @Override // wg1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vg1.h a(long r31, com.tencent.mm.storage.i8 r33, wg1.a r34) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wg1.e.a(long, com.tencent.mm.storage.i8, wg1.a):vg1.h");
    }

    @Override // wg1.b
    public boolean b(i8 i8Var, d0 msgItem, c0 mediaInfo, vg1.c cVar) {
        LinkedList linkedList;
        Iterator it;
        LinkedList linkedList2;
        Iterator it5;
        String str;
        String str2;
        xn4.h hVar;
        String strH;
        w wVarK;
        Iterator it6;
        w wVar;
        HashMap map;
        String str3;
        StringBuilder sb6;
        LinkedList linkedList3;
        LinkedList linkedList4;
        String str4;
        String strH2;
        String str5;
        LinkedList linkedList5;
        Iterator it7;
        an4.b bVar;
        String str6;
        int i16;
        String str7;
        String str8;
        String str9;
        String str10;
        mn4.a aVar;
        zk0 zk0Var;
        int i17;
        an4.a aVar2;
        StringBuilder sb7;
        String str11;
        String str12;
        Iterator it8;
        an4.a aVar3;
        vg1.c cVar2;
        com.tencent.mm.pluginsdk.model.app.d dVar;
        i8 msg = i8Var;
        o.g(msg, "msg");
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        StringBuilder sb8 = new StringBuilder();
        String str13 = msgItem.f239127g;
        if (x8.K0(str13)) {
            m2.e("MicroMsg.RoamBackupItemAppMsg", "msg content is empty!!! msgType:" + msgItem.f239124d, null);
            n nVar = n.f436613a;
            String strV0 = i8Var.V0();
            o.f(strV0, "getTalker(...)");
            nVar.g("Restore", 0L, strV0, yg1.e.f436599q, nVar.d(msg));
            return false;
        }
        an4.a aVar4 = new an4.a();
        try {
            String content = msgItem.f239127g;
            o.f(content, "content");
            aVar4.fromXml(content);
            msg.g1(msgItem.f239127g);
            msg.setType(t0.p(q.u(str13)));
            int i18 = aVar4.f437858d;
            int integer = aVar4.getInteger(i18 + 6);
            String str14 = str13;
            String str15 = "getTalker(...)";
            String str16 = "toString(...)";
            String str17 = ";";
            LinkedList linkedList6 = mediaInfo.f238738e;
            String str18 = ", app type = ";
            LinkedList linkedList7 = mediaInfo.f238739f;
            LinkedList linkedList8 = mediaInfo.f238740g;
            if (integer != 19 && integer != 24) {
                StringBuilder sb9 = sb8;
                int i19 = 6;
                if (integer != 87) {
                    t tVar = new t();
                    tVar.field_appId = aVar4.getString(i18 + 0);
                    tVar.field_title = aVar4.getString(i18 + 2);
                    tVar.field_description = aVar4.getString(i18 + 3);
                    tVar.field_type = aVar4.getInteger(i18 + 6);
                    tVar.field_msgId = i8Var.getMsgId();
                    tVar.field_msgSvrId = i8Var.P0();
                    tVar.field_msgTalker = i8Var.V0();
                    o.d(cVar);
                    cVar.f381507g = tVar;
                    o.f(linkedList7, "getMediaType(...)");
                    Iterator it9 = linkedList7.iterator();
                    int i26 = 0;
                    while (it9.hasNext()) {
                        Object next = it9.next();
                        int i27 = i26 + 1;
                        if (i26 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        Integer num = (Integer) next;
                        if (num == null || num.intValue() != i19) {
                            int i28 = i26;
                            i17 = i18;
                            aVar2 = aVar4;
                            sb7 = sb9;
                            str11 = str16;
                            str12 = str17;
                            if (num != null && num.intValue() == 7) {
                                if (aVar2.m() == null) {
                                    m2.e("MicroMsg.RoamBackupItemAppMsg", "appMsg.appAttach is null", null);
                                } else {
                                    ym4.i iVarM = aVar2.m();
                                    o.d(iVarM);
                                    long jL = w6.l((String) linkedList8.get(i28));
                                    if (jL != 0) {
                                        com.tencent.mm.pluginsdk.model.app.e eVarJ = j();
                                        int i29 = iVarM.f437857d;
                                        it8 = it9;
                                        com.tencent.mm.pluginsdk.model.app.d dVarO0 = eVarJ.O0(iVarM.getString(i29 + 1));
                                        if (dVarO0 == null) {
                                            String str19 = str14;
                                            com.tencent.mm.pluginsdk.model.app.d dVarE = ig1.e.e(i8Var.getMsgId(), i8Var.V0(), str19);
                                            if (dVarE == null) {
                                                m2.e("MicroMsg.RoamBackupItemAppMsg", "getAppAttachInfoStg().getByMediaId is null! attachid[%s]", iVarM.getString(i29 + 1));
                                                cVar2 = cVar;
                                                str14 = str19;
                                                aVar3 = aVar2;
                                            } else {
                                                if (iVarM.getLong(i29 + 0) > 0 && jL > 0) {
                                                    if (jL >= iVarM.getLong(i29 + 0)) {
                                                        dVarE.field_status = 199L;
                                                    } else if (i8Var.J0() == 1) {
                                                        dVarE.field_status = 105L;
                                                    } else {
                                                        dVarE.field_status = 102L;
                                                    }
                                                }
                                                dVar = dVarE;
                                                str14 = str19;
                                                aVar3 = aVar2;
                                                cVar2 = cVar;
                                            }
                                        } else {
                                            long j16 = dVarO0.systemRowid;
                                            aVar3 = aVar2;
                                            cVar2 = cVar;
                                            cVar2.f381510j = j16;
                                            dVar = dVarO0;
                                        }
                                        dVar.field_offset = jL;
                                        dVar.field_totalLen = iVarM.getLong(i29 + 0);
                                        Object obj = linkedList8.get(i28);
                                        o.f(obj, "get(...)");
                                        String field_fileFullPath = dVar.field_fileFullPath;
                                        o.f(field_fileFullPath, "field_fileFullPath");
                                        f((String) obj, field_fileFullPath, "MicroMsg.RoamBackupItemAppMsg", Integer.valueOf(aVar3.getInteger(i17 + 6)));
                                        sb7.append(dVar.field_fileFullPath);
                                        sb7.append(str12);
                                        vg1.g gVar = vg1.g.f381517a;
                                        long jP0 = i8Var.P0();
                                        String string = sb7.toString();
                                        o.f(string, str11);
                                        gVar.j(jP0, string);
                                        cVar2.f381508h = dVar;
                                    }
                                }
                            }
                            msg = i8Var;
                            sb9 = sb7;
                            str17 = str12;
                            str16 = str11;
                            i26 = i27;
                            i18 = i17;
                            i19 = 6;
                            it9 = it8;
                            aVar4 = aVar3;
                        } else if (w6.l((String) linkedList8.get(i26)) > 0) {
                            String strE1 = o0.e1();
                            i17 = i18;
                            aVar2 = aVar4;
                            String strCa = ((y40.b) ((p53.t0) n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378984i, strE1, "th_", "", true, true);
                            msg.m1("THUMBNAIL_DIRPATH://th_" + strE1);
                            Object obj2 = linkedList8.get(i26);
                            o.f(obj2, "get(...)");
                            f((String) obj2, strCa, "MicroMsg.RoamBackupItemAppMsg", Integer.valueOf(aVar2.getInteger(i17 + 6)));
                            sb7 = sb9;
                            sb7.append(strCa);
                            str12 = str17;
                            sb7.append(str12);
                            vg1.g gVar2 = vg1.g.f381517a;
                            long jP02 = i8Var.P0();
                            String string2 = sb7.toString();
                            str11 = str16;
                            o.f(string2, str11);
                            gVar2.j(jP02, string2);
                        } else {
                            i17 = i18;
                            aVar2 = aVar4;
                            sb7 = sb9;
                            str11 = str16;
                            str12 = str17;
                        }
                        it8 = it9;
                        aVar3 = aVar2;
                        cVar2 = cVar;
                        msg = i8Var;
                        sb9 = sb7;
                        str17 = str12;
                        str16 = str11;
                        i26 = i27;
                        i18 = i17;
                        i19 = 6;
                        it9 = it8;
                        aVar4 = aVar3;
                    }
                } else {
                    String str20 = str17;
                    StringBuilder sb10 = new StringBuilder();
                    String content2 = msgItem.f239127g;
                    o.f(content2, "content");
                    String str21 = "";
                    String content3 = msgItem.f239127g;
                    o.f(content3, "content");
                    String strSubstring = content2.substring(0, wk5.n0.H(content3, '<', 0, false, 6, null));
                    o.f(strSubstring, "substring(...)");
                    sb10.append(strSubstring);
                    sb10.append(aVar4.p());
                    i8Var.g1(sb10.toString());
                    i8Var.y1(msgItem.f239127g);
                    i8Var.setMsgId(((k8) n8.b().v()).da(i8Var));
                    o.d(cVar);
                    cVar.f381509i = true;
                    an4.b bVar2 = new an4.b();
                    try {
                        c11.e.b(i8Var);
                        bVar2.fromXml(aVar4.k());
                        o.f(linkedList6, "getMediaId(...)");
                        Iterator it10 = linkedList6.iterator();
                        int i36 = 0;
                        while (it10.hasNext()) {
                            Object next2 = it10.next();
                            int i37 = i36 + 1;
                            if (i36 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            String str22 = (String) next2;
                            o.d(str22);
                            int iH = wk5.n0.H(str22, '.', 0, false, 6, null);
                            if (iH > 0) {
                                try {
                                    String strSubstring2 = str22.substring(iH + 1);
                                    o.f(strSubstring2, "substring(...)");
                                    Object obj3 = bVar2.k().get(Integer.parseInt(strSubstring2));
                                    o.f(obj3, "get(...)");
                                    aVar = (mn4.a) obj3;
                                    zk0Var = new zk0();
                                    it7 = it10;
                                } catch (Exception e16) {
                                    e = e16;
                                    it7 = it10;
                                }
                                try {
                                    zk0Var.h0(aVar.m());
                                    zk0Var.R0(aVar.o());
                                    zk0Var.l0(aVar.k());
                                    zk0Var.t0(aVar.getMd5());
                                    zk0Var.k0(aVar.p());
                                    Integer num2 = (Integer) linkedList7.get(i36);
                                    String strE = (num2 != null && num2.intValue() == 18) ? pp1.b.e(zk0Var) : pp1.b.c(zk0Var);
                                    Object obj4 = linkedList8.get(i36);
                                    o.f(obj4, "get(...)");
                                    o.d(strE);
                                    f((String) obj4, strE, "MicroMsg.RoamBackupItemAppMsg", Integer.valueOf(aVar4.getInteger(i18 + 6)));
                                    sb9.append(strE);
                                    sb9.append(str20);
                                    vg1.g gVar3 = vg1.g.f381517a;
                                    i16 = i37;
                                    try {
                                        long jP03 = i8Var.P0();
                                        String string3 = sb9.toString();
                                        str10 = str16;
                                        try {
                                            o.f(string3, str10);
                                            gVar3.j(jP03, string3);
                                            bVar = bVar2;
                                            str16 = str10;
                                            str6 = str20;
                                        } catch (Exception e17) {
                                            e = e17;
                                            m2.e("MicroMsg.RoamBackupItemAppMsg", "recover group notice data error", null);
                                            str7 = str21;
                                            m2.n("MicroMsg.RoamBackupItemAppMsg", e, str7, new Object[0]);
                                            n nVar2 = n.f436613a;
                                            String strV02 = i8Var.V0();
                                            str8 = str15;
                                            o.f(strV02, str8);
                                            yg1.e eVar = yg1.e.f436602t;
                                            bVar = bVar2;
                                            StringBuilder sb11 = new StringBuilder();
                                            str16 = str10;
                                            sb11.append(nVar2.d(i8Var));
                                            str9 = str18;
                                            sb11.append(str9);
                                            str6 = str20;
                                            sb11.append(aVar4.getInteger(i18 + 6));
                                            nVar2.g("Restore", 0L, strV02, eVar, sb11.toString());
                                            it10 = it7;
                                            i36 = i16;
                                            bVar2 = bVar;
                                            str18 = str9;
                                            str15 = str8;
                                            str21 = str7;
                                            str20 = str6;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        str10 = str16;
                                        m2.e("MicroMsg.RoamBackupItemAppMsg", "recover group notice data error", null);
                                        str7 = str21;
                                        m2.n("MicroMsg.RoamBackupItemAppMsg", e, str7, new Object[0]);
                                        n nVar22 = n.f436613a;
                                        String strV022 = i8Var.V0();
                                        str8 = str15;
                                        o.f(strV022, str8);
                                        yg1.e eVar2 = yg1.e.f436602t;
                                        bVar = bVar2;
                                        StringBuilder sb112 = new StringBuilder();
                                        str16 = str10;
                                        sb112.append(nVar22.d(i8Var));
                                        str9 = str18;
                                        sb112.append(str9);
                                        str6 = str20;
                                        sb112.append(aVar4.getInteger(i18 + 6));
                                        nVar22.g("Restore", 0L, strV022, eVar2, sb112.toString());
                                        it10 = it7;
                                        i36 = i16;
                                        bVar2 = bVar;
                                        str18 = str9;
                                        str15 = str8;
                                        str21 = str7;
                                        str20 = str6;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    i16 = i37;
                                    str10 = str16;
                                    m2.e("MicroMsg.RoamBackupItemAppMsg", "recover group notice data error", null);
                                    str7 = str21;
                                    m2.n("MicroMsg.RoamBackupItemAppMsg", e, str7, new Object[0]);
                                    n nVar222 = n.f436613a;
                                    String strV0222 = i8Var.V0();
                                    str8 = str15;
                                    o.f(strV0222, str8);
                                    yg1.e eVar22 = yg1.e.f436602t;
                                    bVar = bVar2;
                                    StringBuilder sb1122 = new StringBuilder();
                                    str16 = str10;
                                    sb1122.append(nVar222.d(i8Var));
                                    str9 = str18;
                                    sb1122.append(str9);
                                    str6 = str20;
                                    sb1122.append(aVar4.getInteger(i18 + 6));
                                    nVar222.g("Restore", 0L, strV0222, eVar22, sb1122.toString());
                                    it10 = it7;
                                    i36 = i16;
                                    bVar2 = bVar;
                                    str18 = str9;
                                    str15 = str8;
                                    str21 = str7;
                                    str20 = str6;
                                }
                            } else {
                                it7 = it10;
                                bVar = bVar2;
                                str6 = str20;
                                i16 = i37;
                            }
                            str7 = str21;
                            str8 = str15;
                            str9 = str18;
                            it10 = it7;
                            i36 = i16;
                            bVar2 = bVar;
                            str18 = str9;
                            str15 = str8;
                            str21 = str7;
                            str20 = str6;
                        }
                    } catch (Throwable th6) {
                        m2.e("MicroMsg.RoamBackupItemAppMsg", "parse groupNotice error!!! content:" + msgItem.f239127g + ", appMsg.announcement = " + aVar4.k() + ", e = " + th6.getMessage(), null);
                        ql3.f.INSTANCE.c(21019, 0, 0, -426, aVar4.k(), i8Var.j(), 0, aVar4.p());
                        n nVar3 = n.f436613a;
                        String strV03 = i8Var.V0();
                        o.f(strV03, str15);
                        nVar3.g("Restore", 0L, strV03, yg1.e.f436602t, nVar3.d(i8Var) + str18 + aVar4.getInteger(i18 + 6));
                        return false;
                    }
                }
                return true;
            }
            StringBuilder sb12 = sb8;
            String str23 = str18;
            String str24 = "substring(...)";
            String str25 = str16;
            LinkedList linkedList9 = linkedList7;
            msg.setMsgId(((k8) n8.b().v()).da(msg));
            o.d(cVar);
            cVar.f381509i = true;
            w wVar2 = new w();
            wVar2.fromXml(aVar4.o());
            HashMap map2 = new HashMap();
            o.f(linkedList6, "getMediaId(...)");
            Iterator it11 = linkedList6.iterator();
            int i38 = 0;
            while (it11.hasNext()) {
                Object next3 = it11.next();
                int i39 = i38 + 1;
                if (i38 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str26 = (String) next3;
                o.d(str26);
                int iH2 = wk5.n0.H(str26, '.', 0, false, 6, null);
                if (iH2 >= 0) {
                    it6 = it11;
                    String strSubstring3 = str26.substring(iH2 + 1);
                    o.f(strSubstring3, str24);
                    str3 = str24;
                    StringBuilder sb13 = sb12;
                    if (wk5.n0.y(strSubstring3, "_", false)) {
                        List listA0 = wk5.n0.a0(strSubstring3, new char[]{'_'}, false, 0, 6, null);
                        try {
                            ArrayList arrayList = (ArrayList) map2.get(Integer.valueOf(Integer.parseInt((String) listA0.get(0))));
                            if (arrayList != null) {
                                arrayList.add(new l(Integer.valueOf(Integer.parseInt((String) listA0.get(1))), Integer.valueOf(i38)));
                                linkedList5 = linkedList8;
                            } else {
                                Integer numValueOf = Integer.valueOf(Integer.parseInt((String) listA0.get(0)));
                                l[] lVarArr = new l[1];
                                linkedList5 = linkedList8;
                                try {
                                    lVarArr[0] = new l(Integer.valueOf(Integer.parseInt((String) listA0.get(1))), Integer.valueOf(i38));
                                    map2.put(numValueOf, ph5.c0.d(lVarArr));
                                } catch (Exception e26) {
                                    e = e26;
                                    m2.e("MicroMsg.RoamBackupItemAppMsg", "parse sub record data error", null);
                                    m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                    n nVar4 = n.f436613a;
                                    String strV04 = i8Var.V0();
                                    o.f(strV04, str15);
                                    nVar4.g("Restore", 0L, strV04, yg1.e.f436602t, nVar4.d(msg) + ", media = " + str26 + str23 + aVar4.getInteger(i18 + 6));
                                    wVar = wVar2;
                                    map = map2;
                                    linkedList4 = linkedList9;
                                    str4 = str25;
                                    sb6 = sb13;
                                    linkedList3 = linkedList5;
                                    linkedList9 = linkedList4;
                                    str25 = str4;
                                    linkedList8 = linkedList3;
                                    sb12 = sb6;
                                    i38 = i39;
                                    str24 = str3;
                                    it11 = it6;
                                    wVar2 = wVar;
                                    map2 = map;
                                }
                            }
                        } catch (Exception e27) {
                            e = e27;
                            linkedList5 = linkedList8;
                        }
                        wVar = wVar2;
                        map = map2;
                        linkedList4 = linkedList9;
                        str4 = str25;
                        sb6 = sb13;
                        linkedList3 = linkedList5;
                    } else {
                        LinkedList linkedList10 = linkedList8;
                        try {
                            Object obj5 = wVar2.k().get(Integer.parseInt(strSubstring3));
                            o.f(obj5, "get(...)");
                            xn4.h hVar2 = (xn4.h) obj5;
                            zk0 zk0Var2 = new zk0();
                            zk0Var2.h0(hVar2.getString(hVar2.f329097d + 3));
                            zk0Var2.k0(hVar2.getInteger(hVar2.f329097d + 2));
                            zk0Var2.R0(hVar2.getString(hVar2.f329097d + 0));
                            zk0Var2.l0(hVar2.p());
                            linkedList4 = linkedList9;
                            try {
                                Integer num3 = (Integer) linkedList4.get(i38);
                                if (num3 != null && num3.intValue() == 21) {
                                    wVar = wVar2;
                                    map = map2;
                                    strH2 = g2.H(zk0Var2, i8Var.V0(), i8Var.getMsgId(), 1);
                                } else {
                                    wVar = wVar2;
                                    map = map2;
                                    try {
                                        strH2 = g2.t(zk0Var2, i8Var.V0(), i8Var.getMsgId(), 1);
                                    } catch (Exception e28) {
                                        e = e28;
                                        str4 = str25;
                                        sb6 = sb13;
                                        linkedList3 = linkedList10;
                                        m2.e("MicroMsg.RoamBackupItemAppMsg", "recover note/record data error", null);
                                        m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                        n nVar5 = n.f436613a;
                                        String strV05 = i8Var.V0();
                                        o.f(strV05, str15);
                                        nVar5.g("Restore", 0L, strV05, yg1.e.f436602t, nVar5.d(msg) + ", media = " + str26 + str23 + aVar4.getInteger(i18 + 6));
                                        linkedList9 = linkedList4;
                                        str25 = str4;
                                        linkedList8 = linkedList3;
                                        sb12 = sb6;
                                        i38 = i39;
                                        str24 = str3;
                                        it11 = it6;
                                        wVar2 = wVar;
                                        map2 = map;
                                    }
                                }
                                linkedList3 = linkedList10;
                                try {
                                    Object obj6 = linkedList3.get(i38);
                                    o.f(obj6, "get(...)");
                                    o.d(strH2);
                                    f((String) obj6, strH2, "MicroMsg.RoamBackupItemAppMsg", Integer.valueOf(aVar4.getInteger(i18 + 6)));
                                    sb6 = sb13;
                                    try {
                                        sb6.append(strH2);
                                        str5 = str17;
                                    } catch (Exception e29) {
                                        e = e29;
                                    }
                                } catch (Exception e36) {
                                    e = e36;
                                    str4 = str25;
                                    sb6 = sb13;
                                }
                            } catch (Exception e37) {
                                e = e37;
                                wVar = wVar2;
                                map = map2;
                            }
                        } catch (Exception e38) {
                            e = e38;
                            wVar = wVar2;
                            map = map2;
                            linkedList4 = linkedList9;
                        }
                        try {
                            sb6.append(str5);
                            vg1.g gVar4 = vg1.g.f381517a;
                            long jP04 = i8Var.P0();
                            String string4 = sb6.toString();
                            str17 = str5;
                            str4 = str25;
                            try {
                                o.f(string4, str4);
                                gVar4.j(jP04, string4);
                            } catch (Exception e39) {
                                e = e39;
                                m2.e("MicroMsg.RoamBackupItemAppMsg", "recover note/record data error", null);
                                m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                n nVar52 = n.f436613a;
                                String strV052 = i8Var.V0();
                                o.f(strV052, str15);
                                nVar52.g("Restore", 0L, strV052, yg1.e.f436602t, nVar52.d(msg) + ", media = " + str26 + str23 + aVar4.getInteger(i18 + 6));
                                linkedList9 = linkedList4;
                                str25 = str4;
                                linkedList8 = linkedList3;
                                sb12 = sb6;
                                i38 = i39;
                                str24 = str3;
                                it11 = it6;
                                wVar2 = wVar;
                                map2 = map;
                            }
                        } catch (Exception e46) {
                            e = e46;
                            str17 = str5;
                            str4 = str25;
                            m2.e("MicroMsg.RoamBackupItemAppMsg", "recover note/record data error", null);
                            m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                            n nVar522 = n.f436613a;
                            String strV0522 = i8Var.V0();
                            o.f(strV0522, str15);
                            nVar522.g("Restore", 0L, strV0522, yg1.e.f436602t, nVar522.d(msg) + ", media = " + str26 + str23 + aVar4.getInteger(i18 + 6));
                            linkedList9 = linkedList4;
                            str25 = str4;
                            linkedList8 = linkedList3;
                            sb12 = sb6;
                            i38 = i39;
                            str24 = str3;
                            it11 = it6;
                            wVar2 = wVar;
                            map2 = map;
                        }
                    }
                } else {
                    it6 = it11;
                    wVar = wVar2;
                    map = map2;
                    str3 = str24;
                    sb6 = sb12;
                    linkedList3 = linkedList8;
                    linkedList4 = linkedList9;
                    str4 = str25;
                }
                linkedList9 = linkedList4;
                str25 = str4;
                linkedList8 = linkedList3;
                sb12 = sb6;
                i38 = i39;
                str24 = str3;
                it11 = it6;
                wVar2 = wVar;
                map2 = map;
            }
            w wVar3 = wVar2;
            HashMap map3 = map2;
            StringBuilder sb14 = sb12;
            LinkedList linkedList11 = linkedList8;
            LinkedList linkedList12 = linkedList9;
            String str27 = str25;
            Iterator it12 = map3.entrySet().iterator();
            while (it12.hasNext()) {
                Map.Entry entry = (Map.Entry) it12.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                ArrayList arrayList2 = (ArrayList) entry.getValue();
                h0 h0VarL = ((xn4.h) wVar3.k().get(iIntValue)).L();
                LinkedList linkedListK = (h0VarL == null || (wVarK = h0VarL.k()) == null) ? null : wVarK.k();
                if (linkedListK != null) {
                    Iterator it13 = arrayList2.iterator();
                    while (it13.hasNext()) {
                        l lVar = (l) it13.next();
                        int iIntValue2 = ((Number) lVar.f319907d).intValue();
                        int iIntValue3 = ((Number) lVar.f319908e).intValue();
                        try {
                            Object obj7 = linkedListK.get(iIntValue2);
                            o.f(obj7, "get(...)");
                            hVar = (xn4.h) obj7;
                            it = it12;
                        } catch (Exception e47) {
                            e = e47;
                            linkedList = linkedList12;
                            it = it12;
                        }
                        try {
                            zk0 zk0Var3 = new zk0();
                            linkedList2 = linkedListK;
                            try {
                                zk0Var3.h0(hVar.getString(hVar.f329097d + 3));
                                zk0Var3.k0(hVar.getInteger(hVar.f329097d + 2));
                                zk0Var3.R0(hVar.getString(hVar.f329097d + 0));
                                zk0Var3.l0(hVar.p());
                                Integer num4 = (Integer) linkedList12.get(iIntValue3);
                                if (num4 != null && num4.intValue() == 21) {
                                    try {
                                        it5 = it13;
                                        str = str23;
                                        try {
                                            linkedList = linkedList12;
                                            strH = g2.H(zk0Var3, i8Var.V0(), i8Var.getMsgId(), 1);
                                        } catch (Exception e48) {
                                            e = e48;
                                            linkedList = linkedList12;
                                            str2 = str17;
                                            m2.e("MicroMsg.RoamBackupItemAppMsg", "recover sub record data error", null);
                                            m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                            n nVar6 = n.f436613a;
                                            String strV06 = i8Var.V0();
                                            o.f(strV06, str15);
                                            yg1.e eVar3 = yg1.e.f436602t;
                                            StringBuilder sb15 = new StringBuilder();
                                            sb15.append(nVar6.d(msg));
                                            str23 = str;
                                            sb15.append(str23);
                                            str17 = str2;
                                            sb15.append(aVar4.getInteger(i18 + 6));
                                            nVar6.g("Restore", 0L, strV06, eVar3, sb15.toString());
                                            it12 = it;
                                            linkedListK = linkedList2;
                                            it13 = it5;
                                            linkedList12 = linkedList;
                                        }
                                    } catch (Exception e49) {
                                        e = e49;
                                        linkedList = linkedList12;
                                        it5 = it13;
                                        str = str23;
                                    }
                                } else {
                                    linkedList = linkedList12;
                                    it5 = it13;
                                    str = str23;
                                    try {
                                        strH = g2.t(zk0Var3, i8Var.V0(), i8Var.getMsgId(), 1);
                                    } catch (Exception e56) {
                                        e = e56;
                                        str2 = str17;
                                        m2.e("MicroMsg.RoamBackupItemAppMsg", "recover sub record data error", null);
                                        m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                        n nVar62 = n.f436613a;
                                        String strV062 = i8Var.V0();
                                        o.f(strV062, str15);
                                        yg1.e eVar32 = yg1.e.f436602t;
                                        StringBuilder sb152 = new StringBuilder();
                                        sb152.append(nVar62.d(msg));
                                        str23 = str;
                                        sb152.append(str23);
                                        str17 = str2;
                                        sb152.append(aVar4.getInteger(i18 + 6));
                                        nVar62.g("Restore", 0L, strV062, eVar32, sb152.toString());
                                        it12 = it;
                                        linkedListK = linkedList2;
                                        it13 = it5;
                                        linkedList12 = linkedList;
                                    }
                                }
                                Object obj8 = linkedList11.get(iIntValue3);
                                o.f(obj8, "get(...)");
                                String str28 = (String) obj8;
                                o.d(strH);
                                try {
                                    f(str28, strH, "MicroMsg.RoamBackupItemAppMsg", Integer.valueOf(aVar4.getInteger(i18 + 6)));
                                    sb14.append(strH);
                                    str2 = str17;
                                    try {
                                        sb14.append(str2);
                                        vg1.g gVar5 = vg1.g.f381517a;
                                        long jP05 = i8Var.P0();
                                        String string5 = sb14.toString();
                                        o.f(string5, str27);
                                        gVar5.j(jP05, string5);
                                        str17 = str2;
                                        str23 = str;
                                    } catch (Exception e57) {
                                        e = e57;
                                        m2.e("MicroMsg.RoamBackupItemAppMsg", "recover sub record data error", null);
                                        m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                        n nVar622 = n.f436613a;
                                        String strV0622 = i8Var.V0();
                                        o.f(strV0622, str15);
                                        yg1.e eVar322 = yg1.e.f436602t;
                                        StringBuilder sb1522 = new StringBuilder();
                                        sb1522.append(nVar622.d(msg));
                                        str23 = str;
                                        sb1522.append(str23);
                                        str17 = str2;
                                        sb1522.append(aVar4.getInteger(i18 + 6));
                                        nVar622.g("Restore", 0L, strV0622, eVar322, sb1522.toString());
                                        it12 = it;
                                        linkedListK = linkedList2;
                                        it13 = it5;
                                        linkedList12 = linkedList;
                                    }
                                } catch (Exception e58) {
                                    e = e58;
                                    str2 = str17;
                                    m2.e("MicroMsg.RoamBackupItemAppMsg", "recover sub record data error", null);
                                    m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                                    n nVar6222 = n.f436613a;
                                    String strV06222 = i8Var.V0();
                                    o.f(strV06222, str15);
                                    yg1.e eVar3222 = yg1.e.f436602t;
                                    StringBuilder sb15222 = new StringBuilder();
                                    sb15222.append(nVar6222.d(msg));
                                    str23 = str;
                                    sb15222.append(str23);
                                    str17 = str2;
                                    sb15222.append(aVar4.getInteger(i18 + 6));
                                    nVar6222.g("Restore", 0L, strV06222, eVar3222, sb15222.toString());
                                    it12 = it;
                                    linkedListK = linkedList2;
                                    it13 = it5;
                                    linkedList12 = linkedList;
                                }
                            } catch (Exception e59) {
                                e = e59;
                                linkedList = linkedList12;
                                it5 = it13;
                                str = str23;
                            }
                        } catch (Exception e66) {
                            e = e66;
                            linkedList = linkedList12;
                            linkedList2 = linkedListK;
                            it5 = it13;
                            str = str23;
                            str2 = str17;
                            m2.e("MicroMsg.RoamBackupItemAppMsg", "recover sub record data error", null);
                            m2.n("MicroMsg.RoamBackupItemAppMsg", e, "", new Object[0]);
                            n nVar62222 = n.f436613a;
                            String strV062222 = i8Var.V0();
                            o.f(strV062222, str15);
                            yg1.e eVar32222 = yg1.e.f436602t;
                            StringBuilder sb152222 = new StringBuilder();
                            sb152222.append(nVar62222.d(msg));
                            str23 = str;
                            sb152222.append(str23);
                            str17 = str2;
                            sb152222.append(aVar4.getInteger(i18 + 6));
                            nVar62222.g("Restore", 0L, strV062222, eVar32222, sb152222.toString());
                            it12 = it;
                            linkedListK = linkedList2;
                            it13 = it5;
                            linkedList12 = linkedList;
                        }
                        it12 = it;
                        linkedListK = linkedList2;
                        it13 = it5;
                        linkedList12 = linkedList;
                    }
                }
                it12 = it12;
                linkedList12 = linkedList12;
            }
            return true;
        } catch (Exception unused) {
            m2.e("MicroMsg.RoamBackupItemAppMsg", "parse msg content error!!! content:" + msgItem.f239127g, null);
            n nVar7 = n.f436613a;
            String strV07 = i8Var.V0();
            o.f(strV07, "getTalker(...)");
            nVar7.g("Restore", 0L, strV07, yg1.e.f436599q, nVar7.d(msg));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[LOOP:0: B:44:0x00e5->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0154 A[SYNTHETIC] */
    @Override // wg1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(com.tencent.mm.storage.i8 r19, long r20) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wg1.e.c(com.tencent.mm.storage.i8, long):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0641 A[Catch: Exception -> 0x0697, TRY_LEAVE, TryCatch #20 {Exception -> 0x0697, blocks: (B:160:0x0630, B:161:0x0639, B:163:0x0641), top: B:300:0x0630 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x068f  */
    @Override // wg1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(gf5.d0 r39, gf5.c0 r40, com.tencent.mm.storage.i8 r41) {
        /*
            Method dump skipped, instructions count: 2298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wg1.e.d(gf5.d0, gf5.c0, com.tencent.mm.storage.i8):boolean");
    }

    @Override // wg1.b
    public long g(i8 msg, String mediaId, int i16) {
        an4.a aVarN;
        w wVarK;
        LinkedList linkedListK;
        o.g(msg, "msg");
        o.g(mediaId, "mediaId");
        if (msg.getType() == 285212721 || msg.getType() == 1048625 || (aVarN = n(o(msg, m(msg)))) == null) {
            return 0L;
        }
        int i17 = aVarN.f437858d;
        if (6 == i16) {
            int i18 = i17 + 6;
            if (aVarN.getInteger(i18) == 24 || aVarN.getInteger(i18) == 19) {
                return 0L;
            }
            m mVarC = n0.c(p53.t0.class);
            o.f(mVarC, "getService(...)");
            return w6.l(p53.t0.P7((p53.t0) mVarC, msg, msg.I0(), false, 4, null));
        }
        int integer = aVarN.getInteger(i17 + 6);
        if (integer == 2) {
            if (7 == i16) {
                return w6.l(k(msg, aVarN));
            }
            return 0L;
        }
        int i19 = 0;
        if (integer != 19 && integer != 24) {
            if (integer != 87) {
                if ((integer == 6 || integer == 7) && 7 == i16) {
                    return w6.l(l(msg));
                }
                return 0L;
            }
            String strK = aVarN.k();
            an4.b bVar = new an4.b();
            bVar.fromXml(strK);
            for (Object obj : bVar.k()) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                mn4.a aVar = (mn4.a) obj;
                zk0 zk0Var = new zk0();
                zk0Var.h0(aVar.m());
                zk0Var.R0(aVar.o());
                zk0Var.l0(aVar.k());
                zk0Var.t0(aVar.getMd5());
                zk0Var.k0(aVar.p());
                if (18 == i16) {
                    if (o.b(vg1.d.f381512b.d(msg.P0(), i19), mediaId)) {
                        return w6.l(pp1.b.e(zk0Var));
                    }
                } else if (19 == i16 && o.b(vg1.d.f381512b.c(msg.P0(), i19), mediaId)) {
                    return w6.l(pp1.b.c(zk0Var));
                }
                i19 = i26;
            }
            return 0L;
        }
        if (x8.K0(aVarN.o())) {
            m2.e("MicroMsg.RoamBackupItemAppMsg", "recordInfo empty!!! msgId:" + msg.getMsgId(), null);
        } else {
            w wVar = new w();
            wVar.fromXml(aVarN.o());
            int i27 = 0;
            for (Object obj2 : wVar.k()) {
                int i28 = i27 + 1;
                if (i27 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xn4.h hVar = (xn4.h) obj2;
                if (hVar.getInteger(hVar.f329097d + 2) != 17) {
                    Long lI = i(msg, hVar, String.valueOf(i27), false, mediaId, i16);
                    if (lI != null) {
                        return lI.longValue();
                    }
                } else {
                    h0 h0VarL = hVar.L();
                    if (h0VarL != null && (wVarK = h0VarL.k()) != null && (linkedListK = wVarK.k()) != null) {
                        int i29 = 0;
                        for (Object obj3 : linkedListK) {
                            int i36 = i29 + 1;
                            if (i29 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            xn4.h hVar2 = (xn4.h) obj3;
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(i27);
                            sb6.append('_');
                            sb6.append(i29);
                            int i37 = i27;
                            Long lI2 = i(msg, hVar2, sb6.toString(), true, mediaId, i16);
                            if (lI2 != null) {
                                return lI2.longValue();
                            }
                            i29 = i36;
                            i27 = i37;
                        }
                    }
                }
                i27 = i28;
            }
        }
        return 0L;
    }

    public final void h(i8 i8Var, xn4.h hVar, String str, boolean z16, c0 c0Var, d0 d0Var) {
        zk0 zk0Var = new zk0();
        zk0Var.h0(hVar.getString(hVar.f329097d + 3));
        int i16 = hVar.f329097d;
        zk0Var.k0(hVar.getInteger(i16 + 2));
        zk0Var.R0(hVar.getString(i16 + 0));
        zk0Var.l0(hVar.p());
        zk0Var.g0(hVar.getString(i16 + 4));
        zk0Var.e0(hVar.getString(i16 + 8));
        String strH = g2.H(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
        String str2 = zk0Var.f416085h;
        if (str2 != null) {
            o.f(str2, "getCdnThumbUrl(...)");
            if (str2.length() > 0) {
                vg1.d dVar = vg1.d.f381511a;
                String strB = vg1.d.f381512b.b(i8Var.P0(), str);
                o.f(strB, "getFavThumbMediaID(...)");
                if (!w6.k(strH)) {
                    strH = "";
                }
                o.d(strH);
                vg1.i.a(c0Var, strB, 21, strH, d0Var);
            }
        }
        String strT = g2.t(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
        String str3 = zk0Var.f416107s;
        if (str3 != null) {
            o.f(str3, "getCdnDataUrl(...)");
            if (str3.length() > 0) {
                vg1.d dVar2 = vg1.d.f381511a;
                String strA = vg1.d.f381512b.a(i8Var.P0(), str);
                o.f(strA, "getFavMediaID(...)");
                int i17 = z16 ? 20 : 7;
                String str4 = w6.k(strT) ? strT : "";
                o.d(str4);
                vg1.i.a(c0Var, strA, i17, str4, d0Var);
            }
        }
    }

    public final Long i(i8 i8Var, xn4.h hVar, String str, boolean z16, String str2, int i16) {
        oh5.g gVarA = oh5.h.a(new c(hVar));
        if (i16 == 21) {
            vg1.d dVar = vg1.d.f381511a;
            if (o.b(vg1.d.f381512b.b(i8Var.P0(), str), str2)) {
                return Long.valueOf(w6.l(g2.H((zk0) ((oh5.n) gVarA).getValue(), i8Var.V0(), i8Var.getMsgId(), 1)));
            }
            return null;
        }
        if (!(z16 && i16 == 20) && (z16 || i16 != 7)) {
            return null;
        }
        vg1.d dVar2 = vg1.d.f381511a;
        if (o.b(vg1.d.f381512b.a(i8Var.P0(), str), str2)) {
            return Long.valueOf(w6.l(g2.t((zk0) ((oh5.n) gVarA).getValue(), i8Var.V0(), i8Var.getMsgId(), 1)));
        }
        return null;
    }

    public final com.tencent.mm.pluginsdk.model.app.e j() {
        com.tencent.mm.pluginsdk.model.app.e eVarA = ig1.f.f().e().a();
        o.f(eVarA, "getAppAttachInfoStg(...)");
        return eVarA;
    }

    public final String k(i8 i8Var, an4.a aVar) {
        ym4.i iVarM = aVar.m();
        if (!x8.K0(iVarM != null ? iVarM.getString(iVarM.f437857d + 1) : null)) {
            com.tencent.mm.pluginsdk.model.app.e eVarJ = j();
            ym4.i iVarM2 = aVar.m();
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = eVarJ.O0(iVarM2 != null ? iVarM2.getString(iVarM2.f437857d + 1) : null);
            if ((dVarO0 != null && dVarO0.y0()) || (i8Var.J0() == 1 && dVarO0 != null && dVarO0.field_isUpload)) {
                return dVarO0.field_fileFullPath;
            }
        }
        return null;
    }

    public final String l(i8 i8Var) {
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = j().R0(i8Var.getMsgId(), i8Var.V0());
        if (dVarR0 == null) {
            q qVarU = q.u(i8Var.j());
            com.tencent.mm.pluginsdk.model.app.d dVarG = t0.g(qVarU.f347459o);
            m2.j("MicroMsg.RoamBackupItemAppMsg", "Get attachment info from attach id(%s)", qVarU.f347459o);
            dVarR0 = dVarG;
        }
        if ((dVarR0 == null || !dVarR0.y0()) && !(i8Var.J0() == 1 && dVarR0 != null && dVarR0.field_isUpload)) {
            return null;
        }
        return dVarR0.field_fileFullPath;
    }

    public final String m(i8 i8Var) {
        if (i8Var.getType() == 1107296305) {
            String strQ0 = i8Var.Q0();
            o.d(strQ0);
            return strQ0;
        }
        String strJ = i8Var.j();
        o.d(strJ);
        return strJ;
    }

    public final an4.a n(String str) {
        an4.a aVar = new an4.a();
        try {
            aVar.fromXml(str);
            return aVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.RoamBackupItemAppMsg", e16, "parse content error!!! content:" + str, new Object[0]);
            return null;
        }
    }

    public final String o(i8 i8Var, String str) {
        int iH;
        if (i8Var.J0() != 1 && ig1.e.h(i8Var.V0()) && (iH = wk5.n0.H(str, ':', 0, false, 6, null)) != -1) {
            str = str.substring(iH + 1);
            o.f(str, "substring(...)");
        }
        boolean z16 = x8.f182599a;
        o.f(str, "processXml(...)");
        return str;
    }
}
