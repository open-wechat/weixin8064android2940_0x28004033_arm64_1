package com.tencent.mm.xwebutil;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class t0 {
    public static void a(Context context, int i16) {
        m2.j("MicroMsg.XWeb.MM.XWebUpdateHelper", "checkUpdateNow, type:" + i16 + ", stack:" + Log.getStackTraceString(new Throwable("please ignore this exception")), null);
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "com.tencent.mm.sandbox.updater.UpdaterService");
        intent.putExtra("intent_extra_download_type", i16);
        gu4.f0.e(intent, "support", true, oq4.l.e("support"));
    }
}
