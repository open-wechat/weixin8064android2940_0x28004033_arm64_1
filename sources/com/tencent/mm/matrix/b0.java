package com.tencent.mm.matrix;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class b0 implements sh.e {
    public b0(o oVar) {
    }

    public void a() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        TimeUnit timeUnit;
        long j16;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1403L, 38L, 1L);
        m2.e("OpenglLeakPlugin.TAG", "onHookSuccess call & report", null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            timeUnit = TimeUnit.MINUTES;
            j16 = 2;
        } else {
            timeUnit = TimeUnit.MINUTES;
            j16 = 15;
        }
        uh.i iVar = new uh.i(timeUnit.toMillis(j16));
        iVar.f372951g = new z(this);
        iVar.a((Application) a3.f181960a.getApplicationContext());
        iVar.f372952h = new a0(this);
    }
}
