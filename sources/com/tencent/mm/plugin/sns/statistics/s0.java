package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes4.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final Vector f155249a = new Vector();

    public tv0.w a(tv0.w wVar) {
        SnsMethodCalculate.markStartTimeMs("createOplog", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        this.f155249a.add(wVar);
        SnsMethodCalculate.markEndTimeMs("createOplog", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        return wVar;
    }

    public tv0.w b(Object obj) {
        SnsMethodCalculate.markStartTimeMs("getByBindKey", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("getByBindKey", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
            return null;
        }
        Vector vector = this.f155249a;
        try {
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                tv0.w wVar = (tv0.w) it.next();
                if (obj.equals(wVar.f367138a)) {
                    vector.remove(wVar);
                    SnsMethodCalculate.markEndTimeMs("getByBindKey", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
                    return wVar;
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Ss_log_base_helper", "report by key " + e16.getMessage() + " " + obj, null);
        }
        SnsMethodCalculate.markEndTimeMs("getByBindKey", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        return null;
    }

    public boolean c(tv0.w wVar) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("updateBySeq", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        Vector vector = this.f155249a;
        Iterator it = vector.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            tv0.w wVar2 = (tv0.w) it.next();
            if (wVar2.f367142e == wVar.f367142e) {
                vector.remove(wVar2);
                z16 = true;
                break;
            }
        }
        vector.add(wVar);
        SnsMethodCalculate.markEndTimeMs("updateBySeq", "com.tencent.mm.plugin.sns.statistics.Ss_log_base_helper");
        return z16;
    }
}
