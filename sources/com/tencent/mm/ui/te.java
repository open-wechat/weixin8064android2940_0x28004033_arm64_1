package com.tencent.mm.ui;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class te {

    /* renamed from: d, reason: collision with root package name */
    public static final te f196678d = new te();

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f196679a = new WeakReference(null);

    /* renamed from: c, reason: collision with root package name */
    public boolean f196681c = true;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f196680b = new se(this, Looper.getMainLooper());

    public final boolean a(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f196679a != null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainThreadSyncBarrier", "Sync barrier ref is empty.", null);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainThreadSyncBarrier", "Call " + str + " in main thread!", null);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return true;
    }

    public void b() {
        if (a("removeSyncBarrier()")) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainThreadSyncBarrier", "removeSyncBarrier()", null);
        Message message = (Message) this.f196679a.get();
        if (message == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainThreadSyncBarrier", "Sync barrier message is empty.", null);
            return;
        }
        Handler handler = this.f196680b;
        handler.removeMessages(255);
        this.f196679a = new WeakReference(null);
        if (message.getTarget() == null) {
            message.setTarget(handler);
        }
        handler.sendEmptyMessageAtTime(0, 0L);
        com.tencent.mm.sdk.platformtools.r3.b(false);
    }

    public void c() {
        if (a("sendSyncBarrier()")) {
            return;
        }
        boolean zC = com.tencent.mm.sdk.platformtools.r3.c();
        this.f196681c = zC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainThreadSyncBarrier", "bIsSyncBarrierEnabled = %s", Boolean.valueOf(zC));
        if (!this.f196681c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainThreadSyncBarrier", "SyncBarrier hack not enabled", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainThreadSyncBarrier", "sendSyncBarrier()", null);
        if (this.f196679a.get() != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainThreadSyncBarrier", "Exist a sync barrier message. Wrong state.", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        Handler handler = this.f196680b;
        Message messageObtainMessage = handler.obtainMessage();
        handler.sendMessageAtFrontOfQueue(messageObtainMessage);
        messageObtainMessage.setTarget(null);
        messageObtainMessage.arg1 = -1;
        this.f196679a = new WeakReference(messageObtainMessage);
        com.tencent.mm.sdk.platformtools.r3.b(true);
        Message messageObtain = Message.obtain();
        messageObtain.setAsynchronous(true);
        messageObtain.what = 255;
        handler.sendMessageDelayed(messageObtain, 600L);
    }
}
