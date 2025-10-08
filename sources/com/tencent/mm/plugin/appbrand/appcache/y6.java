package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.b07;

/* loaded from: classes8.dex */
public final class y6 {

    /* renamed from: a */
    public static final y6 f71673a = new y6();

    /* renamed from: b */
    public static final oh5.g f71674b = oh5.h.a(x6.f71657d);

    public static final WxaCommonLibRecord e(w8 w8Var) {
        kotlin.jvm.internal.o.g(w8Var, "<this>");
        int i16 = w8Var.field_version;
        int i17 = w8Var.field_debugType;
        String str = w8Var.field_pkgPath;
        String field_downloadURL = w8Var.field_downloadURL;
        kotlin.jvm.internal.o.f(field_downloadURL, "field_downloadURL");
        return new WxaCommonLibRecord(i16, i17, str, field_downloadURL, w8Var.field_versionMd5, w8Var.field_checksum, w8Var.field_createTime, w8Var.field_startTime, w8Var.field_endTime, null);
    }

    public static final w8 f(WxaCommonLibRecord wxaCommonLibRecord) {
        kotlin.jvm.internal.o.g(wxaCommonLibRecord, "<this>");
        w8 w8Var = new w8();
        w8Var.field_appId = "@LibraryAppId";
        w8Var.field_version = wxaCommonLibRecord.f71017d;
        w8Var.field_debugType = wxaCommonLibRecord.f71018e;
        w8Var.field_pkgPath = wxaCommonLibRecord.f71019f;
        w8Var.field_downloadURL = wxaCommonLibRecord.f71020g;
        String str = wxaCommonLibRecord.f71021h;
        w8Var.field_NewMd5 = str;
        w8Var.field_versionMd5 = str;
        w8Var.field_checksum = wxaCommonLibRecord.f71022i;
        w8Var.field_createTime = wxaCommonLibRecord.f71023m;
        w8Var.field_startTime = wxaCommonLibRecord.f71024n;
        w8Var.field_endTime = wxaCommonLibRecord.f71025o;
        return w8Var;
    }

