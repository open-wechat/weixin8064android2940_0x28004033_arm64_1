package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import b6.b;
import b6.c;
import b6.d;
import d6.a;
import java.util.ArrayList;
import java.util.UUID;
import t5.a0;
import u5.e;
import u5.w;

/* loaded from: classes11.dex */
public class SystemForegroundService extends LifecycleService implements c {

    /* renamed from: i, reason: collision with root package name */
    public static final String f8172i = a0.e("SystemFgService");

    /* renamed from: e, reason: collision with root package name */
    public Handler f8173e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8174f;

    /* renamed from: g, reason: collision with root package name */
    public d f8175g;

    /* renamed from: h, reason: collision with root package name */
    public NotificationManager f8176h;

    public final void a() {
        this.f8173e = new Handler(Looper.getMainLooper());
        this.f8176h = (NotificationManager) getApplicationContext().getSystemService("notification");
        d dVar = new d(getApplicationContext());
        this.f8175g = dVar;
        if (dVar.f12743p == null) {
            dVar.f12743p = this;
        } else {
            a0.c().b(d.f12733q, "A callback already exists.", new Throwable[0]);
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        d dVar = this.f8175g;
        dVar.f12743p = null;
        synchronized (dVar.f12737g) {
            dVar.f12742o.c();
        }
        e eVar = dVar.f12735e.f369969f;
        synchronized (eVar.f369937q) {
            ((ArrayList) eVar.f369936p).remove(dVar);
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        super.onStartCommand(intent, i16, i17);
        boolean z16 = this.f8174f;
        String str = f8172i;
        if (z16) {
            a0.c().d(str, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            d dVar = this.f8175g;
            dVar.f12743p = null;
            synchronized (dVar.f12737g) {
                dVar.f12742o.c();
            }
            e eVar = dVar.f12735e.f369969f;
            synchronized (eVar.f369937q) {
                ((ArrayList) eVar.f369936p).remove(dVar);
            }
            a();
            this.f8174f = false;
        }
        if (intent == null) {
            return 3;
        }
        d dVar2 = this.f8175g;
        dVar2.getClass();
        String action = intent.getAction();
        boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = d.f12733q;
        w wVar = dVar2.f12735e;
        if (zEquals) {
            a0.c().d(str2, String.format("Started foreground service %s", intent), new Throwable[0]);
            ((f6.c) dVar2.f12736f).a(new b(dVar2, wVar.f369966c, intent.getStringExtra("KEY_WORKSPEC_ID")));
            dVar2.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            dVar2.e(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            a0.c().d(str2, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            UUID uuidFromString = UUID.fromString(stringExtra);
            wVar.getClass();
            ((f6.c) wVar.f369967d).a(new a(wVar, uuidFromString));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        a0.c().d(str2, "Stopping foreground service", new Throwable[0]);
        c cVar = dVar2.f12743p;
        if (cVar == null) {
            return 3;
        }
        SystemForegroundService systemForegroundService = (SystemForegroundService) cVar;
        systemForegroundService.f8174f = true;
        a0.c().a(str, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            systemForegroundService.stopForeground(true);
        }
        systemForegroundService.stopSelf();
        return 3;
    }
}
