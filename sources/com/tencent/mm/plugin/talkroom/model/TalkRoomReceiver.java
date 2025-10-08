package com.tencent.mm.plugin.talkroom.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x2;
import eo.g0;
import qj.b;

/* loaded from: classes11.dex */
public class TalkRoomReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f162547a = 0;

    public static void a(Context context) {
        long jA = x2.a();
        if (jA > 600000) {
            return;
        }
        if (jA < 30000) {
            jA = 30000;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.s("MicroMsg.TalkRoomReceiver", "reset bumper, interval:%d, now:%d", Long.valueOf(jA), Long.valueOf(jElapsedRealtime));
        b.d(context, 107, 2, jElapsedRealtime + jA, new Intent(context, (Class<?>) TalkRoomReceiver.class).putExtra("MMBoot_Bump", true), g0.a(268435456), true);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.TalkRoomReceiver", "[ALARM NOTIFICATION] bump:" + intent.getBooleanExtra("MMBoot_Bump", false), null);
        a(context);
    }
}
