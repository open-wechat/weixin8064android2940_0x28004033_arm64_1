package ad1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public class c extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ d f2514a;

    public c(d dVar, b bVar) {
        this.f2514a = dVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (this.f2514a.f2519h) {
            this.f2514a.f2518g = intent;
        }
    }
}
