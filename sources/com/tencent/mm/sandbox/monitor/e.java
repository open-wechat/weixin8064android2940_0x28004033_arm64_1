package com.tencent.mm.sandbox.monitor;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f181808d;

    public e(Map map) {
        this.f181808d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.sandbox.updater.AppUpdaterUI");
        className.addFlags(268435456);
        Map map = this.f181808d;
        className.putExtra("intent_extra_desc", (String) map.get(".Response.desc"));
        className.putExtra("intent_update_type", 999);
        className.putExtra("intent_extra_download_url", new String[]{(String) map.get(".Response.url")});
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/sandbox/monitor/CrashUpload$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/sandbox/monitor/CrashUpload$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
