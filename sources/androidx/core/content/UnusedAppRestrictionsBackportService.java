package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import t3.c;
import u3.p;
import u3.q;

/* loaded from: classes14.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public final c f6710d = new q(this);

    public abstract void a(p pVar);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f6710d;
    }
}
