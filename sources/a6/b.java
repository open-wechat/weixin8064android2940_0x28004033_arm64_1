package a6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import t5.a0;

/* loaded from: classes11.dex */
public class b extends d {

    /* renamed from: i, reason: collision with root package name */
    public static final String f1334i = a0.e("BatteryNotLowTracker");

    @Override // a6.f
    public Object a() {
        Intent intentRegisterReceiver = this.f1342b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(intentRegisterReceiver.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1)) / ((float) intentRegisterReceiver.getIntExtra("scale", -1)) > 0.15f);
        }
        a0.c().b(f1334i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }

    @Override // a6.d
    public IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // a6.d
    public void f(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        a0.c().a(f1334i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.BATTERY_OKAY")) {
            b(Boolean.TRUE);
        } else if (action.equals("android.intent.action.BATTERY_LOW")) {
            b(Boolean.FALSE);
        }
    }
}
