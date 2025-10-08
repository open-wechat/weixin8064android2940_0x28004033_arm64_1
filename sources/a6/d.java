package a6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import t5.a0;

/* loaded from: classes11.dex */
public abstract class d extends f {

    /* renamed from: h, reason: collision with root package name */
    public static final String f1336h = a0.e("BrdcstRcvrCnstrntTrckr");

    /* renamed from: g, reason: collision with root package name */
    public final BroadcastReceiver f1337g;

    public d(Context context, f6.a aVar) {
        super(context, aVar);
        this.f1337g = new c(this);
    }

    @Override // a6.f
    public void c() {
        a0.c().a(f1336h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f1342b.registerReceiver(this.f1337g, e());
    }

    @Override // a6.f
    public void d() {
        a0.c().a(f1336h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f1342b.unregisterReceiver(this.f1337g);
    }

    public abstract IntentFilter e();

    public abstract void f(Context context, Intent intent);
}
