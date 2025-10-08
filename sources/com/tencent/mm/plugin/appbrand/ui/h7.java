package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f84537d;

    public h7(Intent intent) {
        this.f84537d = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.f84537d;
        intent.addFlags(268435456);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandStorageUsageUI$Companion$show$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/ui/AppBrandStorageUsageUI$Companion$show$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
