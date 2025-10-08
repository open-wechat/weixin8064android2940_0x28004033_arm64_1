package com.tencent.mm.plugin.downloader.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class FileDownloadNotificationClickReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.FileDownloadNotificationClickReceiver", "onReceive", null);
        if (!c2.a(intent)) {
            m2.j("MicroMsg.FileDownloadNotificationClickReceiver", "checkIntentSafe error", null);
            return;
        }
        m2.j("MicroMsg.FileDownloadNotificationClickReceiver", "topActivityName = " + x8.l0(context), null);
        if (intent.hasExtra("extra_download_id")) {
            Bundle extras = intent.getExtras();
            Intent intent2 = new Intent(context, (Class<?>) FileDownloadConfirmUI.class);
            intent2.putExtras(extras);
            intent2.setFlags(268435456);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/downloader/ui/FileDownloadNotificationClickReceiver", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context, "com/tencent/mm/plugin/downloader/ui/FileDownloadNotificationClickReceiver", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
