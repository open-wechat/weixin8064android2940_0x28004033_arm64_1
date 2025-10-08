package com.tencent.mm.plugin.talkroom.component;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import r34.y;

/* loaded from: classes8.dex */
public class TalkRoomService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public y f162546d;

    static {
        m2.j("MicroMsg.TalkRoomService", "" + Thread.currentThread().getId(), null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Objects.toString(Thread.currentThread());
        return this.f162546d;
    }

    @Override // android.app.Service
    public void onCreate() {
        Objects.toString(Thread.currentThread());
        super.onCreate();
        if (this.f162546d == null) {
            this.f162546d = new y();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Objects.toString(Thread.currentThread());
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        Objects.toString(Thread.currentThread());
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Objects.toString(Thread.currentThread());
        return super.onUnbind(intent);
    }
}
