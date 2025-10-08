package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import f6.c;
import t5.a0;
import u5.w;
import w5.d;

/* loaded from: classes11.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8163a = a0.e("ConstrntProxyUpdtRecvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            a0.c().a(f8163a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        } else {
            ((c) w.c(context).f369967d).a(new d(this, intent, context, goAsync()));
        }
    }
}
