package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import java.util.List;
import java.util.Map;
import p0.c;
import t0.b;
import y.d;

/* loaded from: classes11.dex */
public abstract class CustomTabsService extends Service {

    /* renamed from: d */
    public final Map f5624d = new b();

    /* renamed from: e */
    public final d f5625e = new p0.b(this);

    public abstract Bundle a(String str, Bundle bundle);

    public abstract boolean b(c cVar, Uri uri, Bundle bundle, List list);

    public abstract boolean c(c cVar);

    public abstract int d(c cVar, String str, Bundle bundle);

    public abstract boolean e(c cVar, Uri uri);

    public abstract boolean f(c cVar, Bundle bundle);

    public abstract boolean g(c cVar, int i16, Uri uri, Bundle bundle);

    public abstract boolean h(long j16);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f5625e;
    }
}
