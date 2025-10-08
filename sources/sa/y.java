package sa;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes11.dex */
public final class y implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final Context f354208d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f354209e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f354210f;

    /* renamed from: g, reason: collision with root package name */
    public final Queue f354211g;

    /* renamed from: h, reason: collision with root package name */
    public w f354212h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f354213i;

    public y(Context context, String str) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0);
        this.f354211g = new ArrayDeque();
        this.f354213i = false;
        Context applicationContext = context.getApplicationContext();
        this.f354208d = applicationContext;
        this.f354209e = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f354210f = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        Log.isLoggable("EnhancedIntentService", 3);
        while (!((ArrayDeque) this.f354211g).isEmpty()) {
            Log.isLoggable("EnhancedIntentService", 3);
            w wVar = this.f354212h;
            if (wVar == null || !wVar.isBinderAlive()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    boolean z16 = this.f354213i;
                }
                if (!this.f354213i) {
                    this.f354213i = true;
                    try {
                        if (ConnectionTracker.getInstance().bindService(this.f354208d, this.f354209e, this, 65)) {
                            return;
                        }
                    } catch (SecurityException unused) {
                    }
                    while (!((ArrayDeque) this.f354211g).isEmpty()) {
                        ((u) ((ArrayDeque) this.f354211g).poll()).a();
                    }
                }
                return;
            }
            Log.isLoggable("EnhancedIntentService", 3);
            this.f354212h.a((u) ((ArrayDeque) this.f354211g).poll());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            this.f354213i = false;
            this.f354212h = (w) iBinder;
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                new StringBuilder(String.valueOf(componentName).length() + 20);
            }
            a();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            new StringBuilder(String.valueOf(componentName).length() + 23);
        }
        a();
    }
}
