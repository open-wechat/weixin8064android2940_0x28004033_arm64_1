package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public abstract class o3 {

    /* renamed from: a, reason: collision with root package name */
    public static long f179092a;

    public static void a(Intent intent) {
        long longExtra = intent.getLongExtra("msg_id", 0L);
        String stringExtra = intent.getStringExtra("msg_talker");
        boolean booleanExtra = intent.getBooleanExtra("msg_share_forbidden", false);
        boolean booleanExtra2 = intent.getBooleanExtra("open_in_device", false);
        String stringExtra2 = intent.getStringExtra("file_path");
        String stringExtra3 = intent.getStringExtra("file_ext");
        String stringExtra4 = intent.getStringExtra("file_name");
        byte[] byteArrayExtra = intent.getByteArrayExtra("key_multi_task_common_info");
        int intExtra = intent.getIntExtra("sence", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TBSFileBrowseHelper", "openFileByMiniQB filePath:" + stringExtra2 + ", fileExt:" + stringExtra3 + ", sence:" + intExtra, null);
        if (System.currentTimeMillis() - f179092a < 1000) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TBSFileBrowseHelper", "openFileByMiniQB ignore, too close", null);
            return;
        }
        if (x8.K0(stringExtra2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TBSFileBrowseHelper", "openFileByMiniQB failed, filePath is empty", null);
            return;
        }
        f179092a = System.currentTimeMillis();
        Intent intent2 = new Intent();
        intent2.setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI");
        intent2.putExtra("msg_id", longExtra);
        intent2.putExtra("msg_talker", stringExtra);
        intent2.putExtra("msg_share_forbidden", booleanExtra);
        intent2.putExtra("open_in_device", booleanExtra2);
        intent2.putExtra("file_path", stringExtra2);
        intent2.putExtra("file_ext", stringExtra3);
        intent2.putExtra("file_name", stringExtra4);
        intent2.putExtra("sence", intExtra);
        intent2.putExtra("key_multi_task_common_info", byteArrayExtra);
        if (9 == intExtra && byteArrayExtra == null) {
            xh1.m.b(com.tencent.mm.sdk.platformtools.a3.f181960a, intent2, true);
        }
        intent2.addFlags(268435456);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/model/TBSFileBrowseHelper", "loadByMiniQB", "(JLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I[B)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/pluginsdk/model/TBSFileBrowseHelper", "loadByMiniQB", "(JLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I[B)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
