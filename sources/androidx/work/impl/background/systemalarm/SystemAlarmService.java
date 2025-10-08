package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import d6.o;
import java.util.HashMap;
import java.util.WeakHashMap;
import t5.a0;
import w5.i;
import w5.k;

/* loaded from: classes11.dex */
public class SystemAlarmService extends LifecycleService implements i {

    /* renamed from: g */
    public static final String f8165g = a0.e("SystemAlarmService");

    /* renamed from: e */
    public k f8166e;

    /* renamed from: f */
    public boolean f8167f;

    public final void a() {
        k kVar = new k(this);
        this.f8166e = kVar;
        if (kVar.f389003p == null) {
            kVar.f389003p = this;
        } else {
            a0.c().b(k.f388993q, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        }
    }

    public void b() {
        this.f8167f = true;
        a0.c().a(f8165g, "All commands completed in dispatcher", new Throwable[0]);
        String str = o.f208260a;
        HashMap map = new HashMap();
        WeakHashMap weakHashMap = o.f208261b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                a0.c().f(o.f208260a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        a();
        this.f8167f = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f8167f = true;
        this.f8166e.c();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        super.onStartCommand(intent, i16, i17);
        if (this.f8167f) {
            a0.c().d(f8165g, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f8166e.c();
            a();
            this.f8167f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f8166e.a(intent, i17);
        return 3;
    }
}
