package nt4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.o;
import nt4.a;
import rd5.t0;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f314656d;

    public b(Context context) {
        this.f314656d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Context context = this.f314656d;
        context.registerReceiver(new BroadcastReceiver() { // from class: com.tencent.mm.sdk.systemservicecache.NetworkCache$initCache$1$1$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                o.g(context2, "context");
                o.g(intent, "intent");
                ((t0) t0.f344539d).h(new a(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            }
        }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }
}
