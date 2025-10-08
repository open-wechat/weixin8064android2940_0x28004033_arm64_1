package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import t5.a0;
import u5.w;

/* loaded from: classes11.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8164a = a0.e("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a0.c().a(f8164a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            w wVarC = w.c(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (w.f369963l) {
                wVarC.f369972i = pendingResultGoAsync;
                if (wVarC.f369971h) {
                    pendingResultGoAsync.finish();
                    wVarC.f369972i = null;
                }
            }
        } catch (IllegalStateException e16) {
            a0.c().b(f8164a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e16);
        }
    }
}
