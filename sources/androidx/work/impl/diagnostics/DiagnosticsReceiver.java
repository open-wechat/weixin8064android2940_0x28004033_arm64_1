package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import t5.a0;
import t5.c0;
import t5.d0;
import u5.w;

/* loaded from: classes11.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8171a = a0.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String str = f8171a;
        a0.c().a(str, "Requesting diagnostics", new Throwable[0]);
        try {
            w.c(context).a((d0) new c0(DiagnosticsWorker.class).a());
        } catch (IllegalStateException e16) {
            a0.c().b(str, "WorkManager is not initialized", e16);
        }
    }
}
