package com.tencent.mm.feature.app.extension;

import android.content.res.Configuration;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import nt0.n8;
import rg0.j1;

/* loaded from: classes9.dex */
public class w0 implements sg0.q {

    /* renamed from: d */
    public static Locale f61928d;

    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
        Locale locale;
        com.tencent.mm.network.o oVarB;
        if ("language_default".equals(k2.o(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a))) {
            m2.j("WorkerProfileAppStatusCallback", "config locale %s", k2.s(configuration.locale));
            Locale localeInitLanguage = MMActivity.initLanguage(applicationLike.getApplication().getBaseContext(), k2.s(configuration.locale));
            m2.j("WorkerProfileAppStatusCallback", "onConfigurationChanged, locale = %s, n = %s, configuration.locale = %s", f61928d, localeInitLanguage, configuration.locale);
            if (localeInitLanguage == null || (locale = f61928d) == null || localeInitLanguage.equals(locale)) {
                return;
            }
            if (AppUIForegroundOwner.INSTANCE.isForeground()) {
                m2.s("WorkerProfileAppStatusCallback", "language changed, but isForeground don't restart process!!!", null);
                return;
            }
            if (j1.a()) {
                try {
                    com.tencent.mm.network.s sVar = n8.e().f66669d;
                    if (sVar != null && (oVarB = sVar.B()) != null) {
                        oVarB.z(new byte[0], new byte[0], new byte[0], n8.b().D(), 0L);
                    }
                } catch (Exception e16) {
                    m2.n("WorkerProfileAppStatusCallback", e16, "", new Object[0]);
                    m2.n("WorkerProfileAppStatusCallback", e16, "what the f$!k", new Object[0]);
                }
            }
            m2.s("WorkerProfileAppStatusCallback", "language changed, restart process", null);
            rq4.b.c(a3.f181960a);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(-1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/feature/app/extension/WorkerProfileAppStatusCallback", "initLanguage", "(Lcom/tencent/tinker/entry/ApplicationLike;Landroid/content/res/Configuration;)V", "java/lang/System_EXEC_", "exit", "(I)V");
            System.exit(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/feature/app/extension/WorkerProfileAppStatusCallback", "initLanguage", "(Lcom/tencent/tinker/entry/ApplicationLike;Landroid/content/res/Configuration;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        }
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
