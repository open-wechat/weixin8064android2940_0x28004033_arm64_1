package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class p1 {
    public static void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("removeCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
        String[] strArrSplit = ((String) rg0.j1.u().d().m(y2.USERINFO_SNS_MEDIA_COLLAPSE_STRING, "")).split("&");
        boolean z16 = strArrSplit.length >= 1 && x8.y(strArrSplit[0], false);
        boolean z17 = strArrSplit.length >= 2 && x8.y(strArrSplit[1], false);
        ArrayList arrayList = new ArrayList();
        for (int i16 = 2; i16 < strArrSplit.length; i16++) {
            long jU = x8.U(strArrSplit[i16], 0L);
            if (jU != 0) {
                arrayList.add(Long.valueOf(jU));
            }
        }
        arrayList.remove(Long.valueOf(j16));
        Collections.reverse(arrayList);
        c(arrayList.size() > 0 ? (Long) arrayList.get(0) : null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("&");
        sb6.append(z17);
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            sb6.append("&");
            sb6.append(arrayList.get(i17));
        }
        rg0.j1.u().d().x(y2.USERINFO_SNS_MEDIA_COLLAPSE_STRING, sb6.toString());
        SnsMethodCalculate.markEndTimeMs("removeCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
    }

    public static boolean b(long j16) {
        SnsMethodCalculate.markStartTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
            return false;
        }
        String[] strArrSplit = ((String) rg0.j1.u().d().m(y2.USERINFO_SNS_MEDIA_COLLAPSE_STRING, "")).split("&");
        boolean z16 = strArrSplit.length >= 1 && x8.y(strArrSplit[0], false);
        boolean z17 = strArrSplit.length >= 2 && x8.y(strArrSplit[1], false);
        ArrayList arrayList = new ArrayList();
        for (int i16 = 2; i16 < strArrSplit.length; i16++) {
            long jU = x8.U(strArrSplit[i16], 0L);
            if (jU != 0) {
                arrayList.add(Long.valueOf(jU));
            }
        }
        if (snsInfoE1.getTimeLine().ContentObj.f408747e == 15) {
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
                return false;
            }
            z16 = true;
        } else {
            if (!snsInfoE1.isPhoto()) {
                SnsMethodCalculate.markEndTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
                return false;
            }
            if (z17) {
                SnsMethodCalculate.markEndTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
                return false;
            }
            z17 = true;
        }
        if (!arrayList.contains(Long.valueOf(j16))) {
            arrayList.add(Long.valueOf(j16));
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append("&");
        sb6.append(z17);
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            sb6.append("&");
            sb6.append(arrayList.get(i17));
        }
        rg0.j1.u().d().x(y2.USERINFO_SNS_MEDIA_COLLAPSE_STRING, sb6.toString());
        c(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("saveCollapseSnsId", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
        return true;
    }

    public static void c(Long l16) {
        SnsMethodCalculate.markStartTimeMs("updateConfigStg", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
        rg0.j1.u().d().x(y2.USERINFO_SNS_MEDIA_COLLAPSE_SNS_ID_LONG, l16);
        SnsMethodCalculate.markEndTimeMs("updateConfigStg", "com.tencent.mm.plugin.sns.storage.SnsCollapseInfo");
    }
}
