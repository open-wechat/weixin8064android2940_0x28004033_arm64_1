package rs4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        UpdaterService updaterService = UpdaterService.f181849p;
        if (updaterService != null) {
            boolean z16 = w4.i(context) == 0;
            HashMap map = (HashMap) updaterService.f181851i;
            if (map.size() <= 0) {
                return;
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((w) it.next()).g(z16);
            }
        }
    }
}
