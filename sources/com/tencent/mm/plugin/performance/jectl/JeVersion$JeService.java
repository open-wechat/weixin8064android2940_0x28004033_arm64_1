package com.tencent.mm.plugin.performance.jectl;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import rd5.t0;

/* loaded from: classes11.dex */
public class JeVersion$JeService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f144193d = 0;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ((t0) t0.f344539d).j(new d(this), 60000L);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        ((t0) t0.f344539d).g(new b(this));
        return 2;
    }
}
