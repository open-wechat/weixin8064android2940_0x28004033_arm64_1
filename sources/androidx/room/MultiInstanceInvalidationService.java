package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import e5.e;
import e5.k;
import e5.l;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public int f8000d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f8001e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final RemoteCallbackList f8002f = new k(this);

    /* renamed from: g, reason: collision with root package name */
    public final e f8003g = new l(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f8003g;
    }
}
