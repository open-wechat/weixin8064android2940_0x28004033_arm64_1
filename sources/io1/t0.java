package io1;

import android.database.Cursor;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oh3.g2;
import r53.i3;

/* loaded from: classes7.dex */
public final class t0 {

    /* renamed from: a */
    public static final t0 f271679a = new t0();

    /* renamed from: b */
    public static final HashMap f271680b = new HashMap();

    /* renamed from: c */
    public static final String[] f271681c = {"pdf", "docx", "xlsx", "doc", "xls", "zip", "pptx", "dwg", "rar", "mp3", "m4a", "txt", "wps", "PDF", "cdr", "ai", "et", "psd", "ofd", "stp", "mp4", "jpg", "wav", "ppt", "exe", "apk", "7z", "dxf", "csv", "JPG", "MOV", "STEP", "XLS", "MP3", "prj", "tif", "bin", "xlsm", "aac", "m4v", "DWG", "GBQ6", "prt", "wma", "lnk", "1", "MP4", "x_t", "XLSX", "xml", "png", "HEIC", "amr", "html", "rtf", "skp", "plt", "stl", "PNG"};

    /* renamed from: d */
    public static long f271682d;

    public final void a(x1 x1Var, int i16, boolean z16, boolean z17, boolean z18) {
        if (x1Var == null) {
            return;
        }
        String strO = w6.o(x1Var.f199918b);
        String[] strArr = f271681c;
        if (!ph5.z.E(strArr, strO)) {
            strO = "apk";
            if (!ph5.z.E(strArr, "apk")) {
                strO = "others";
            }
        }
        String str = strO;
        long j16 = x1Var.f199920d;
        kotlin.jvm.internal.o.d(str);
        s0 s0Var = new s0(j16, i16, z16, z17, z18, str);
        long j17 = 1000;
        long j18 = (s0Var.f271670a / j17) / j17;
        int i17 = j18 < 1 ? 1 : j18 < 10 ? 2 : j18 < 25 ? 3 : j18 < 50 ? 4 : j18 < 100 ? 5 : j18 < 200 ? 6 : j18 < 500 ? 7 : j18 < 1000 ? 8 : 9;
        int i18 = s0Var.f271673d ? 1 : 2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i17);
        sb6.append('_');
        sb6.append(s0Var.f271671b);
        sb6.append('_');
        sb6.append(i18);
        String string = sb6.toString();
        HashMap map = f271680b;
        if (!map.containsKey(string)) {
            map.put(string, new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(string);
        if (arrayList != null) {
            arrayList.add(s0Var);
        }
        m2.j("MicroMsg.ReportC2CFileExist", "addC2CFileItem, item = " + s0Var, null);
    }

    public final String b(lf0.g gVar) {
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", "|", false);
    }

    public final void c(CancellationSignal cancellationSignal) {
        boolean z16;
        String str;
        long j16;
        String str2;
        long j17;
        boolean z17;
        String str3;
        HashMap map;
        String str4;
        x1 x1VarN;
        boolean z18;
        boolean z19;
        int i16;
        com.tencent.mm.modelimage.o0 o0Var;
        Iterable<x1> iterableT;
        Object[] objArr = null;
        if (cancellationSignal == null) {
            m2.j("MicroMsg.ReportC2CFileExist", "reportExistC2C, cs null, return", null);
            return;
        }
        String str5 = "0";
        int i17 = 0;
        if (kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_scan_whole_storage_report_exist_c2c_file_android", "0", false, true)) || vs4.c.a()) {
            z16 = true;
        } else {
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16) {
            m2.j("MicroMsg.ReportC2CFileExist", "scan not open, return", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str7 = "report_c2c_file_exist_";
        long j18 = r4.G().getLong("report_c2c_file_exist_" + rg0.j1.b().h(), 0L);
        m2.j("MicroMsg.ReportC2CFileExist", "startTime = " + jCurrentTimeMillis + ", lastReportTime = " + j18, null);
        if (jCurrentTimeMillis - j18 < 604800000) {
            m2.j("MicroMsg.ReportC2CFileExist", "reportExistC2C, not time, return", null);
            return;
        }
        f271682d = System.currentTimeMillis();
        int i18 = 3;
        Cursor cursorK1 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().K1(StateEvent.Name.MESSAGE, new String[]{"msgId", "msgSvrId", "status", "type", "createTime", "talker", "imgPath", "isSend"}, new int[]{3, 43, 1090519089, 34, 49}, 0L, System.currentTimeMillis());
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.o0 o0VarYa = c2.ya();
        m2.j("MicroMsg.ReportC2CFileExist", "cursor count = " + cursorK1.getCount(), null);
        while (true) {
            if (!cursorK1.moveToNext()) {
                str = str5;
                j16 = jCurrentTimeMillis;
                str2 = str7;
                j17 = 0;
                z17 = false;
                break;
            }
            if (cancellationSignal.isCanceled()) {
                m2.j("MicroMsg.ReportC2CFileExist", "reportExistC2C cursor.moveToNext break", objArr);
                str = str5;
                j16 = jCurrentTimeMillis;
                str2 = str7;
                z17 = true;
                j17 = 0;
                break;
            }
            long j19 = jCurrentTimeMillis;
            long j26 = cursorK1.getLong(i17);
            String str8 = str7;
            long j27 = cursorK1.getLong(1);
            int i19 = cursorK1.getInt(2);
            int i26 = cursorK1.getInt(i18);
            com.tencent.mm.modelimage.o0 o0Var2 = o0VarYa;
            long j28 = cursorK1.getLong(4);
            String string = cursorK1.getString(5);
            String string2 = cursorK1.getString(6);
            int i27 = cursorK1.getInt(7);
            i8 i8Var = new i8();
            i8Var.setMsgId(j26);
            i8Var.v1(j27);
            i8Var.G1(string);
            i8Var.h1(j28);
            i8Var.m1(string2);
            m2.j("MicroMsg.ReportC2CFileExist", "report, msgId = " + j26 + ", status = " + i19 + ", type = " + i26, null);
            boolean z26 = i19 == 1 || i19 == 2;
            boolean z27 = i27 == 1;
            boolean zA4 = d3.A4(string);
            if (i26 == 3) {
                str4 = str5;
                com.tencent.mm.modelimage.e0 e0VarV2 = o0Var2.v2(i8Var);
                p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
                v55.w wVar = v55.w.f378984i;
                String strBa = ((y40.b) t0Var).Ba(i8Var, wVar, e0VarV2.f66882g, "", "");
                x1 x1VarN2 = w6.n(strBa);
                if (x1VarN2 == null) {
                    v55.t tVar = v55.t.f378974a;
                    v55.m mVar = v55.m.f378936f;
                    kotlin.jvm.internal.o.d(string);
                    String strL = tVar.l(mVar, wVar, string, j26, j27, (32 & 32) != 0 ? false : false);
                    x1 x1VarN3 = w6.n(strL);
                    m2.j("MicroMsg.ReportC2CFileExist", "newThumbPath = " + strL + ", exist = " + w6.k(strBa), null);
                    x1VarN2 = x1VarN3;
                }
                a(x1VarN2, 12, z27, z26, zA4);
                com.tencent.mm.modelimage.e0 e0VarI2 = o0Var2.i2(Long.valueOf(e0VarV2.f66894s));
                if (e0VarV2.j()) {
                    String str9 = e0VarI2.f66880e;
                    kotlin.jvm.internal.o.f(str9, "getBigImgPath(...)");
                    if (!wk5.i0.w(str9, "SERVERID://", false)) {
                        bv4.m mVarC = bv4.n0.c(p53.t0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        v55.w wVar2 = v55.w.f378982g;
                        x1 x1VarN4 = w6.n(p53.t0.X9((p53.t0) mVarC, i8Var, wVar2, e0VarI2.f66880e, "", "", false, false, 64, null));
                        if (x1VarN4 == null) {
                            v55.t tVar2 = v55.t.f378974a;
                            v55.m mVar2 = v55.m.f378936f;
                            kotlin.jvm.internal.o.d(string);
                            x1VarN4 = w6.n(tVar2.l(mVar2, wVar2, string, j26, j27, (32 & 32) != 0 ? false : false));
                        }
                        a(x1VarN4, 10, z27, z26, zA4);
                    }
                }
                p53.t0 t0Var2 = (p53.t0) bv4.n0.c(p53.t0.class);
                v55.t tVar3 = v55.t.f378974a;
                String strBa2 = ((y40.b) t0Var2).Ba(i8Var, tVar3.d(e0VarV2.l()), e0VarV2.f66880e, "", "");
                p53.t0 t0Var3 = (p53.t0) bv4.n0.c(p53.t0.class);
                v55.w wVar3 = v55.w.f378983h;
                String strBa3 = ((y40.b) t0Var3).Ba(i8Var, wVar3, e0VarV2.f66881f, "", "");
                x1 x1VarN5 = w6.n(strBa2);
                x1 x1VarN6 = w6.n(strBa3);
                if (x1VarN5 == null) {
                    v55.m mVar3 = v55.m.f378936f;
                    kotlin.jvm.internal.o.d(string);
                    x1VarN5 = w6.n(tVar3.l(mVar3, wVar3, string, j26, j27, (32 & 32) != 0 ? false : false));
                }
                a(x1VarN5, 11, z27, z26, zA4);
                if (!kotlin.jvm.internal.o.b(strBa2, strBa3)) {
                    if (x1VarN6 == null) {
                        v55.m mVar4 = v55.m.f378936f;
                        kotlin.jvm.internal.o.d(string);
                        x1VarN = w6.n(tVar3.l(mVar4, wVar3, string, j26, j27, (32 & 32) != 0 ? false : false));
                    } else {
                        x1VarN = x1VarN6;
                    }
                    a(x1VarN, 11, z27, z26, zA4);
                }
                jCurrentTimeMillis = j19;
                str7 = str8;
                o0VarYa = o0Var2;
            } else if (i26 == 34) {
                a(w6.n(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8Var, string2, false)), 40, z27, z26, zA4);
                o0VarYa = o0Var2;
                jCurrentTimeMillis = j19;
                str7 = str8;
                i18 = 3;
                objArr = null;
                i17 = 0;
            } else if (i26 != 43) {
                String str10 = str5;
                if (i26 == 49) {
                    z18 = 34;
                    z19 = 43;
                    i16 = 3;
                    o0Var = o0Var2;
                    r6 r6VarL = g2.l(string, j26, false);
                    if (r6VarL.m() && (iterableT = w6.t(r6VarL.o(), true)) != null) {
                        for (x1 x1Var : iterableT) {
                            if (x1Var != null && !x1Var.f199922f) {
                                f271679a.a(x1Var, 50, z27, z26, zA4);
                            }
                        }
                    }
                } else if (i26 != 1090519089) {
                    z18 = 34;
                    z19 = 43;
                    i16 = 3;
                    o0Var = o0Var2;
                } else {
                    i8 i8VarN = sn0.g0.U0.n(string, j26);
                    if (i8VarN != null) {
                        com.tencent.mm.pluginsdk.model.app.d dVarO0 = l5.aa().O0(rn0.q.u(i8VarN.j()).f347459o);
                        if (dVarO0 == null) {
                            dVarO0 = l5.aa().R0(i8VarN.getMsgId(), string);
                        }
                        if (dVarO0 != null) {
                            x1 x1VarN7 = w6.n(dVarO0.field_fileFullPath);
                            z18 = 34;
                            o0Var = o0Var2;
                            z19 = 43;
                            i16 = 3;
                            a(x1VarN7, 30, z27, z26, zA4);
                        }
                    }
                    i18 = 3;
                    jCurrentTimeMillis = j19;
                    str7 = str8;
                    o0VarYa = o0Var2;
                    str5 = str10;
                    objArr = null;
                    i17 = 0;
                }
                o0VarYa = o0Var;
                i18 = i16;
                jCurrentTimeMillis = j19;
                str7 = str8;
                str5 = str10;
                objArr = null;
                i17 = 0;
            } else {
                str4 = str5;
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya();
                bv4.m mVarC2 = bv4.n0.c(p53.t0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                v55.w wVar4 = v55.w.f378991s;
                x1 x1VarN8 = w6.n(p53.t0.G5((p53.t0) mVarC2, i8Var, wVar4, string2, false, 8, null));
                if (x1VarN8 == null) {
                    v55.t tVar4 = v55.t.f378974a;
                    v55.m mVar5 = v55.m.f378937g;
                    kotlin.jvm.internal.o.d(string);
                    x1VarN8 = w6.n(tVar4.l(mVar5, wVar4, string, j26, j27, (32 & 32) != 0 ? false : false));
                }
                a(x1VarN8, 21, z27, z26, zA4);
                x1 x1VarN9 = w6.n(((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false));
                if (x1VarN9 == null) {
                    v55.t tVar5 = v55.t.f378974a;
                    v55.m mVar6 = v55.m.f378937g;
                    v55.w wVar5 = v55.w.f378990r;
                    kotlin.jvm.internal.o.d(string);
                    x1VarN9 = w6.n(tVar5.l(mVar6, wVar5, string, j26, j27, (32 & 32) != 0 ? false : false));
                }
                a(x1VarN9, 20, z27, z26, zA4);
                bv4.m mVarC3 = bv4.n0.c(p53.t0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                x1 x1VarN10 = w6.n(p53.t0.E9((p53.t0) mVarC3, i8Var, string2, false, 4, null));
                if (x1VarN10 == null) {
                    v55.t tVar6 = v55.t.f378974a;
                    v55.m mVar7 = v55.m.f378937g;
                    v55.w wVar6 = v55.w.f378992t;
                    kotlin.jvm.internal.o.d(string);
                    x1VarN10 = w6.n(tVar6.l(mVar7, wVar6, string, j26, j27, (32 & 32) != 0 ? false : false));
                }
                a(x1VarN10, 22, z27, z26, zA4);
                o0VarYa = o0Var2;
                jCurrentTimeMillis = j19;
                str7 = str8;
            }
            str5 = str4;
            i18 = 3;
            objArr = null;
            i17 = 0;
        }
        cursorK1.close();
        if (z17) {
            return;
        }
        HashMap map2 = f271680b;
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            String str11 = (String) it.next();
            ArrayList arrayList = (ArrayList) map2.get(str11);
            if (arrayList != null) {
                HashMap map3 = new HashMap();
                HashMap map4 = new HashMap();
                StringBuilder sb6 = new StringBuilder();
                Iterator it5 = arrayList.iterator();
                HashMap map5 = map2;
                Iterator it6 = it;
                HashMap map6 = map4;
                long j29 = j17;
                long j36 = j29;
                long j37 = j36;
                long j38 = j37;
                int i28 = 0;
                int i29 = 0;
                int i36 = 0;
                int i37 = 0;
                while (it5.hasNext()) {
                    Iterator it7 = it5;
                    s0 s0Var = (s0) it5.next();
                    String str12 = str11;
                    boolean z28 = s0Var.f271672c;
                    long j39 = j37;
                    long j46 = s0Var.f271670a;
                    if (z28) {
                        i28++;
                        j38 += j46;
                    } else {
                        i29++;
                        j29 += j46;
                    }
                    if (s0Var.f271674e) {
                        i37++;
                        j36 += j46;
                    } else {
                        i36++;
                        j39 += j46;
                    }
                    long j47 = j29;
                    StringBuilder sb7 = new StringBuilder("ileItem.fileType = ");
                    int i38 = s0Var.f271671b;
                    sb7.append(i38);
                    long j48 = j36;
                    m2.j("MicroMsg.ReportC2CFileExist", sb7.toString(), null);
                    if (i38 == 30) {
                        StringBuilder sb8 = new StringBuilder("ileItem.fileType = ");
                        String str13 = s0Var.f271675f;
                        sb8.append(str13);
                        m2.j("MicroMsg.ReportC2CFileExist", sb8.toString(), null);
                        map3.put(str13, Long.valueOf(((Number) map3.getOrDefault(str13, Long.valueOf(j17))).longValue() + 1));
                        map = map6;
                        map.put(str13, Long.valueOf(((Number) map.getOrDefault(str13, Long.valueOf(j17))).longValue() + j46));
                    } else {
                        map = map6;
                    }
                    map6 = map;
                    str11 = str12;
                    it5 = it7;
                    j37 = j39;
                    j29 = j47;
                    j36 = j48;
                }
                String str14 = str11;
                HashMap map7 = map6;
                lf0.g gVar = new lf0.g();
                gVar.o("type", 1);
                gVar.p("size", j38);
                gVar.o("num", i28);
                lf0.g gVar2 = new lf0.g();
                gVar2.o("type", 2);
                gVar2.p("size", j29);
                gVar2.o("num", i29);
                String str15 = b(gVar) + '#' + b(gVar2);
                lf0.g gVar3 = new lf0.g();
                gVar3.o("type", 1);
                gVar3.p("size", j37);
                gVar3.o("num", i36);
                lf0.g gVar4 = new lf0.g();
                gVar4.o("type", 2);
                gVar4.p("size", j36);
                gVar4.o("num", i37);
                String str16 = b(gVar3) + '#' + b(gVar4);
                for (String str17 : map3.keySet()) {
                    lf0.g gVar5 = new lf0.g();
                    gVar5.h("type", str17);
                    gVar5.h("size", map7.get(str17));
                    gVar5.h("num", map3.get(str17));
                    sb6.append(b(gVar5).concat("#"));
                }
                kotlin.jvm.internal.o.d(str14);
                List listB0 = wk5.n0.b0(str14, new String[]{"_"}, false, 0, 6, null);
                if (listB0.size() < 3) {
                    str3 = str;
                } else {
                    String str18 = (String) listB0.get(0);
                    String str19 = (String) listB0.get(1);
                    String str20 = (String) listB0.get(2);
                    str3 = str;
                    if (kotlin.jvm.internal.o.b(str19, str3)) {
                        break;
                    }
                    m2.j("MicroMsg.ReportC2CFileExist", "addC2CFileItem, fileSizeRange = " + str18 + ", fileMemType = " + str19 + ", scanStartTime = " + f271682d + ", fileUploadOrDownloadType = " + str20 + ", chatFileSourceList = " + str15 + ", chatSceneTypeList = " + str16 + ", fileExtJsonString = " + ((Object) sb6), null);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("stock_chat_history_report", ph5.c1.j(new oh5.l("file_size_range", str18), new oh5.l("file_memory_type", str19), new oh5.l("scan_start_timestamp", Long.valueOf(f271682d)), new oh5.l("file_upload_or_download", str20), new oh5.l("chat_file_source_list", str15), new oh5.l("chat_scene_type_list", str16), new oh5.l("file_send_type_list", ""), new oh5.l("file_extension_type_list", sb6)), 35066);
                }
                map2 = map5;
                str = str3;
                it = it6;
            }
        }
        r4.G().putLong(str2 + rg0.j1.b().h(), j16);
    }
}
