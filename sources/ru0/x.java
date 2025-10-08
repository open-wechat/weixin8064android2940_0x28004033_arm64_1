package ru0;

import android.util.Pair;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.map.geolocation.sapp.TencentLocationManager;

/* loaded from: classes11.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TencentLocationListener f349641d;

    public x(u uVar, TencentLocationListener tencentLocationListener) {
        this.f349641d = tencentLocationListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        TencentLocationManager.getInstance(u.f349636d, new Pair(TencentLocationManager.TYPE_OAID, "")).removeUpdates(this.f349641d);
    }
}
