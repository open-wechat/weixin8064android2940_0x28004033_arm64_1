package cd3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class q0 extends BroadcastReceiver {
    public q0(p0 p0Var) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        r0.f23102b = intent.getExtras().getBoolean(xc3.r.INSTANCE.r6("3<<;14\"<<"));
    }
}
