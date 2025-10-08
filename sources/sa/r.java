package sa;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f354191d;

    /* renamed from: e, reason: collision with root package name */
    public final PowerManager.WakeLock f354192e;

    /* renamed from: f, reason: collision with root package name */
    public final FirebaseInstanceId f354193f;

    /* renamed from: g, reason: collision with root package name */
    public final f f354194g;

    public r(FirebaseInstanceId firebaseInstanceId, f fVar, long j16) {
        this.f354193f = firebaseInstanceId;
        this.f354194g = fVar;
        this.f354191d = j16;
        na.b bVar = firebaseInstanceId.f26284a;
        bVar.d();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) bVar.f309474a.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f354192e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        FirebaseInstanceId firebaseInstanceId = this.f354193f;
        q qVarK = firebaseInstanceId.k();
        if (qVarK != null && !qVarK.b(this.f354194g.e())) {
            return true;
        }
        try {
            String strL = firebaseInstanceId.l();
            if (strL == null) {
                return false;
            }
            Log.isLoggable("FirebaseInstanceId", 3);
            if (qVarK == null || !strL.equals(qVarK.f354186a)) {
                na.b bVar = firebaseInstanceId.f26284a;
                bVar.d();
                Context context = bVar.f309474a;
                Intent intent = new Intent("com.google.firebase.iid.TOKEN_REFRESH");
                Intent intent2 = new Intent("com.google.firebase.INSTANCE_ID_EVENT");
                intent2.setClass(context, FirebaseInstanceIdReceiver.class);
                intent2.putExtra("wrapped_intent", intent);
                context.sendBroadcast(intent2);
            }
            return true;
        } catch (IOException | SecurityException e16) {
            String strValueOf = String.valueOf(e16.getMessage());
            if (strValueOf.length() != 0) {
                "Token retrieval failed: ".concat(strValueOf);
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b A[Catch: IOException -> 0x0052, TryCatch #0 {IOException -> 0x0052, blocks: (B:12:0x001e, B:28:0x0047, B:30:0x004e, B:29:0x004b, B:17:0x002b, B:20:0x0035), top: B:60:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r7 = this;
        L0:
            com.google.firebase.iid.FirebaseInstanceId r0 = r7.f354193f
            monitor-enter(r0)
            sa.p r1 = com.google.firebase.iid.FirebaseInstanceId.f26282h     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = r1.b()     // Catch: java.lang.Throwable -> Lbf
            r2 = 1
            if (r1 != 0) goto Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbf
            return r2
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r0 = "!"
            java.lang.String[] r0 = r1.split(r0)
            int r3 = r0.length
            r4 = 2
            r5 = 0
            if (r3 != r4) goto L67
            r3 = r0[r5]
            r0 = r0[r2]
            int r4 = r3.hashCode()     // Catch: java.io.IOException -> L52
            r6 = 83
            if (r4 == r6) goto L35
            r6 = 85
            if (r4 == r6) goto L2b
            goto L3f
        L2b:
            java.lang.String r4 = "U"
            boolean r3 = r3.equals(r4)     // Catch: java.io.IOException -> L52
            if (r3 == 0) goto L3f
            r3 = r2
            goto L40
        L35:
            java.lang.String r4 = "S"
            boolean r3 = r3.equals(r4)     // Catch: java.io.IOException -> L52
            if (r3 == 0) goto L3f
            r3 = r5
            goto L40
        L3f:
            r3 = -1
        L40:
            com.google.firebase.iid.FirebaseInstanceId r4 = r7.f354193f
            if (r3 == 0) goto L4b
            if (r3 == r2) goto L47
            goto L67
        L47:
            r4.h(r0)     // Catch: java.io.IOException -> L52
            goto L4e
        L4b:
            r4.g(r0)     // Catch: java.io.IOException -> L52
        L4e:
            com.google.firebase.iid.FirebaseInstanceId.m()     // Catch: java.io.IOException -> L52
            goto L67
        L52:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r2 = r0.length()
            if (r2 == 0) goto L66
            java.lang.String r2 = "Topic sync failed: "
            r2.concat(r0)
        L66:
            r2 = r5
        L67:
            if (r2 != 0) goto L6a
            return r5
        L6a:
            sa.p r0 = com.google.firebase.iid.FirebaseInstanceId.f26282h
            monitor-enter(r0)
            android.content.SharedPreferences r2 = r0.f354178a     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "topic_operaion_queue"
            java.lang.String r4 = ""
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = ","
            int r4 = r1.length()     // Catch: java.lang.Throwable -> Lbc
            if (r4 == 0) goto L84
            java.lang.String r3 = r3.concat(r1)     // Catch: java.lang.Throwable -> Lbc
            goto L8a
        L84:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> Lbc
            r4.<init>(r3)     // Catch: java.lang.Throwable -> Lbc
            r3 = r4
        L8a:
            boolean r3 = r2.startsWith(r3)     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto Lb9
            java.lang.String r3 = ","
            int r4 = r1.length()     // Catch: java.lang.Throwable -> Lbc
            if (r4 == 0) goto L9d
            java.lang.String r1 = r3.concat(r1)     // Catch: java.lang.Throwable -> Lbc
            goto La2
        L9d:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> Lbc
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lbc
        La2:
            int r1 = r1.length()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = r2.substring(r1)     // Catch: java.lang.Throwable -> Lbc
            android.content.SharedPreferences r2 = r0.f354178a     // Catch: java.lang.Throwable -> Lbc
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "topic_operaion_queue"
            android.content.SharedPreferences$Editor r1 = r2.putString(r3, r1)     // Catch: java.lang.Throwable -> Lbc
            r1.apply()     // Catch: java.lang.Throwable -> Lbc
        Lb9:
            monitor-exit(r0)
            goto L0
        Lbc:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        Lbf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sa.r.b():boolean");
    }

    public final boolean c() {
        na.b bVar = this.f354193f.f26284a;
        bVar.d();
        ConnectivityManager connectivityManager = (ConnectivityManager) bVar.f309474a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        FirebaseInstanceId firebaseInstanceId = this.f354193f;
        PowerManager.WakeLock wakeLock = this.f354192e;
        ie0.a.c(wakeLock, "com/google/firebase/iid/zzaq", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        wakeLock.acquire();
        ie0.a.f(wakeLock, "com/google/firebase/iid/zzaq", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        try {
            synchronized (firebaseInstanceId) {
                z16 = true;
                firebaseInstanceId.f26288e = true;
            }
            if (this.f354194g.d() == 0) {
                z16 = false;
            }
            if (!z16) {
                synchronized (firebaseInstanceId) {
                    firebaseInstanceId.f26288e = false;
                }
                return;
            }
            if (c()) {
                if (a() && b()) {
                    synchronized (firebaseInstanceId) {
                        firebaseInstanceId.f26288e = false;
                    }
                } else {
                    firebaseInstanceId.f(this.f354191d);
                }
                return;
            }
            s sVar = new s(this);
            FirebaseInstanceId.m();
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            na.b bVar = sVar.f354195a.f354193f.f26284a;
            bVar.d();
            bVar.f309474a.registerReceiver(sVar, intentFilter);
            return;
        } finally {
        }
        PowerManager.WakeLock wakeLock2 = this.f354192e;
        ie0.a.c(wakeLock2, "com/google/firebase/iid/zzaq", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock2.release();
        ie0.a.f(wakeLock2, "com/google/firebase/iid/zzaq", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
    }
}
