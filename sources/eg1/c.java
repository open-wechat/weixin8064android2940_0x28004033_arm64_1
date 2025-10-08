package eg1;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.events.QueryRecordMsgMediaListEvent;
import com.tencent.mm.plugin.announcement.w;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dg1.i;
import dl.gp;
import dl.hp;
import java.util.HashMap;
import java.util.LinkedList;
import rn0.k0;
import rn0.q;
import rn0.q0;
import rn0.t;
import wq4.gc;
import wq4.oh5;
import zf1.l;

/* loaded from: classes7.dex */
public class c implements i {
    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) {
        if (i8Var.C2()) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "complementMediaFile, msg.isClean", null);
            return false;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ig1.f.f().e().a().R0(i8Var.getMsgId(), i8Var.V0());
        if (dVarR0 == null) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "appAttachInfo == null", null);
            return false;
        }
        String strX = l.x(gcVar, 7, null);
        if (x8.K0(strX)) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "mediaId == null", null);
            return false;
        }
        m2.j("MicroMsg.FastBackupItemAppMsg", "recoverComplementMediaFile, mediaId = " + strX + ", fullPath = " + dVarR0.field_fileFullPath, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l.o(strX));
        sb6.append(strX);
        String string = sb6.toString();
        if (dVarR0.field_status != 199 || w6.l(dVarR0.field_fileFullPath) != 0) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "complementMediaFile, appAttachPath = " + string, null);
            return false;
        }
        w6.x(string, dVarR0.field_fileFullPath);
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(dVarR0.field_fileFullPath, 6, null, null);
        return true;
    }

    @Override // dg1.i
    public int b(String str, gc gcVar, i8 i8Var, dg1.a aVar) {
        int iB;
        StringBuilder sb6 = new StringBuilder();
        String str2 = gcVar.f399769f.f406577d;
        String strTrim = gcVar.f399771h.f406577d;
        if (strTrim == null) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "recover xml == null", null);
            return 0;
        }
        i8Var.g1(strTrim);
        if (i8Var.J0() != 1 && ig1.e.h(str2) && (iB = ig1.e.b(gcVar.f399771h.f406577d)) != -1) {
            strTrim = (gcVar.f399771h.f406577d + " ").substring(iB + 2).trim();
        }
        boolean z16 = x8.f182599a;
        q qVarU = q.u(strTrim);
        if (qVarU == null) {
            m2.e("MicroMsg.FastBackupItemAppMsg", "parse app message failed, insert failed", null);
            return 0;
        }
        int i16 = qVarU.f347435i;
        if (i16 == 2000 || i16 == 2011) {
            i8Var.setType(419430449);
            return 1;
        }
        if (i16 == 2001) {
            i8Var.setType(436207665);
            return 1;
        }
        if (i16 == 115) {
            i8Var.setType(-2130706383);
            return 1;
        }
        if (i16 == 19 || i16 == 24) {
            i8Var.setType(t0.p(qVarU));
            i8Var.setMsgId(((k8) ig1.f.f().e().g()).da(i8Var));
            aVar.f211092j = true;
            QueryRecordMsgMediaListEvent queryRecordMsgMediaListEvent = new QueryRecordMsgMediaListEvent();
            String str3 = qVarU.f347428g0;
            gp gpVar = queryRecordMsgMediaListEvent.f51985g;
            gpVar.f212949a = str3;
            gpVar.f212950b = i8Var.getMsgId();
            gpVar.f212951c = i8Var.V0();
            queryRecordMsgMediaListEvent.e();
            String[] strArrSplit = queryRecordMsgMediaListEvent.f51986h.f213059a.split(":");
            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                String strX = l.x(gcVar, 7, "." + i17);
                if (!x8.K0(strX)) {
                    w6.x(l.o(strX) + strX, strArrSplit[i17]);
                    sb6.append(strArrSplit[i17]);
                    sb6.append(";");
                    dg1.c.a(i8Var.P0(), sb6.toString());
                    ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(strArrSplit[i17], 19, null, null);
                    String str4 = strArrSplit[i17];
                }
            }
            return 1;
        }
        if (i16 == 87) {
            i8Var.setType(t0.p(qVarU));
            i8Var.y1(i8Var.V1());
            i8Var.r3(gcVar.f399774n);
            i8Var.setMsgId(((k8) ig1.f.f().e().g()).da(i8Var));
            aVar.f211092j = true;
            c11.e.b(i8Var);
            String[] strArrDa = ((w) ((b11.e) n0.c(b11.e.class))).da(i8Var, ((tn0.d) qVarU.x(tn0.d.class)).f365974c);
            for (int i18 = 0; i18 < strArrDa.length; i18++) {
                String strX2 = l.x(gcVar, 7, "_fav." + i18);
                if (!x8.K0(strX2)) {
                    w6.x(l.o(strX2) + strX2, strArrDa[i18]);
                    sb6.append(strArrDa[i18]);
                    sb6.append(";");
                    dg1.c.a(i8Var.P0(), sb6.toString());
                }
            }
            return 1;
        }
        m mVar = new m();
        mVar.field_appId = qVarU.f347415d;
        ig1.d dVarE = ig1.f.f().e();
        if (dVarE.f269902o == 0) {
            throw new nt0.c();
        }
        if (dVarE.f269898k.get(mVar, new String[0]) && mVar.field_appVersion < qVarU.F) {
            ig1.c cVarD = ig1.f.f().d();
            cVarD.f269886a.add(new ig1.b(cVarD, 1, qVarU.f347415d));
        }
        i8Var.setType(t0.p(qVarU));
        byte[] bArrZ = l.z(gcVar, 6);
        if (bArrZ != null && i8Var.getMsgId() == 0) {
            String strR0 = ig1.f.f().e().f().R0(i8Var, bArrZ);
            if (!x8.K0(strR0)) {
                i8Var.m1(strR0);
            }
        }
        String strX3 = l.x(gcVar, 8, null);
        int iY = l.y(gcVar, 8);
        if (x8.K0(strX3)) {
            strX3 = l.x(gcVar, 7, null);
            iY = l.y(gcVar, 7);
        }
        String str5 = l.o(strX3) + strX3;
        t tVar = new t();
        qVarU.j(tVar);
        tVar.field_msgId = i8Var.getMsgId();
        tVar.field_msgSvrId = i8Var.P0();
        tVar.field_msgTalker = i8Var.V0();
        aVar.f211091i = tVar;
        m2.j("MicroMsg.FastBackupItemAppMsg", "recover AppAttachInfo mediaId = " + strX3, null);
        if (x8.K0(strX3)) {
            return 1;
        }
        i8 i8VarH2 = ((k8) ig1.f.f().e().g()).H2(str.equals(gcVar.f399769f.f406577d) ? gcVar.f399770g.f406577d : gcVar.f399769f.f406577d, gcVar.f399782v);
        com.tencent.mm.pluginsdk.model.app.d dVarO0 = ig1.f.f().e().a().O0(qVarU.f347459o);
        if (dVarO0 == null) {
            m2.j("MicroMsg.FastBackupItemAppMsg", "recover AppAttachInfo is null.", null);
            dVarO0 = ig1.e.e(i8VarH2.getMsgId(), i8VarH2.V0(), strTrim);
            if (dVarO0 == null) {
                m2.e("MicroMsg.FastBackupItemAppMsg", "getAppAttachInfoStg().getByMediaId is null! attachid[%s]", qVarU.f347459o);
                return 0;
            }
            m2.j("MicroMsg.FastBackupItemAppMsg", "amc.attachlen = " + qVarU.f347447l + ", len = " + iY, null);
            long j16 = qVarU.f347447l;
            if (j16 != 0 && iY != 0) {
                if (iY >= j16) {
                    dVarO0.field_status = 199L;
                } else if (i8Var.J0() == 1) {
                    dVarO0.field_status = 105L;
                } else {
                    dVarO0.field_status = 102L;
                }
            }
        } else {
            aVar.f211093k = dVarO0.systemRowid;
        }
        long j17 = iY;
        dVarO0.field_offset = j17;
        dVarO0.field_totalLen = j17;
        w6.x(str5, dVarO0.field_fileFullPath);
        sb6.append(dVarO0.field_fileFullPath);
        sb6.append(";");
        dg1.c.a(i8Var.P0(), sb6.toString());
        aVar.f211094l = dVarO0;
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ca(dVarO0.field_fileFullPath, 6, null, null);
        return 1;
    }

    @Override // dg1.i
    public int c(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, boolean z17) {
        String str2;
        String str3;
        String str4;
        int i16;
        String str5;
        String string;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        q qVar;
        String str12;
        int i17;
        int i18;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        int iB;
        String str13;
        String str14;
        String[] strArr;
        String str15;
        com.tencent.mm.pluginsdk.model.app.d dVarR0;
        int iIndexOf;
        int type = i8Var.getType();
        if (type == 1048625) {
            int length = x8.K0(i8Var.j()) ? 0 : i8Var.j().getBytes().length;
            if (i8Var.j() == null) {
                return -1;
            }
            String strJ = i8Var.j();
            if (!l.g(strJ)) {
                strJ = i8Var.j();
                if (!l.g(strJ)) {
                    m2.e("MicroMsg.FastBackupItemAppMsg", "get xml error " + strJ, null);
                    return 0;
                }
            }
            if (!x8.K0(strJ)) {
                oh5 oh5Var = new oh5();
                oh5Var.c(strJ == null ? "" : strJ);
                gcVar.f399771h = oh5Var;
            }
            return length;
        }
        if (type != 285212721) {
            String strQ0 = i8Var.getType() == 1107296305 ? i8Var.Q0() : i8Var.j();
            int length2 = x8.K0(strQ0) ? 0 : strQ0.getBytes().length;
            String strSubstring = (i8Var.J0() == 1 || !ig1.e.h(i8Var.V0()) || (iIndexOf = strQ0.indexOf(58)) == -1) ? strQ0 : strQ0.substring(iIndexOf + 1);
            q qVarU = strSubstring != null ? q.u(strSubstring) : null;
            if (qVarU == null) {
                return 0;
            }
            String strPa = ((y40.b) ((p53.t0) n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
            if (w6.k(strPa)) {
                qVar = qVarU;
                str12 = "";
                i17 = 1;
                length2 += dg1.e.b(new dg1.d(strPa, gcVar, linkedList, 6, z16, "_thumb", false, null));
                i18 = 2;
            } else {
                qVar = qVarU;
                str12 = "";
                i17 = 1;
                i18 = 2;
                if (qVar.f347435i == 2) {
                    return -1;
                }
            }
            int i19 = qVar.f347435i;
            if (i19 != i18) {
                String str16 = "_fav.";
                String str17 = "record file exit:%s, index:%d";
                if (i19 == 19 || i19 == 24) {
                    String str18 = "record file exit:%s, index:%d";
                    QueryRecordMsgMediaListEvent queryRecordMsgMediaListEvent = new QueryRecordMsgMediaListEvent();
                    String str19 = qVar.f347428g0;
                    gp gpVar = queryRecordMsgMediaListEvent.f51985g;
                    gpVar.f212949a = str19;
                    gpVar.f212950b = i8Var.getMsgId();
                    gpVar.f212951c = i8Var.V0();
                    queryRecordMsgMediaListEvent.e();
                    hp hpVar = queryRecordMsgMediaListEvent.f51986h;
                    m2.j("MicroMsg.FastBackupItemAppMsg", "pathList:%s", hpVar.f213059a);
                    String[] strArrSplit = hpVar.f213059a.split(":");
                    int i26 = 0;
                    while (i26 < strArrSplit.length) {
                        if (w6.k(strArrSplit[i26])) {
                            str13 = str18;
                            m2.j("MicroMsg.FastBackupItemAppMsg", str13, strArrSplit[i26], Integer.valueOf(i26));
                            length2 += dg1.e.b(new dg1.d(strArrSplit[i26], gcVar, linkedList, 7, z16, "_fav." + i26, z17, null));
                        } else {
                            str13 = str18;
                        }
                        i26++;
                        str18 = str13;
                    }
                } else if (i19 == 87) {
                    oh5 oh5Var2 = new oh5();
                    oh5Var2.c(strQ0 == null ? str12 : strQ0);
                    gcVar.f399771h = oh5Var2;
                    gcVar.f399774n = i8Var.G;
                    String[] strArrDa = ((w) ((b11.e) n0.c(b11.e.class))).da(i8Var, ((tn0.d) qVar.x(tn0.d.class)).f365974c);
                    int i27 = 0;
                    while (i27 < strArrDa.length) {
                        if (w6.k(strArrDa[i27])) {
                            m2.j("MicroMsg.FastBackupItemAppMsg", str17, strArrDa[i27], Integer.valueOf(i27));
                            String str20 = strArrDa[i27];
                            str14 = str17;
                            strArr = strArrDa;
                            str15 = str16;
                            length2 += dg1.e.b(new dg1.d(str20, gcVar, linkedList, 7, z16, str16 + i27, z17, null));
                        } else {
                            str14 = str17;
                            strArr = strArrDa;
                            str15 = str16;
                        }
                        i27++;
                        str16 = str15;
                        str17 = str14;
                        strArrDa = strArr;
                    }
                } else if ((i19 == 6 || i19 == 7) && ((((dVarR0 = ig1.f.f().e().a().R0(i8Var.getMsgId(), i8Var.V0())) != null && dVarR0.y0()) || (i8Var.J0() == i17 && dVarR0 != null && dVarR0.field_isUpload)) && w6.k(dVarR0.field_fileFullPath))) {
                    iB = dg1.e.b(new dg1.d(dVarR0.field_fileFullPath, gcVar, linkedList, 7, z16, z17, null));
                    length2 += iB;
                }
            } else if (!x8.K0(qVar.f347459o) && (((dVarO0 = ig1.f.f().e().a().O0(qVar.f347459o)) != null && dVarO0.y0()) || (i8Var.J0() == i17 && dVarO0 != null && dVarO0.field_isUpload))) {
                String str21 = dVarO0.field_fileFullPath;
                if (w6.k(str21)) {
                    iB = dg1.e.b(new dg1.d(str21, gcVar, linkedList, 7, z16, z17, null));
                    length2 += iB;
                }
            }
            return length2;
        }
        int length3 = x8.K0(i8Var.j()) ? 0 : i8Var.j().getBytes().length;
        if (z16) {
            i16 = length3;
        } else {
            String strJ2 = i8Var.j();
            k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) n0.c(ui1.l.class))).ga(0L, strJ2);
            a aVar = new a(strJ2);
            if (aVar.f221188b) {
                b bVar = new b();
                LinkedList linkedList2 = k0VarGa.f347349i;
                HashMap map = new HashMap();
                bVar.c("msg");
                HashMap map2 = (HashMap) aVar.f221187a;
                map.put("appid", (String) map2.get(".msg.appmsg.$appid"));
                map.put("sdkver", (String) map2.get(".msg.appmsg.$sdkver"));
                String str22 = "appmsg";
                bVar.d("appmsg", map);
                if (linkedList2 == null) {
                    linkedList2 = new LinkedList();
                }
                if (linkedList2.size() == 0) {
                    str2 = "";
                    str3 = str2;
                    str4 = str3;
                } else {
                    str2 = ((q0) linkedList2.get(0)).f347508d;
                    str3 = ((q0) linkedList2.get(0)).f347509e;
                    String str23 = ((q0) linkedList2.get(0)).f347513i;
                    str4 = ((q0) linkedList2.get(0)).f347515n;
                }
                bVar.a(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
                bVar.a("des", (String) map2.get(".msg.appmsg.des"));
                bVar.a("action", (String) map2.get(".msg.appmsg.action"));
                int iA = aVar.a(".msg.appmsg.type");
                bVar.c("type");
                StringBuffer stringBuffer = bVar.f221189a;
                stringBuffer.append(iA);
                bVar.b("type");
                int iA2 = aVar.a(".msg.appmsg.showtype");
                i16 = length3;
                bVar.c("showtype");
                stringBuffer.append(iA2);
                bVar.b("showtype");
                bVar.a("content", (String) map2.get(".msg.appmsg.content"));
                bVar.a("url", str3);
                bVar.a("lowurl", (String) map2.get(".msg.appmsg.lowurl"));
                bVar.c("appattach");
                int iA3 = aVar.a(".msg.appmsg.appattach.totallen");
                bVar.c("totallen");
                stringBuffer.append(iA3);
                bVar.b("totallen");
                bVar.a("attachid", (String) map2.get(".msg.appmsg.appattach.attachid"));
                bVar.a("fileext", (String) map2.get(".msg.appmsg.appattach.fileext"));
                bVar.b("appattach");
                String str24 = "mmreader";
                bVar.c("mmreader");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(k0VarGa.f347344d);
                str5 = "";
                sb6.append(str5);
                map.put("type", sb6.toString());
                map.put("convMsgCount", linkedList2.size() + str5);
                String str25 = "category";
                bVar.d("category", map);
                String str26 = k0VarGa.f347347g;
                String str27 = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                bVar.a(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str26);
                bVar.c("topnew");
                String str28 = "cover";
                bVar.a("cover", (String) map2.get(".msg.appmsg.mmreader.category.topnew.cover"));
                bVar.a("width", (String) map2.get(".msg.appmsg.mmreader.category.topnew.width"));
                bVar.a("height", (String) map2.get(".msg.appmsg.mmreader.category.topnew.height"));
                bVar.a("digest", str4);
                bVar.b("topnew");
                int i28 = 0;
                while (i28 < linkedList2.size()) {
                    bVar.c("item");
                    if (linkedList2.get(i28) == null) {
                        str6 = str22;
                        str7 = str24;
                        str9 = str28;
                        str8 = str25;
                        str11 = str27;
                    } else {
                        String str29 = ((q0) linkedList2.get(i28)).f347508d;
                        str6 = str22;
                        String str30 = ((q0) linkedList2.get(i28)).f347509e;
                        str7 = str24;
                        String str31 = ((q0) linkedList2.get(i28)).f347510f;
                        str8 = str25;
                        String str32 = ((q0) linkedList2.get(i28)).f347511g;
                        StringBuilder sb7 = new StringBuilder();
                        String str33 = str27;
                        String str34 = str28;
                        sb7.append(((q0) linkedList2.get(i28)).f347512h);
                        sb7.append(str5);
                        String string2 = sb7.toString();
                        String str35 = ((q0) linkedList2.get(i28)).f347513i;
                        String str36 = ((q0) linkedList2.get(i28)).f347514m;
                        String str37 = ((q0) linkedList2.get(i28)).f347515n;
                        bVar.a(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str29);
                        bVar.a("url", str30);
                        bVar.a("shorturl", str31);
                        bVar.a("longurl", str32);
                        bVar.a("pub_time", string2);
                        str9 = str34;
                        bVar.a(str9, str35);
                        bVar.a("tweetid", str36);
                        bVar.a("digest", str37);
                        StringBuilder sb8 = new StringBuilder(".msg.appmsg.mmreader.category.item");
                        if (i28 == 0) {
                            str10 = str5;
                        } else {
                            str10 = str5 + i28;
                        }
                        sb8.append(str10);
                        bVar.a("fileid", (String) map2.get(sb8.toString() + ".fileid"));
                        bVar.c(oa.b.SOURCE);
                        bVar.c(oa.b.SOURCE);
                        str11 = str33;
                        bVar.a(str11, k0VarGa.f347347g);
                        bVar.b(oa.b.SOURCE);
                        bVar.b(oa.b.SOURCE);
                        bVar.b("item");
                    }
                    i28++;
                    str22 = str6;
                    str27 = str11;
                    str24 = str7;
                    str25 = str8;
                    str28 = str9;
                }
                bVar.b(str25);
                bVar.c(FFmpegMetadataRetriever.METADATA_KEY_PUBLISHER);
                bVar.a("convName", k0VarGa.f347346f);
                bVar.a("nickname", k0VarGa.f347347g);
                bVar.b(FFmpegMetadataRetriever.METADATA_KEY_PUBLISHER);
                bVar.b(str24);
                bVar.b(str22);
                bVar.a("fromusername", k0VarGa.f347346f);
                int iA4 = aVar.a(".msg.scene");
                bVar.c(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                stringBuffer.append(iA4);
                bVar.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                bVar.c("appinfo");
                bVar.a(ProviderConstants.API_COLNAME_FEATURE_VERSION, (String) map2.get(".msg.appinfo.appname"));
                bVar.a("appname", (String) map2.get(".msg.appinfo.version"));
                bVar.b("appinfo");
                bVar.a("commenturl", k0VarGa.f347348h);
                bVar.b("msg");
                stringBuffer.toString();
                string = stringBuffer.toString();
            } else {
                m2.e("MicroMsg.AppmsgConvert", "buffer error", null);
                i16 = length3;
                string = "";
                str5 = string;
            }
            if (x8.K0(string)) {
                return 0;
            }
            oh5 oh5Var3 = new oh5();
            oh5Var3.c(string == null ? str5 : string);
            gcVar.f399771h = oh5Var3;
        }
        return i16;
    }
}
