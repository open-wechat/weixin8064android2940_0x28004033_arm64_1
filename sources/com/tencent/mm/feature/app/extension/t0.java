package com.tencent.mm.feature.app.extension;

import android.content.res.Configuration;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes9.dex */
public class t0 implements sg0.q {

    /* renamed from: d, reason: collision with root package name */
    public static Locale f61920d;

    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
        if (f61920d == null) {
            return;
        }
        Locale localeInitLanguage = MMActivity.initLanguage(applicationLike.getApplication().getBaseContext());
        f61920d.toString();
        localeInitLanguage.toString();
        if (localeInitLanguage.equals(f61920d)) {
            return;
        }
        m2.s("ToolsProfileAppStatusCallback", "language changed, restart process", null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(-1);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/feature/app/extension/ToolsProfileAppStatusCallback", "onConfigurationChanged", "(Lcom/tencent/tinker/entry/ApplicationLike;Landroid/content/res/Configuration;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/feature/app/extension/ToolsProfileAppStatusCallback", "onConfigurationChanged", "(Lcom/tencent/tinker/entry/ApplicationLike;Landroid/content/res/Configuration;)V", "java/lang/System_EXEC_", "exit", "(I)V");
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
