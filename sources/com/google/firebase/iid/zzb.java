package com.google.firebase.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import sa.t;
import sa.w;

/* loaded from: classes11.dex */
public abstract class zzb extends Service {

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorService f26292d;

    /* renamed from: e, reason: collision with root package name */
    public Binder f26293e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f26294f;

    /* renamed from: g, reason: collision with root package name */
    public int f26295g;

    /* renamed from: h, reason: collision with root package name */
    public int f26296h;

    public zzb() {
        String simpleName = getClass().getSimpleName();
        this.f26292d = Executors.newSingleThreadExecutor(new NamedThreadFactory(simpleName.length() != 0 ? "Firebase-".concat(simpleName) : new String("Firebase-")));
        this.f26294f = new Object();
        this.f26296h = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.completeWakefulIntent(intent);
        }
        synchronized (this.f26294f) {
            int i16 = this.f26296h - 1;
            this.f26296h = i16;
            if (i16 == 0) {
                stopSelfResult(this.f26295g);
            }
        }
    }

    public Intent b(Intent intent) {
        return intent;
    }

    public boolean c(Intent intent) {
        return false;
    }

    public abstract void d(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        Log.isLoggable("EnhancedIntentService", 3);
        if (this.f26293e == null) {
            this.f26293e = new w(this);
        }
        return this.f26293e;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i16, int i17) {
        synchronized (this.f26294f) {
            this.f26295g = i17;
            this.f26296h++;
        }
        Intent intentB = b(intent);
        if (intentB == null) {
            a(intent);
            return 2;
        }
        if (c(intentB)) {
            a(intent);
            return 2;
        }
        this.f26292d.execute(new t(this, intentB, intent));
        return 3;
    }
}
