package w5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import t5.a0;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f388971d;

    /* renamed from: e */
    public final /* synthetic */ Context f388972e;

    /* renamed from: f */
    public final /* synthetic */ BroadcastReceiver.PendingResult f388973f;

    public d(ConstraintProxyUpdateReceiver constraintProxyUpdateReceiver, Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.f388971d = intent;
        this.f388972e = context;
        this.f388973f = pendingResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        BroadcastReceiver.PendingResult pendingResult = this.f388973f;
        Context context = this.f388972e;
        Intent intent = this.f388971d;
        try {
            boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            a0.c().a(ConstraintProxyUpdateReceiver.f8163a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
            d6.h.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
            d6.h.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
            d6.h.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
            d6.h.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
        } finally {
            pendingResult.finish();
        }
    }
}
