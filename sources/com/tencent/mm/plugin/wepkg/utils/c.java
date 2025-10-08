package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class c implements Runnable {
    public c(d dVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 2003;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        if (wepkgVersion == null || x8.K0(wepkgVersion.f178158d)) {
            return;
        }
        p0.b().d(wepkgVersion.f178158d, true);
    }
}
