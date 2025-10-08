package a6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class c extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ d f1335a;

    public c(d dVar) {
        this.f1335a = dVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            this.f1335a.f(context, intent);
        }
    }
}
