package com.tencent.mm.plugin.sns.statistics;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.n2;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f155088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f155089e;

    public e0(l0 l0Var, LinkedHashMap linkedHashMap) {
        this.f155089e = l0Var;
        this.f155088d = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$1");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = this.f155088d;
        int size = linkedHashMap.size();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0 l0Var = this.f155089e;
        int i16 = l0Var.f155123f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (size >= i16) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            int i17 = l0Var.f155123f;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            int i18 = size - i17;
            Iterator it = linkedHashMap.keySet().iterator();
            for (int i19 = 0; it.hasNext() && i19 < i18; i19++) {
                it.next();
                it.remove();
            }
            x3.h(new d0(this));
        }
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        n2 n2Var = l0Var.f155113a;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        n2Var.f(6, linkedHashMap);
        m2.j("MicroMsg.SnsReportHelper", "save exposure feed id for cgi [%d] oriSize[%d] cost[%d]", Integer.valueOf(linkedHashMap.size()), Integer.valueOf(size), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$1");
    }
}
