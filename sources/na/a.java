package na;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class a extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f309465b = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final Context f309466a;

    public a(Context context) {
        this.f309466a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (b.f309472m) {
            Iterator it = ((t0.b) b.f309473n).values().iterator();
            while (it.hasNext()) {
                ((b) it.next()).f();
            }
        }
        this.f309466a.unregisterReceiver(this);
    }
}
