package com.tencent.mm.pluginsdk.model;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes6.dex */
public class h3 implements PendingIntent.OnFinished {
    public h3(g3 g3Var) {
    }

    @Override // android.app.PendingIntent.OnFinished
    public void onSendFinished(PendingIntent pendingIntent, Intent intent, int i16, String str, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQBrowserHelper", "onSendFinished resultCode: %d, , resultData: %s", Integer.valueOf(i16), str);
    }
}
