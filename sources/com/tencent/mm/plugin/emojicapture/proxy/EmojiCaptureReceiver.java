package com.tencent.mm.plugin.emojicapture.proxy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/proxy/EmojiCaptureReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiCaptureReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final String f93061a = "MicroMsg.EmojiCaptureReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        String action = intent.getAction();
        String str = this.f93061a;
        m2.j(str, "onReceive: " + action, null);
        if (o.b(action, "com.tencent.mm.Emoji_Capture_Res")) {
            m2.j(str, "onReceive: res update " + intent.getIntExtra("res_sub_type", 0) + ' ' + intent.getBooleanExtra("res_result", false), null);
            return;
        }
        if (o.b(action, "com.tencent.mm.Emoji_Capture_Upload")) {
            long longExtra = intent.getLongExtra("upload_time_enter", 0L);
            boolean booleanExtra = intent.getBooleanExtra("upload_success", false);
            String stringExtra = intent.getStringExtra("upload_md5");
            e.f293510a.a(longExtra, booleanExtra, stringExtra);
            m2.j(str, "onReceive: upload " + longExtra + ", " + booleanExtra + ", " + stringExtra, null);
        }
    }
}
