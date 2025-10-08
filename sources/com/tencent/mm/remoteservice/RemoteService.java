package com.tencent.mm.remoteservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import or4.g;
import or4.i;

/* loaded from: classes8.dex */
public class RemoteService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public final g f181738d = new i(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Thread.currentThread().getId();
        return this.f181738d;
    }

    @Override // android.app.Service
    public void onDestroy() {
        Thread.currentThread().getId();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        Thread.currentThread().getId();
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Thread.currentThread().getId();
        return super.onUnbind(intent);
    }
}
