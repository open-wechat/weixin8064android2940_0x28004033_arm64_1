package a6;

import android.content.Context;
import android.net.ConnectivityManager;
import t5.a0;

/* loaded from: classes11.dex */
public class h extends f {

    /* renamed from: i, reason: collision with root package name */
    public static final String f1347i = a0.e("NetworkStateTracker");

    /* renamed from: g, reason: collision with root package name */
    public final ConnectivityManager f1348g;

    /* renamed from: h, reason: collision with root package name */
    public final g f1349h;

    public h(Context context, f6.a aVar) {
        super(context, aVar);
        this.f1348g = (ConnectivityManager) this.f1342b.getSystemService("connectivity");
        this.f1349h = new g(this);
    }

    @Override // a6.f
    public Object a() {
        return e();
    }

    @Override // a6.f
    public void c() {
        String str = f1347i;
        try {
            a0.c().a(str, "Registering network callback", new Throwable[0]);
            this.f1348g.registerDefaultNetworkCallback(this.f1349h);
        } catch (IllegalArgumentException | SecurityException e16) {
            a0.c().b(str, "Received exception while registering network callback", e16);
        }
    }

    @Override // a6.f
    public void d() {
        String str = f1347i;
        try {
            a0.c().a(str, "Unregistering network callback", new Throwable[0]);
            this.f1348g.unregisterNetworkCallback(this.f1349h);
        } catch (IllegalArgumentException | SecurityException e16) {
            a0.c().b(str, "Received exception while unregistering network callback", e16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y5.b e() {
        /*
            r9 = this;
            android.net.ConnectivityManager r0 = r9.f1348g
            android.net.NetworkInfo r1 = r0.getActiveNetworkInfo()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L12
            boolean r4 = r1.isConnected()
            if (r4 == 0) goto L12
            r4 = r2
            goto L13
        L12:
            r4 = r3
        L13:
            android.net.Network r5 = r0.getActiveNetwork()     // Catch: java.lang.SecurityException -> L29
            android.net.NetworkCapabilities r5 = r0.getNetworkCapabilities(r5)     // Catch: java.lang.SecurityException -> L29
            if (r5 == 0) goto L27
            r6 = 16
            boolean r5 = r5.hasCapability(r6)     // Catch: java.lang.SecurityException -> L29
            if (r5 == 0) goto L27
            r5 = r2
            goto L3a
        L27:
            r5 = r3
            goto L3a
        L29:
            r5 = move-exception
            t5.a0 r6 = t5.a0.c()
            java.lang.Throwable[] r7 = new java.lang.Throwable[r2]
            r7[r3] = r5
            java.lang.String r5 = a6.h.f1347i
            java.lang.String r8 = "Unable to validate active network"
            r6.b(r5, r8, r7)
            goto L27
        L3a:
            boolean r0 = b4.a.a(r0)
            if (r1 == 0) goto L47
            boolean r1 = r1.isRoaming()
            if (r1 != 0) goto L47
            goto L48
        L47:
            r2 = r3
        L48:
            y5.b r1 = new y5.b
            r1.<init>(r4, r5, r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a6.h.e():y5.b");
    }
}
