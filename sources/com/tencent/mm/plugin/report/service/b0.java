package com.tencent.mm.plugin.report.service;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class b0 extends m {
    @Override // com.tencent.mm.plugin.report.service.n
    public void r3(Bundle bundle) {
        BroadCastData broadCastData;
        if (bundle == null) {
            m2.e("MicroMsg.KVReportService", "bundle is null", null);
            return;
        }
        try {
            bundle.setClassLoader(BroadCastData.class.getClassLoader());
            if (bundle.getInt("type") != 1 || (broadCastData = (BroadCastData) bundle.getParcelable("BUNDLE_IDKEYGROUP")) == null) {
                return;
            }
            ArrayList arrayList = broadCastData.f148787f;
            ArrayList arrayList2 = broadCastData.f148786e;
            ArrayList arrayList3 = broadCastData.f148785d;
            m2.j("MicroMsg.KVReportService", "KVReportService onReceive kvdata lenght: %d, idkey data lenght:%d,group lenght:%d", Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GroupIDKeyDataInfo groupIDKeyDataInfo = (GroupIDKeyDataInfo) it.next();
                if (groupIDKeyDataInfo != null) {
                    x.a(groupIDKeyDataInfo.f148789d, groupIDKeyDataInfo.f148790e, groupIDKeyDataInfo.f148791f);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                StIDKeyDataInfo stIDKeyDataInfo = (StIDKeyDataInfo) it5.next();
                if (stIDKeyDataInfo != null) {
                    x.b(stIDKeyDataInfo.f148810d, stIDKeyDataInfo.f148811e, stIDKeyDataInfo.f148812f, stIDKeyDataInfo.f148813g);
                }
            }
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                KVReportDataInfo kVReportDataInfo = (KVReportDataInfo) it6.next();
                if (kVReportDataInfo != null) {
                    x.h(kVReportDataInfo.f148799d, kVReportDataInfo.f148800e, kVReportDataInfo.f148801f, kVReportDataInfo.f148802g, kVReportDataInfo.f148803h, kVReportDataInfo.f148804i);
                }
            }
            m2.j("MicroMsg.KVReportService", "KVReportService received done", null);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.KVReportService", th6, "", new Object[0]);
        }
    }
}
