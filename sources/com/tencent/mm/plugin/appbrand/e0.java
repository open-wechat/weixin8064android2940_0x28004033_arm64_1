package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.autogen.mmdata.rpt.AppBrandFileCleanReportStruct;
import com.tencent.mm.plugin.appbrand.appcache.WxaCommonLibRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes8.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f73555d = new e0();

    @Override // java.lang.Runnable
    public final void run() {
        List listG = j0.f74028d.g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        com.tencent.mm.vfs.r6[] r6VarArrB = com.tencent.mm.plugin.appbrand.appcache.m8.b();
        int i16 = 0;
        if (r6VarArrB == null) {
            r6VarArrB = new com.tencent.mm.vfs.r6[0];
        }
        int length = r6VarArrB.length;
        while (true) {
            com.tencent.mm.plugin.appbrand.appcache.w8 w8VarO = null;
            if (i16 >= length) {
                break;
            }
            String strO = r6VarArrB[i16].o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            com.tencent.mm.plugin.appbrand.appcache.h7 h7Var = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a;
            if (com.tencent.mm.plugin.appbrand.appcache.h7.f71175c) {
                com.tencent.mm.plugin.appbrand.appcache.w8 w8VarO2 = z9VarGa.o(strO);
                if (w8VarO2 == null) {
                    WxaCommonLibRecord wxaCommonLibRecordI = h7Var.i(strO);
                    if (wxaCommonLibRecordI != null) {
                        w8VarO = com.tencent.mm.plugin.appbrand.appcache.y6.f(wxaCommonLibRecordI);
                    }
                } else {
                    w8VarO = w8VarO2;
                }
            } else {
                w8VarO = z9VarGa.o(strO);
            }
            if (w8VarO != null) {
                linkedHashSet.add(j0.f74028d.h(w8VarO.field_appId));
            }
            i16++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "all appId list size: " + ((ArrayList) listG).size() + ", keep record appId list size: " + linkedHashSet.size(), null);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(((h21.b5) it.next()).field_appId);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (true ^ linkedHashSet.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        g0 g0Var = j0.f74028d;
        g0Var.a(arrayList2);
        long jI = g0Var.i();
        long j16 = g0Var.j();
        List listQ0 = ph5.n0.Q0(linkedHashSet);
        AppBrandFileCleanReportStruct appBrandFileCleanReportStruct = new AppBrandFileCleanReportStruct();
        appBrandFileCleanReportStruct.f52471d = 1L;
        appBrandFileCleanReportStruct.f52472e = appBrandFileCleanReportStruct.b("ResidueAppIds", ph5.n0.e0(listQ0, ":", null, null, 0, null, null, 62, null), true);
        appBrandFileCleanReportStruct.f52473f = jI;
        appBrandFileCleanReportStruct.f52474g = j16;
        appBrandFileCleanReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFileCleaner", "clean all appbrand storage finished, commLibFileSize: " + jI + ", occupiedFileSize: " + j16, null);
    }
}
