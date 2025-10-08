package com.tencent.mm.plugin.base.stub;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a0 implements PendingIntent.OnFinished {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f88298a;

    public a0(long j16) {
        this.f88298a = j16;
    }

    @Override // android.app.PendingIntent.OnFinished
    public void onSendFinished(PendingIntent pendingIntent, Intent intent, int i16, String str, Bundle bundle) {
        m2.j("MicroMsg.WXBizLogic", "safeStartWXBizEntry use PendingIntent.getActivities for enterId:%d onSendFinished resultCode: %d, resultData: %s", Long.valueOf(this.f88298a), Integer.valueOf(i16), str);
    }
}
