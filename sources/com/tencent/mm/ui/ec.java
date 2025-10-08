package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import com.tencent.mm.sandbox.updater.AppInstallerUI;
import com.tencent.mm.sandbox.updater.Updater;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class ec implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fc f195432d;

    public ec(fc fcVar) {
        this.f195432d = fcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (bv4.n0.c(e73.f.class) != null) {
            e73.f fVar = (e73.f) bv4.n0.c(e73.f.class);
            Context context = this.f195432d.f195479f;
            ((SubCoreSandBox) fVar).getClass();
            int i16 = Updater.f181840o;
            Intent intent = new Intent(context, (Class<?>) AppInstallerUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/sandbox/updater/Updater", "goInstall", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/sandbox/updater/Updater", "goInstall", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
