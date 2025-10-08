package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.na;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static final d2 f156245a = new d2();

    public final List a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSnsInfoLargeThanCreateTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageKt", "getSnsInfoLargeThanCreateTime >> createTime: " + i16, null);
        lt4.d0 d0VarI = na.TABLE.i();
        lt4.a aVar = na.CREATETIME;
        String value = String.valueOf(i16);
        aVar.getClass();
        kotlin.jvm.internal.o.g(value, "value");
        d0VarI.f300465d = new lt4.p0(aVar.z(), value);
        d0VarI.e(aVar.u());
        List<SnsInfo> listK = d0VarI.a().k(l4.Fa(), SnsInfo.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageKt", "getSnsInfoLargeThanCreateTime >> createTime: " + i16 + ", size: " + ((ArrayList) listK).size(), null);
        for (SnsInfo snsInfo : listK) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageKt", "getSnsInfoLargeThanCreateTime >> " + snsInfo.getCreateTime() + ", " + snsInfo.getSnsId() + ". " + snsInfo.localid, null);
        }
        SnsMethodCalculate.markEndTimeMs("getSnsInfoLargeThanCreateTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
        return listK;
    }

    public final List b(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getSnsInfoSmallThanCreateTimeAndLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
        lt4.d0 d0VarI = na.TABLE.i();
        lt4.a aVar = na.CREATETIME;
        String value = String.valueOf(i16);
        aVar.getClass();
        kotlin.jvm.internal.o.g(value, "value");
        d0VarI.f300465d = new lt4.y0(aVar.z(), value);
        d0VarI.e(aVar.u());
        d0VarI.c(i17, 0);
        List listK = d0VarI.a().k(l4.Fa(), SnsInfo.class);
        StringBuilder sb6 = new StringBuilder("getSnsInfoSmallThanCreateTimeAndLimit >> createTime: ");
        sb6.append(i16);
        sb6.append(", size: ");
        ArrayList arrayList = (ArrayList) listK;
        sb6.append(arrayList.size());
        sb6.append(", limit: ");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageKt", sb6.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SnsInfo snsInfo = (SnsInfo) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageKt", "getSnsInfoSmallThanCreateTimeAndLimit >> " + snsInfo.getCreateTime() + ", " + snsInfo.getSnsId() + ". " + snsInfo.localid, null);
        }
        SnsMethodCalculate.markEndTimeMs("getSnsInfoSmallThanCreateTimeAndLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorageKt");
        return listK;
    }
}