    public final int a(boolean z16) {
        h7 h7Var = h7.f71173a;
        com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
        List listN = r4VarG == null ? null : h7Var.n(r4VarG, z16);
        int i16 = 0;
        if (listN != null && !listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (com.tencent.mm.vfs.w6.h(((WxaCommonLibRecord) it.next()).f71019f) && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        h7.f71173a.b(z16);
        return i16;
    }

    public final boolean b(b07 response, PInt pInt) {
        boolean z16;
        v7 v7Var;
        int size;
        kotlin.jvm.internal.o.g(response, "response");
        if (response.f395220f < 0 || com.tencent.mm.sdk.platformtools.x8.K0(response.f395218d) || com.tencent.mm.sdk.platformtools.x8.K0(response.f395219e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommonLib.Helper", "flushLibPkgVersionInfo, invalid resp: version( " + response.f395220f + " ), url( " + response.f395218d + " ), md5( " + response.f395219e + " )", null);
            return false;
        }
        if (response.f395222h > 0) {
            h7 h7Var = h7.f71173a;
            int i16 = response.f395220f;
            h7Var.a();
            synchronized (h7.f71174b) {
                com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
                if (r4VarG == null) {
                    size = 0;
                } else {
                    int iK = h7Var.k(true);
                    List listM = h7Var.m(r4VarG);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM) {
                        WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) obj;
                        if (!(wxaCommonLibRecord.f71018e == iK && wxaCommonLibRecord.f71017d > i16)) {
                            arrayList.add(obj);
                        }
                    }
                    size = listM.size() - arrayList.size();
                    if (size > 0) {
                        h7.f71173a.r(r4VarG, arrayList);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", "flushLibPkgVersionInfo, delete manifest.version > " + response.f395220f + ", ret = " + size, null);
            if (pInt != null) {
                pInt.value = size;
            }
        }
        int i17 = response.f395220f;
        String md52 = response.f395219e;
        kotlin.jvm.internal.o.f(md52, "md5");
        String url = response.f395218d;
        kotlin.jvm.internal.o.f(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", "flushWxaPkgVersionInfo for release, appId @LibraryAppId, type 0, version " + i17 + ", md5 " + md52 + ", url " + url, null);
        int i18 = f8.f71145a;
        if (i17 == i18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", "flushWxaPkgVersionInfo, given version == local library version %d, skip", Integer.valueOf(i18));
            return false;
        }
        h7 h7Var2 = h7.f71173a;
        WxaCommonLibRecord wxaCommonLibRecordH = h7Var2.h(h7Var2.k(true), i17);
        if (wxaCommonLibRecordH == null) {
            h7Var2.l(new WxaCommonLibRecord(i17, 0, null, url, md52, 0L, com.tencent.mm.sdk.platformtools.x8.i1(), 0L, 0L, null));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", "flushWxaPkgVersionInfo, insert record true, appId @LibraryAppId, version " + i17 + ", url " + url + ", md5 " + md52, null);
            z16 = true;
        } else {
            String str = wxaCommonLibRecordH.f71021h;
            boolean zB = kotlin.jvm.internal.o.b(str == null ? "" : str, md52);
            String str2 = wxaCommonLibRecordH.f71020g;
            if (!zB) {
                v7Var = new v7();
                u4 u4Var = v7Var.f71605c;
                u4Var.f71579a = md52;
                u4Var.f71580b = true;
                u4 u4Var2 = v7Var.f71604b;
                u4Var2.f71579a = url;
                u4Var2.f71580b = true;
                z16 = true;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(url) || kotlin.jvm.internal.o.b(url, str2)) {
                z16 = true;
                v7Var = null;
            } else {
                v7Var = new v7();
                u4 u4Var3 = v7Var.f71604b;
                u4Var3.f71579a = url;
                z16 = true;
                u4Var3.f71580b = true;
            }
            boolean z17 = v7Var != null ? z16 : false;
            int i19 = wxaCommonLibRecordH.f71017d;
            if (z17) {
                h7Var2.t(wxaCommonLibRecordH.f71018e, i19, v7Var);
            }
            StringBuilder sb6 = new StringBuilder("flushWxaPkgVersionInfo, update record ");
            sb6.append(v7Var != null ? z16 : false);
            sb6.append(", appId @LibraryAppId, oldVersion ");
            sb6.append(i19);
            sb6.append(", newVersion ");
            sb6.append(i17);
            sb6.append(", oldURL ");
            sb6.append(str2);
            sb6.append(", newURL ");
            sb6.append(url);
            sb6.append(", oldMd5 ");
            sb6.append(str);
            sb6.append(", newMd5 ");
            sb6.append(md52);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", sb6.toString(), null);
            if (v7Var == null) {
                return false;
            }
        }
        return z16;
    }

    public final w8 c(boolean z16) {
        WxaCommonLibRecord wxaCommonLibRecordD = h7.f71173a.d(z16);
        if (wxaCommonLibRecordD == null) {
            return null;
        }
        y6 y6Var = f71673a;
        boolean z17 = true;
        List list = wxaCommonLibRecordD.f71026p;
        if (!z16) {
            if (!(list == null || list.isEmpty()) && !list.contains(Integer.valueOf(y6Var.d()))) {
                z17 = false;
            }
        }
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Helper", "getLatestValidPkgRecordForType fail, uinList=" + list + ", uin=" + y6Var.d(), null);
            wxaCommonLibRecordD = null;
        }
        if (wxaCommonLibRecordD == null) {
            return null;
        }
        w8 w8VarF = f(wxaCommonLibRecordD);
        if (t7.f71567a.a(w8VarF)) {
            return w8VarF;
        }
        return null;
    }

    public final int d() {
        return rg0.j1.a() ? rg0.j1.b().h() : ((Number) ((oh5.n) f71674b).getValue()).intValue();
    }

    public final boolean g(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (kotlin.jvm.internal.o.b("@LibraryAppId", appId)) {
            h7 h7Var = h7.f71173a;
            if (h7.f71175c) {
                return true;
            }
        }
        return false;
    }
}
