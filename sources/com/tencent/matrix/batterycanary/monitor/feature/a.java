package com.tencent.matrix.batterycanary.monitor.feature;

import android.text.TextUtils;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.t0;
import java.util.HashMap;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class a implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f34007a;

    public a(c1 c1Var) {
        this.f34007a = c1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        long jMax = Math.max(1L, o2Var.f436477d / 60000);
        if (jMax < 5) {
            return;
        }
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a) {
            if (((Long) threadJiffiesEntry.f436542a).longValue() / jMax < 3000) {
                return;
            }
            c1 c1Var = this.f34007a;
            String strA = c1Var.f436319k.f423264d.A.a(threadJiffiesEntry.f33978b);
            if (!TextUtils.isEmpty(strA)) {
                ((HashMap) c1Var.f436318j).put(String.valueOf(threadJiffiesEntry.f33978b), strA);
            }
        }
    }
}
