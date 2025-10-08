package com.tencent.mm.modelstat;

import android.content.ComponentName;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f67422a;

    /* renamed from: b, reason: collision with root package name */
    public long f67423b;

    /* renamed from: c, reason: collision with root package name */
    public long f67424c;

    /* renamed from: d, reason: collision with root package name */
    public long f67425d;

    /* renamed from: e, reason: collision with root package name */
    public long f67426e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f67427f;

    /* renamed from: g, reason: collision with root package name */
    public long f67428g;

    public t(int i16, boolean z16, long j16) {
        this.f67422a = i16;
        this.f67427f = z16;
        this.f67425d = j16;
    }

    public void a() {
        if (this.f67426e == 0) {
            boolean z16 = x8.f182599a;
            this.f67423b = System.currentTimeMillis();
            this.f67428g = SystemClock.elapsedRealtime();
        }
        this.f67426e++;
    }

    public void b(boolean z16, long j16) {
        if (z16) {
            return;
        }
        if (this.f67425d == 0) {
            this.f67425d = j16;
        }
        boolean z17 = x8.f182599a;
        this.f67428g = SystemClock.elapsedRealtime() - this.f67428g;
        this.f67424c = System.currentTimeMillis();
        String str = WatchDogPushReceiver.f67336a;
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.WatchDogPushReceiver");
        intent.setComponent(new ComponentName(a3.f181961b, WatchDogPushReceiver.a()));
        intent.putExtra("type", 1);
        int i16 = this.f67422a;
        intent.putExtra("rtType", i16);
        intent.putExtra("beginTime", this.f67423b);
        intent.putExtra("endTime", this.f67424c);
        intent.putExtra("rtType", i16);
        intent.putExtra("dataLen", this.f67425d);
        intent.putExtra("isSend", this.f67427f);
        intent.putExtra("cost", this.f67428g);
        intent.putExtra("doSceneCount", this.f67426e);
        a3.f181960a.sendBroadcast(intent);
    }
}
