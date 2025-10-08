package u4;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final IntentFilter f369736a;

    /* renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f369737b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f369738c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f369739d;

    public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f369736a = intentFilter;
        this.f369737b = broadcastReceiver;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append("Receiver{");
        sb6.append(this.f369737b);
        sb6.append(" filter=");
        sb6.append(this.f369736a);
        if (this.f369739d) {
            sb6.append(" DEAD");
        }
        sb6.append("}");
        return sb6.toString();
    }
}
