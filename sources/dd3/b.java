package dd3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class b extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ c f210281a;

    public b(c cVar) {
        this.f210281a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        c.f210283e.post(new a(this, intent));
    }
}
