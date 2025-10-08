package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d6.f;
import t5.a0;
import t5.z;

/* loaded from: classes11.dex */
public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {
    static {
        a0.e("ForceStopRunnable$Rcvr");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            return;
        }
        int i16 = ((z) a0.c()).f361530b;
        f.c(context);
    }
}
