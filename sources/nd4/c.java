package nd4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class c extends BroadcastReceiver {
    public c(b bVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || "android.intent.action.BATTERY_OKAY".equals(intent.getAction())) {
            return;
        }
        "android.intent.action.BATTERY_LOW".equals(intent.getAction());
    }
}
