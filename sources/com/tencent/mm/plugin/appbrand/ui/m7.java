package com.tencent.mm.plugin.appbrand.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.appcache.WxaCommonLibRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class m7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandStorageUsageUI f84633a;

    public m7(AppBrandStorageUsageUI appBrandStorageUsageUI) {
        this.f84633a = appBrandStorageUsageUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var;
        com.tencent.mm.plugin.appbrand.appcache.w8 w8VarO;
        this.f84633a.getClass();
        HashMap map = new HashMap();
        String strJ = rg0.j1.b().j();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        com.tencent.mm.vfs.r6[] r6VarArrB = com.tencent.mm.plugin.appbrand.appcache.m8.b();
        if (r6VarArrB == null) {
            r6VarArrB = new com.tencent.mm.vfs.r6[0];
        }
        for (com.tencent.mm.vfs.r6 r6Var : r6VarArrB) {
            String strO = r6Var.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            com.tencent.mm.plugin.appbrand.appcache.h7 h7Var = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a;
            if (com.tencent.mm.plugin.appbrand.appcache.h7.f71175c) {
                w8VarO = z9VarGa.o(strO);
                if (w8VarO == null) {
                    WxaCommonLibRecord wxaCommonLibRecordI = h7Var.i(strO);
                    w8VarO = wxaCommonLibRecordI != null ? com.tencent.mm.plugin.appbrand.appcache.y6.f(wxaCommonLibRecordI) : null;
                }
            } else {
                w8VarO = z9VarGa.o(strO);
            }
            if (w8VarO != null) {
                String strH = com.tencent.mm.plugin.appbrand.j0.f74028d.h(w8VarO.field_appId);
                if (!map.containsKey(strH)) {
                    com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var2 = new com.tencent.mm.plugin.appbrand.appstorage.k0(null, null, null, 0L, 0L, 0, 0L, 0L, 255, null);
                    k0Var2.f71843a = strH;
                    map.put(strH, k0Var2);
                }
                com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var3 = (com.tencent.mm.plugin.appbrand.appstorage.k0) map.get(strH);
                kotlin.jvm.internal.o.d(k0Var3);
                com.tencent.mm.vfs.x1 x1VarN = com.tencent.mm.vfs.w6.n(strO);
                long j16 = x1VarN != null ? (int) x1VarN.f199920d : 0;
                k0Var3.f71846d += j16;
                k0Var3.f71847e += j16;
                k0Var3.f71848f++;
            }
        }
        h21.s3 s3VarPa = com.tencent.mm.plugin.appbrand.app.h9.Pa();
        String[] strArr = {"appId", "brandIconURL", "nickname"};
        s3VarPa.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorL = s3VarPa.f258287d.l(s3VarPa.getTableName(), strArr, null, null, null, null, null);
            if (cursorL != null) {
                try {
                    if (cursorL.moveToFirst()) {
                        do {
                            h21.b5 b5Var = new h21.b5();
                            b5Var.convertFrom(cursorL);
                            arrayList.add(b5Var);
                        } while (cursorL.moveToNext());
                    }
                } finally {
                }
            }
            if (cursorL != null) {
                cursorL.close();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorage", "getAllRecords t=%s", th6);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h21.b5 b5Var2 = (h21.b5) it.next();
            String str = b5Var2.field_appId;
            if (map.containsKey(str)) {
                Object obj2 = map.get(str);
                kotlin.jvm.internal.o.d(obj2);
                com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var4 = (com.tencent.mm.plugin.appbrand.appstorage.k0) obj2;
                String str2 = b5Var2.field_brandIconURL;
                if (str2 == null) {
                    str2 = "";
                }
                k0Var4.f71844b = str2;
                String str3 = b5Var2.field_nickname;
                k0Var4.f71845c = str3 != null ? str3 : "";
            } else {
                kotlin.jvm.internal.o.d(str);
                com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var5 = new com.tencent.mm.plugin.appbrand.appstorage.k0(null, null, null, 0L, 0L, 0, 0L, 0L, 255, null);
                k0Var5.f71843a = str;
                String str4 = b5Var2.field_brandIconURL;
                if (str4 == null) {
                    str4 = "";
                }
                k0Var5.f71844b = str4;
                String str5 = b5Var2.field_nickname;
                k0Var5.f71845c = str5 != null ? str5 : "";
                map.put(str, k0Var5);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str6 = (String) entry.getKey();
            com.tencent.mm.plugin.appbrand.g0 g0Var = com.tencent.mm.plugin.appbrand.j0.f74028d;
            kotlin.jvm.internal.o.d(strJ);
            long jB = g0Var.b(strJ, str6, Boolean.TRUE) + g0Var.c(strJ, str6);
            com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var6 = (com.tencent.mm.plugin.appbrand.appstorage.k0) entry.getValue();
            k0Var6.f71846d += jB;
            k0Var6.f71849g += jB;
        }
        com.tencent.mm.plugin.appbrand.appusage.d2 d2Var = (com.tencent.mm.plugin.appbrand.appusage.d2) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appusage.d2.class);
        if (d2Var != null) {
            for (Map.Entry entry2 : ((HashMap) d2Var.G0()).entrySet()) {
                if (map.containsKey(entry2.getKey()) && (k0Var = (com.tencent.mm.plugin.appbrand.appstorage.k0) map.get(entry2.getKey())) != null) {
                    k0Var.f71850h = ((Number) entry2.getValue()).longValue();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it5 = map.entrySet().iterator();
        while (it5.hasNext()) {
            arrayList2.add((com.tencent.mm.plugin.appbrand.appstorage.k0) ((Map.Entry) it5.next()).getValue());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            if (((com.tencent.mm.plugin.appbrand.appstorage.k0) next).f71846d > 0) {
                arrayList3.add(next);
            }
        }
        return ph5.n0.D0(arrayList3, new i7());
    }
}
