package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes6.dex */
public final /* synthetic */ class l3$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "re-send broadcast wechat.shell.DISABLE_ACTIVITY_NOTIFIER", null);
            com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(new Intent("wechat.shell.DISABLE_ACTIVITY_NOTIFIER"), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Shell", th6, "", new Object[0]);
        }
    }
}
