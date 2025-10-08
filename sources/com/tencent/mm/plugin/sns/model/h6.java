package com.tencent.mm.plugin.sns.model;

import android.util.Pair;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h6 {

    /* renamed from: a */
    public long f154453a = 0;

    /* renamed from: b */
    public boolean f154454b = false;

    /* renamed from: c */
    public boolean f154455c = false;

    /* renamed from: d */
    public final LinkedList f154456d = new LinkedList();

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("tryGetSettings", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        LinkedList linkedList = this.f154456d;
        linkedList.clear();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsImgPreLoadingTimeLimit");
        Object[] objArr = new Object[1];
        objArr[0] = strD == null ? "null" : strD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPreTimelineService", "preloadLimit:%s", objArr);
        if (!x8.K0(strD)) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPreTimelineService", "preloadLimit:%s", strD);
                for (String str : strD.split(";")) {
                    String[] strArrSplit = str.split("-");
                    String[] strArrSplit2 = strArrSplit[0].split(":");
                    int iD1 = (x8.D1(strArrSplit2[0], 0) * 60) + x8.D1(strArrSplit2[1], 0);
                    String[] strArrSplit3 = strArrSplit[1].split(":");
                    linkedList.add(new Pair(Integer.valueOf(iD1), Integer.valueOf((x8.D1(strArrSplit3[0], 0) * 60) + x8.D1(strArrSplit3[1], 0))));
                }
            } catch (Exception unused) {
            }
        }
        if (!x8.L0(linkedList)) {
            SnsMethodCalculate.markEndTimeMs("tryGetSettings", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
            return true;
        }
        linkedList.add(new Pair(0, 1440));
        SnsMethodCalculate.markEndTimeMs("tryGetSettings", "com.tencent.mm.plugin.sns.model.SnsPreTimelineService");
        return false;
    }
}
