package ru0;

import android.util.Pair;
import com.tencent.map.geolocation.sapp.TencentLocationManager;

/* loaded from: classes11.dex */
public class w implements Runnable {
    public w(u uVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        TencentLocationManager.getInstance(u.f349636d, new Pair(TencentLocationManager.TYPE_OAID, "")).removeUpdates(null);
    }
}
