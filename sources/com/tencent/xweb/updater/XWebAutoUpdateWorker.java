package com.tencent.xweb.updater;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.tencent.xweb.z2;
import gg5.u0;
import gg5.w3;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;
import t5.y;

/* loaded from: classes6.dex */
public class XWebAutoUpdateWorker extends Worker {
    public XWebAutoUpdateWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public y h() {
        w3.f("XWebAutoUpdateWorker", "doWork, xweb auto check update");
        u0 u0Var = XWalkEnvironment.f321781o;
        if (u0Var != null) {
            Object objA = u0Var.a("autoCheckUpdate", new Object[0]);
            if ((objA instanceof Boolean) && ((Boolean) objA).booleanValue()) {
                w3.f("XWebAutoUpdateWorker", "doWork, check update by app");
                return y.a();
            }
        }
        if (z2.p(true)) {
            w3.f("XWebAutoUpdateWorker", "doWork, check update by sdk");
            HashMap map = new HashMap();
            map.put("UpdaterCheckType", "7");
            z2.B(XWalkEnvironment.f321769c, map);
        } else {
            w3.f("XWebAutoUpdateWorker", "doWork, no need check update");
        }
        return y.a();
    }
}
