package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class dd {
    public dd(kotlin.jvm.internal.i iVar) {
    }

    public static void a(dd ddVar, Context context, String str, int i16, long j16, int i17, boolean z16, int i18, Object obj) {
        String str2 = (i18 & 2) != 0 ? "" : str;
        int i19 = (i18 & 4) != 0 ? 0 : i16;
        long j17 = (i18 & 8) != 0 ? 0L : j16;
        int i26 = (i18 & 16) != 0 ? 0 : i17;
        boolean z17 = (i18 & 32) != 0 ? false : z16;
        ddVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) TextStatusOtherTopicFriendsActivity.class);
        intent.putExtra("exclude_topic_id", str2);
        intent.putExtra("key_source", i19);
        intent.putExtra("KEY_RED_DOT_TYPE", j17);
        intent.putExtra("KEY_BTN_STYLE", i26);
        intent.putExtra("KEY_NOTIFY_RED_DOT", z17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$Companion", "start", "(Landroid/content/Context;Ljava/lang/String;IJIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$Companion", "start", "(Landroid/content/Context;Ljava/lang/String;IJIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
