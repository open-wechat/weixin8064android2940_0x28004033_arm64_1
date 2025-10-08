package com.tencent.mm.plugin.report.service;

import android.content.Context;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f148818a;

    /* renamed from: b, reason: collision with root package name */
    public static final Byte f148819b;

    static {
        StringBuilder sb6 = new StringBuilder();
        Context context = a3.f181960a;
        String string = null;
        if (context != null) {
            try {
                r6 r6VarJ = r6.j(context.getFilesDir());
                if (!r6VarJ.m()) {
                    r6VarJ.k();
                }
                string = r6VarJ.toString();
            } catch (Exception e16) {
                m2.e("MicroMsg.ReportManagerKvCheck", e16.getMessage(), null);
            }
        }
        sb6.append(string);
        sb6.append("/kvcomm/exception/");
        String string2 = sb6.toString();
        f148818a = string2;
        f148819b = new Byte((byte) 0);
        if (w6.k(string2)) {
            return;
        }
        w6.v(string2);
    }

    public static String a() {
        String str = com.tencent.mm.app.z.f51272c;
        if (str == null || str.length() == 0) {
            return "MM";
        }
        String[] strArrSplit = str.split(":");
        return strArrSplit.length <= 1 ? "MM" : strArrSplit[1];
    }

    public static byte[] b(int i16) {
        return new byte[]{(byte) ((i16 >> 24) & 255), (byte) ((i16 >> 16) & 255), (byte) ((i16 >> 8) & 255), (byte) (i16 & 255)};
    }

    public static void c() {
        r6[] r6VarArr;
        int i16;
        Object[] objArr;
        int i17;
        int i18;
        ArrayList arrayList;
        boolean z16;
        int i19;
        int i26;
        synchronized (f148819b) {
            String str = f148818a;
            Object[] objArr2 = null;
            if (!w6.k(str)) {
                m2.s("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, filepath:" + str + " not exist.", null);
                return;
            }
            r6[] r6VarArrE = new r6(str).E();
            if (r6VarArrE == null) {
                m2.e("MicroMsg.ReportManagerKvCheck", "list file fail, filePath:" + str, null);
                return;
            }
            int length = r6VarArrE.length;
            int i27 = 0;
            while (i27 < length) {
                r6 r6Var = r6VarArrE[i27];
                if (r6Var == null) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, file is null", objArr2);
                    r6VarArr = r6VarArrE;
                    i16 = length;
                    objArr = objArr2;
                } else {
                    String strO = r6Var.o();
                    int iL = (int) w6.l(strO);
                    r6Var.o();
                    int i28 = 0;
                    while (true) {
                        if (i28 >= iL) {
                            break;
                        }
                        byte[] bArrO = w6.O(strO, i28, 4);
                        if (bArrO == null) {
                            m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, get obj_len fail. delete file:" + strO, objArr2);
                            break;
                        }
                        int i29 = i28 + 4;
                        int i36 = 0;
                        for (int i37 = 0; i37 < 4; i37++) {
                            try {
                                i36 += (bArrO[i37] & 255) << ((3 - i37) * 8);
                            } catch (Exception unused) {
                                m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, byteArrayToInt error. delete file:" + strO, objArr2);
                                r6VarArr = r6VarArrE;
                                i16 = length;
                                objArr = objArr2;
                                w6.h(strO);
                                i27++;
                                objArr2 = objArr;
                                length = i16;
                                r6VarArrE = r6VarArr;
                            }
                        }
                        byte[] bArrO2 = w6.O(strO, i29, i36);
                        if (bArrO2 == null) {
                            m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, get obj_data fail. delete file:" + strO, objArr2);
                            break;
                        }
                        int i38 = i29 + i36;
                        if (!strO.contains(".statictis_new2")) {
                            r6VarArr = r6VarArrE;
                            if (!strO.contains(".monitor")) {
                                i16 = length;
                                i17 = iL;
                                if (!strO.contains(".group_monitor")) {
                                    objArr = null;
                                    m2.e("MicroMsg.ReportManagerKvCheck", "invalid filename:" + strO, null);
                                    break;
                                }
                                h hVar = new h();
                                try {
                                    hVar.parseFrom(bArrO2);
                                    arrayList = new ArrayList();
                                    Iterator it = hVar.f148942e.iterator();
                                    z16 = false;
                                    while (it.hasNext()) {
                                        i iVar = (i) it.next();
                                        IDKey iDKey = new IDKey(iVar.f148944d, iVar.f148945e, iVar.f148946f);
                                        boolean z17 = iVar.f148947g;
                                        arrayList.add(iDKey);
                                        m2.j("MicroMsg.ReportManagerKvCheck", "loadFilesToReport, idkeyGroupStat, id:" + iVar.f148944d + ", key:" + iVar.f148945e + ", value:" + iVar.f148946f + ", isImportant" + z17, null);
                                        z16 = z17;
                                    }
                                } catch (IOException e16) {
                                    e = e16;
                                }
                                try {
                                    g0.INSTANCE.j(arrayList, z16, false);
                                } catch (IOException e17) {
                                    e = e17;
                                    m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport(idkey), objLen = " + i36 + ", IOException:" + e.getMessage(), null);
                                    if (i36 == 0) {
                                        i18 = 83;
                                        break;
                                    }
                                    i18 = 83;
                                    if (com.tencent.mm.matrix.c0.b(83)) {
                                        break;
                                    }
                                    i28 = i38;
                                    iL = i17;
                                    length = i16;
                                    r6VarArrE = r6VarArr;
                                    objArr2 = null;
                                    com.tencent.mm.matrix.c0.a(i18);
                                    objArr = null;
                                    w6.h(strO);
                                    i27++;
                                    objArr2 = objArr;
                                    length = i16;
                                    r6VarArrE = r6VarArr;
                                }
                                i28 = i38;
                                iL = i17;
                                length = i16;
                                r6VarArrE = r6VarArr;
                                objArr2 = null;
                            } else {
                                i iVar2 = new i();
                                try {
                                    iVar2.parseFrom(bArrO2);
                                    long j16 = iVar2.f148944d;
                                    long j17 = iVar2.f148945e;
                                    i17 = iL;
                                    long j18 = iVar2.f148946f;
                                    try {
                                        boolean z18 = iVar2.f148947g;
                                        StringBuilder sb6 = new StringBuilder();
                                        i16 = length;
                                        try {
                                            sb6.append("loadFilesToReport, reportidkey, id:");
                                            sb6.append(j16);
                                            sb6.append(", key:");
                                            sb6.append(j17);
                                            sb6.append(", value:");
                                            sb6.append(j18);
                                            sb6.append(", isImportant");
                                            sb6.append(z18);
                                            m2.j("MicroMsg.ReportManagerKvCheck", sb6.toString(), null);
                                            g0.INSTANCE.idkeyStat(j16, j17, j18, z18);
                                        } catch (IOException e18) {
                                            e = e18;
                                            m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport(idkey), objLen = " + i36 + ", IOException:" + e.getMessage(), null);
                                            if (i36 == 0) {
                                                i19 = 83;
                                                break;
                                            }
                                            i19 = 83;
                                            if (com.tencent.mm.matrix.c0.b(83)) {
                                                break;
                                            }
                                            i28 = i38;
                                            iL = i17;
                                            length = i16;
                                            r6VarArrE = r6VarArr;
                                            objArr2 = null;
                                            com.tencent.mm.matrix.c0.a(i19);
                                            objArr = null;
                                            w6.h(strO);
                                            i27++;
                                            objArr2 = objArr;
                                            length = i16;
                                            r6VarArrE = r6VarArr;
                                        }
                                    } catch (IOException e19) {
                                        e = e19;
                                        i16 = length;
                                    }
                                } catch (IOException e26) {
                                    e = e26;
                                    i16 = length;
                                    i17 = iL;
                                }
                                i28 = i38;
                                iL = i17;
                                length = i16;
                                r6VarArrE = r6VarArr;
                                objArr2 = null;
                            }
                        } else {
                            v vVar = new v();
                            try {
                                vVar.parseFrom(bArrO2);
                                int i39 = vVar.f148980d;
                                int i46 = vVar.f148984h;
                                String str2 = vVar.f148981e;
                                boolean z19 = vVar.f148983g;
                                boolean z26 = vVar.f148982f;
                                boolean z27 = vVar.f148985i;
                                StringBuilder sb7 = new StringBuilder();
                                r6VarArr = r6VarArrE;
                                try {
                                    sb7.append("loadFilesToReport, reportkvcomm, logid:");
                                    sb7.append(i39);
                                    sb7.append(", type:");
                                    sb7.append(i46);
                                    sb7.append(", value:");
                                    sb7.append(str2);
                                    sb7.append(", isReportNow:");
                                    sb7.append(z26);
                                    sb7.append(", isImportant");
                                    sb7.append(z19);
                                    m2.j("MicroMsg.ReportManagerKvCheck", sb7.toString(), null);
                                    g0.INSTANCE.d(i39, i46, str2, z26, z19, z27);
                                } catch (Exception e27) {
                                    e = e27;
                                    m2.e("MicroMsg.ReportManagerKvCheck", "loadFilesToReport(kvcomm), objLen = " + i36 + ", Exception:" + e.getMessage(), null);
                                    if (i36 == 0) {
                                        i26 = 83;
                                        break;
                                    }
                                    i26 = 83;
                                    if (com.tencent.mm.matrix.c0.b(83)) {
                                        break;
                                    }
                                    i16 = length;
                                    i17 = iL;
                                    i28 = i38;
                                    iL = i17;
                                    length = i16;
                                    r6VarArrE = r6VarArr;
                                    objArr2 = null;
                                    com.tencent.mm.matrix.c0.a(i26);
                                    i16 = length;
                                    objArr = null;
                                    w6.h(strO);
                                    i27++;
                                    objArr2 = objArr;
                                    length = i16;
                                    r6VarArrE = r6VarArr;
                                }
                            } catch (Exception e28) {
                                e = e28;
                                r6VarArr = r6VarArrE;
                            }
                            i16 = length;
                            i17 = iL;
                            i28 = i38;
                            iL = i17;
                            length = i16;
                            r6VarArrE = r6VarArr;
                            objArr2 = null;
                        }
                    }
                    com.tencent.mm.matrix.c0.a(i18);
                    objArr = null;
                    w6.h(strO);
                }
                i27++;
                objArr2 = objArr;
                length = i16;
                r6VarArrE = r6VarArr;
            }
        }
    }

    public static void d(ArrayList arrayList, boolean z16, boolean z17) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IDKey iDKey = (IDKey) it.next();
            m2.j("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, id:" + iDKey.GetID() + ", key:" + iDKey.GetKey() + ", value:" + iDKey.GetValue() + ", isImportant:" + z16 + ", ignoreFreqCheck:" + z17, null);
        }
        String str = f148818a;
        if (!w6.k(str)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, filepath:" + str + " not exist ", null);
            return;
        }
        String strA = a();
        if ("MM".equals(strA)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "error path, current processname:" + strA, null);
            return;
        }
        String str2 = str + strA + ".group_monitor";
        h hVar = new h();
        hVar.f148941d = arrayList.size();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            IDKey iDKey2 = (IDKey) it5.next();
            i iVar = new i();
            iVar.f148944d = (int) iDKey2.GetID();
            iVar.f148945e = (int) iDKey2.GetKey();
            iVar.f148946f = (int) iDKey2.GetValue();
            iVar.f148947g = z16;
            iVar.f148948h = z17;
            hVar.f148942e.add(iVar);
        }
        try {
            byte[] byteArray = hVar.toByteArray();
            if (byteArray == null) {
                m2.e("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, null == temp.", null);
                return;
            }
            synchronized (f148819b) {
                if (w6.a(str2, b(byteArray.length)) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, write obj_len to file:" + str2 + " fail.", null);
                    return;
                }
                if (w6.a(str2, byteArray) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, write object to file:" + str2 + " fail.", null);
                }
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveGroupIDKeyData, IOException, detail:" + e16.getMessage(), null);
        }
    }

    public static void e(int i16, int i17, int i18, boolean z16) {
        m2.j("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, id:" + i16 + ", key:" + i17 + ", value:" + i18 + ", isImportant:" + z16, null);
        String str = f148818a;
        if (!w6.k(str)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, filepath:" + str + " not exist , Id:" + i16 + ", key:" + i17 + ", value:" + i18 + ", isImportant:" + z16, null);
            return;
        }
        String strA = a();
        if ("MM".equals(strA)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "error path, current processname:" + strA + ", id:" + i16 + ", key:" + i17 + ", val:" + i18 + ", isImportant:" + z16, null);
            return;
        }
        String str2 = str + strA + ".monitor";
        i iVar = new i();
        iVar.f148944d = i16;
        iVar.f148945e = i17;
        iVar.f148946f = i18;
        iVar.f148947g = z16;
        try {
            byte[] byteArray = iVar.toByteArray();
            if (byteArray == null) {
                m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, null == temp.", null);
                return;
            }
            synchronized (f148819b) {
                if (w6.a(str2, b(byteArray.length)) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, write obj_len to file:" + str2 + " fail.", null);
                    return;
                }
                if (w6.a(str2, byteArray) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, write object to file:" + str2 + " fail.", null);
                }
                w6.l(str2);
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, IOException, detail:" + e16.getMessage(), null);
        }
    }

    public static void f(int i16, int i17, String str, boolean z16, boolean z17, boolean z18) {
        String str2 = f148818a;
        if (!w6.k(str2)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveKVcommData, filepath:" + str2 + " not exist , logId:" + i16 + ", type:" + i17 + ", val:" + str + ", isImportant:" + z17 + ", reportnow:" + z16 + ", ignoreFreqLimit:" + z18, null);
            return;
        }
        m2.j("MicroMsg.ReportManagerKvCheck", "saveKVcommData, logId:" + i16 + ", type:" + i17 + ", val:" + str + ", isImportant:" + z17 + ", reportnow:" + z16 + "," + z18, null);
        String strA = a();
        if ("MM".equals(strA)) {
            m2.e("MicroMsg.ReportManagerKvCheck", "error path, invalid processname:" + strA + ", logId:" + i16 + ", type:" + i17 + ", val:" + str + ", isImportant:" + z17 + ", reportnow:" + z16 + ", ignoreFreqLimit:" + z18, null);
            return;
        }
        String str3 = str2 + strA + ".statictis_new2";
        v vVar = new v();
        vVar.f148980d = i16;
        vVar.f148984h = i17;
        vVar.f148981e = str;
        vVar.f148983g = z17;
        vVar.f148982f = z16;
        vVar.f148985i = z18;
        try {
            byte[] byteArray = vVar.toByteArray();
            if (byteArray == null) {
                m2.e("MicroMsg.ReportManagerKvCheck", "saveKVcommData, null == temp.", null);
                return;
            }
            synchronized (f148819b) {
                if (w6.a(str3, b(byteArray.length)) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveKVcommData, write obj_len to file:" + str3 + " fail.", null);
                    return;
                }
                if (w6.a(str3, byteArray) != 0) {
                    m2.e("MicroMsg.ReportManagerKvCheck", "saveKVcommData, write object to file:" + str3 + " fail.", null);
                }
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.ReportManagerKvCheck", "saveIDKeyData, IOException, detail:" + e16.getMessage(), null);
        }
    }
}
