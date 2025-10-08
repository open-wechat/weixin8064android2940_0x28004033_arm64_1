package com.tencent.mm.plugin.appbrand.task.preload;

import android.content.res.Configuration;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class y implements sg0.q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        if (i16 == 5 || i16 == 10 || i16 == 15) {
            w wVar = x.f83949a;
            m2.j("MicroMsg.AppBrand.PreloadIntervalLimiter", "onTrimMemory level=" + i16 + ", process=" + com.tencent.mm.app.z.f51272c, null);
            g0 g0Var = g0.INSTANCE;
            g0Var.z(915L, 21L);
            if (i16 == 5) {
                g0Var.z(915L, 24L);
            } else if (i16 == 10) {
                g0Var.z(915L, 25L);
            } else if (i16 == 15) {
                g0Var.z(915L, 26L);
            } else if (i16 == 40) {
                g0Var.z(915L, 27L);
            } else if (i16 == 60) {
                g0Var.z(915L, 28L);
            } else if (i16 == 80) {
                g0Var.z(915L, 29L);
            }
            long millis = TimeUnit.MINUTES.toMillis(10L);
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = millis + System.currentTimeMillis();
            r4 r4VarH = r4.H("__appbrand__preload__interval__limiter__");
            r4VarH.getClass();
            r4VarH.putLong("hold_until_ms", jCurrentTimeMillis);
        }
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
