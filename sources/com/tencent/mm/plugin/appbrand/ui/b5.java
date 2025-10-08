package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class b5 {
    public b5(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, Intent intent) {
        Bundle extras;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = new Intent(context, (Class<?>) AppBrandLauncherFolderUI.class);
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        if (intent == null || (extras = intent.getExtras()) == null) {
            extras = Bundle.EMPTY;
        }
        intent2.putExtras(extras);
        intent2.putExtra("KEY_MODE", 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI$Companion", "startCollectionList", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI$Companion", "startCollectionList", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void b(Context context, Intent intent) {
        Bundle extras;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = new Intent(context, (Class<?>) AppBrandLauncherFolderUI.class);
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        if (intent == null || (extras = intent.getExtras()) == null) {
            extras = Bundle.EMPTY;
        }
        intent2.putExtras(extras);
        intent2.putExtra("KEY_MODE", 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI$Companion", "startRecentsList", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI$Companion", "startRecentsList", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
