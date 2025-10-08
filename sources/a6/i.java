package a6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import t5.a0;

/* loaded from: classes11.dex */
public class i extends d {

    /* renamed from: i, reason: collision with root package name */
    public static final String f1350i = a0.e("StorageNotLowTracker");

    @Override // a6.f
    public Object a() {
        Intent intentRegisterReceiver = this.f1342b.registerReceiver(null, e());
        if (intentRegisterReceiver == null || intentRegisterReceiver.getAction() == null) {
            return Boolean.TRUE;
        }
        String action = intentRegisterReceiver.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            return Boolean.FALSE;
        }
        if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // a6.d
    public IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // a6.d
    public void f(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        a0.c().a(f1350i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            b(Boolean.FALSE);
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            b(Boolean.TRUE);
        }
    }
}
