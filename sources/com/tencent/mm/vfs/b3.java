package com.tencent.mm.vfs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Process;
import android.util.Pair;
import com.tencent.stubs.logger.Log;
import com.tencent.stubs.logger.LogPrinter;
import com.tencent.wcdb.core.Database;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class b3 implements Handler.Callback {
    public static volatile Context E = null;
    public static volatile v2 F = null;
    public static volatile boolean G = true;
    public static volatile int H;
    public static volatile u2 I;
    public final BroadcastReceiver A;
    public volatile HashMap B;
    public volatile boolean C;
    public volatile BroadcastReceiver D;

    /* renamed from: d */
    public final Context f199499d;

    /* renamed from: e */
    public final int f199500e;

    /* renamed from: g */
    public r5 f199502g;

    /* renamed from: h */
    public int f199503h;

    /* renamed from: i */
    public z2 f199504i;

    /* renamed from: n */
    public o5 f199506n;

    /* renamed from: o */
    public o5 f199507o;

    /* renamed from: p */
    public o5 f199508p;

    /* renamed from: q */
    public final File f199509q;

    /* renamed from: r */
    public final HandlerThread f199510r;

    /* renamed from: s */
    public final w2 f199511s;

    /* renamed from: t */
    public final Handler f199512t;

    /* renamed from: u */
    public Message[] f199513u;

    /* renamed from: v */
    public volatile long f199514v;

    /* renamed from: w */
    public volatile long f199515w;

    /* renamed from: x */
    public volatile boolean f199516x;

    /* renamed from: y */
    public volatile x2 f199517y;

    /* renamed from: f */
    public final Object f199501f = new Object();

    /* renamed from: m */
    public final Object f199505m = new Object();

    /* renamed from: z */
    public final AtomicReference f199518z = new AtomicReference();

    public b3(r2 r2Var) {
        Context context = E;
        this.f199499d = context;
        this.f199500e = H;
        if (context == null) {
            throw new IllegalStateException("Call FileSystemManager.setContext(Context) before calling instance()");
        }
        File parentFile = context.getFilesDir().getParentFile();
        this.f199509q = new File(parentFile == null ? context.getCacheDir() : parentFile, ".vfs");
        this.f199513u = new Message[3];
        HandlerThread handlerThread = new HandlerThread("VFS.Maintenance", 1);
        this.f199510r = handlerThread;
        handlerThread.start();
        this.f199512t = new Handler(handlerThread.getLooper(), this);
        this.f199511s = new w2(this, null);
        this.f199514v = -1L;
        this.f199515w = Database.DictDefaultMatchValue;
        this.C = true;
        this.A = new s2(this);
        this.B = g(context);
        o5 o5Var = new o5();
        Map map = o5Var.f199796a;
        n2 n2Var = FileSchemeResolver.CREATOR;
        t5 t5Var = n2.f199766a;
        map.put(null, t5Var);
        map.put("", t5Var);
        map.put("file", t5Var);
        m8 m8Var = WcfSchemeResolver.CREATOR;
        map.put("wcf", m8.f199765a);
        Map map2 = o5Var.f199797b;
        Parcelable.Creator<NullFileSystem> creator = NullFileSystem.CREATOR;
        map2.put("null", j4.f199699a);
        Map map3 = o5Var.f199800e;
        map3.put("data", context.getCacheDir().getParent());
        map3.put("dataCache", context.getCacheDir().getPath());
        this.f199508p = o5Var;
        o5.c(o5Var.f199800e, this.B);
        this.f199506n = new o5();
        this.f199507o = new o5();
        this.f199502g = new r5(this.f199508p);
        this.f199503h = 0;
        this.f199504i = new z2(null, null, 0, null);
    }

    public static HashMap g(Context context) {
        HashMap map = new HashMap();
        File externalCacheDir = context.getExternalCacheDir();
        map.put("extData", externalCacheDir == null ? null : externalCacheDir.getParent());
        map.put("extCache", externalCacheDir == null ? null : externalCacheDir.getPath());
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        map.put("storage", externalStorageDirectory != null ? externalStorageDirectory.getPath() : null);
        return map;
    }

    public m5 a() {
        r5 r5Var;
        synchronized (this.f199501f) {
            r5Var = this.f199502g;
        }
        return r5Var;
    }

    public void b(long j16, long j17, boolean z16) {
        long j18 = this.f199514v;
        if (j16 >= 0 && j18 < 0) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            int i16 = Build.VERSION.SDK_INT;
            if (i16 < 33 || this.f199499d.getApplicationInfo().targetSdkVersion < 33) {
                this.f199499d.registerReceiver(this.f199511s, intentFilter);
            } else {
                this.f199499d.registerReceiver(this.f199511s, intentFilter, 4);
            }
            w2 w2Var = this.f199511s;
            Context context = this.f199499d;
            w2Var.getClass();
            w2Var.f199910b = ((PowerManager) context.getSystemService("power")).isScreenOn();
            IntentFilter intentFilter2 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            Intent intentRegisterReceiver = (i16 < 33 || context.getApplicationInfo().targetSdkVersion < 33) ? context.registerReceiver(null, intentFilter2) : context.registerReceiver(null, intentFilter2, 4);
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                w2Var.f199909a = intExtra == 2 || intExtra == 5;
            }
            w2Var.a();
        } else if (j16 < 0 && j18 >= 0) {
            this.f199499d.unregisterReceiver(this.f199511s);
            this.f199512t.removeMessages(2);
        }
        this.f199514v = j16;
        this.f199515w = j17;
        this.f199516x = z16;
    }

    public Map c() {
        return ((r5) a()).a();
    }

    public z7 d(z7 z7Var) {
        r5 r5Var;
        synchronized (this.f199501f) {
            r5Var = this.f199502g;
        }
        s5 s5VarF = r5Var.f(z7Var.f199963d);
        if (s5VarF == null) {
            return null;
        }
        return s5VarF.c(r5Var, z7Var);
    }

    public Map e() {
        return ((r5) a()).c();
    }

    public final Bundle h() throws Throwable {
        File file = new File(this.f199509q, "fs.bin");
        long length = file.length();
        if (length > 8388608 || length <= 8) {
            throw new IOException("Invalid parcel file size: " + length);
        }
        Parcel parcelObtain = Parcel.obtain();
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(file));
            try {
                int i16 = dataInputStream2.readInt();
                if (i16 != 5) {
                    throw new d8(b3.class, i16, 5);
                }
                int i17 = dataInputStream2.readInt();
                int i18 = this.f199500e;
                if (i17 != i18) {
                    throw new d8(b3.class, i17, i18);
                }
                int i19 = ((int) length) - 8;
                byte[] bArr = new byte[i19];
                int i26 = 0;
                while (i26 < i19) {
                    i26 += dataInputStream2.read(bArr, i26, i19 - i26);
                }
                parcelObtain.unmarshall(bArr, 0, i26);
                parcelObtain.setDataPosition(0);
                Bundle bundle = parcelObtain.readBundle(FileSystem.class.getClassLoader());
                e8.c(dataInputStream2);
                parcelObtain.recycle();
                return bundle;
            } catch (Throwable th6) {
                th = th6;
                dataInputStream = dataInputStream2;
                e8.c(dataInputStream);
                parcelObtain.recycle();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Message[] messageArr = this.f199513u;
        if (messageArr != null) {
            int i16 = message.what;
            if (i16 <= 0 || i16 > 3) {
                this.f199513u = null;
                for (Message message2 : messageArr) {
                    if (message2 != null) {
                        message2.sendToTarget();
                    }
                }
            } else {
                Message message3 = messageArr[i16 - 1];
                if (message3 != null) {
                    message3.recycle();
                }
                messageArr[message.what - 1] = Message.obtain(message);
            }
            return true;
        }
        int i17 = message.what;
        if (i17 == 1) {
            Intent intent = (Intent) message.obj;
            intent.setExtrasClassLoader(FileSystem.class.getClassLoader());
            if (intent.getIntExtra("pid", 0) == Process.myPid()) {
                return true;
            }
            int intExtra = intent.getIntExtra("uid", -1);
            if (intExtra != -1 && intExtra != Process.myUid()) {
                return true;
            }
            boolean booleanExtra = intent.getBooleanExtra("fromFile", false);
            Log.i("VFS.FileSystemManager", "Refresh file system from broadcast, fromFile: " + booleanExtra);
            try {
                Bundle bundleH = booleanExtra ? h() : intent.getExtras();
                if (bundleH != null) {
                    o5 o5VarB = o5.b(bundleH);
                    synchronized (this.f199505m) {
                        this.f199507o = o5VarB;
                        m(true);
                    }
                    Log.i("VFS.FileSystemManager", "Loaded public layer from bundle:");
                    o5VarB.d(new LogPrinter(4, "VFS.FileSystemManager"));
                }
            } catch (Throwable th6) {
                Log.e("VFS.FileSystemManager", th6, "Failed to refresh file system from broadcast.");
            }
            return true;
        }
        if (i17 != 2) {
            if (i17 != 3) {
                return false;
            }
            HashMap map = this.B;
            HashMap mapG = g(this.f199499d);
            if (!mapG.equals(map)) {
                this.B = mapG;
                synchronized (this.f199505m) {
                    o5.c(this.f199508p.f199800e, mapG);
                    m(true);
                }
                Log.i("VFS.FileSystemManager", "Storage envVars from initial layer updated:");
                o5.e(new LogPrinter(4, "VFS.FileSystemManager"), mapG);
            }
            return true;
        }
        CancellationSignal cancellationSignal = (CancellationSignal) message.obj;
        long j16 = this.f199515w;
        long jR = e8.r("maintain");
        if (jR < j16) {
            Log.i("VFS.FileSystemManager", "Maintenance interval not match, skip maintenance. %d / %d", Long.valueOf(jR), Long.valueOf(j16));
        } else {
            boolean z16 = this.f199516x;
            if (z16) {
                z16 = this.f199499d.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = z16 ? ((PowerManager) this.f199499d.getSystemService("power")).newWakeLock(1, "VFS:Maintenance") : null;
            try {
                Log.i("VFS.FileSystemManager", "Maintenance started. WakeLock: " + z16);
                if (wakeLockNewWakeLock != null) {
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(1200000L);
                    ie0.a.d(wakeLockNewWakeLock, aVar.b(), "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                    je0.c.f279565a.set(aVar);
                    long jLongValue = ((Long) aVar.a(0)).longValue();
                    je0.c.a();
                    wakeLockNewWakeLock.acquire(jLongValue);
                    ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                }
                i(cancellationSignal);
            } catch (Exception unused) {
                if (wakeLockNewWakeLock != null && wakeLockNewWakeLock.isHeld()) {
                }
            } catch (Throwable th7) {
                if (wakeLockNewWakeLock != null && wakeLockNewWakeLock.isHeld()) {
                    PowerManager.WakeLock wakeLock = wakeLockNewWakeLock;
                    ie0.a.c(wakeLock, "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLockNewWakeLock.release();
                    ie0.a.f(wakeLock, "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
                throw th7;
            }
            if (wakeLockNewWakeLock != null && wakeLockNewWakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = wakeLockNewWakeLock;
                ie0.a.c(wakeLock2, "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLockNewWakeLock.release();
                ie0.a.f(wakeLock2, "com/tencent/mm/vfs/FileSystemManager", "doMaintenance", "(Landroid/os/CancellationSignal;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.os.CancellationSignal r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.b3.i(android.os.CancellationSignal):void");
    }

    public long j() {
        y2 y2Var = (y2) this.f199518z.get();
        if (y2Var == null || y2Var.f199941a != Process.myTid()) {
            return Long.MIN_VALUE;
        }
        return y2Var.f199942b;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(android.os.Bundle r9) {
        /*
            r8 = this;
            java.lang.String r0 = "VFS.FileSystemManager"
            java.lang.String r1 = "Cannot write parcel file: "
            android.os.Parcel r2 = android.os.Parcel.obtain()
            r2.writeBundle(r9)
            byte[] r3 = r2.marshall()
            r2.recycle()
            java.io.File r2 = new java.io.File
            java.io.File r4 = r8.f199509q
            java.lang.String r5 = "fs.bin.tmp"
            r2.<init>(r4, r5)
            java.io.File r5 = new java.io.File
            java.lang.String r6 = "fs.bin"
            r5.<init>(r4, r6)
            r4 = 0
            java.io.DataOutputStream r6 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r4 = 5
            r6.writeInt(r4)     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            int r4 = r8.f199500e     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            r6.writeInt(r4)     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            r6.write(r3)     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            r6.close()     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            java.lang.String r4 = r2.getPath()     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            java.lang.String r5 = r5.getPath()     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            com.tencent.mm.vfs.z3.a(r4, r5)     // Catch: java.io.IOException -> L48 java.lang.Throwable -> Lca
            goto L66
        L48:
            r4 = move-exception
            goto L50
        L4a:
            r9 = move-exception
            goto Lcc
        L4d:
            r5 = move-exception
            r6 = r4
            r4 = r5
        L50:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lca
            r5.<init>(r1)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r1 = r4.getMessage()     // Catch: java.lang.Throwable -> Lca
            r5.append(r1)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> Lca
            com.tencent.stubs.logger.Log.e(r0, r1)     // Catch: java.lang.Throwable -> Lca
            r2.delete()     // Catch: java.lang.Throwable -> Lca
        L66:
            com.tencent.mm.vfs.e8.c(r6)
            android.content.Context r1 = r8.f199499d
            java.lang.String r2 = r1.getPackageName()
            android.content.Intent r4 = new android.content.Intent
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r2 = ".REFRESH_VFS"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2)
            int r2 = r3.length
            r5 = 131072(0x20000, float:1.83671E-40)
            java.lang.String r6 = "fromFile"
            if (r2 >= r5) goto L90
            r4.putExtras(r9)
            goto L94
        L90:
            r9 = 1
            r4.putExtra(r6, r9)
        L94:
            java.lang.String r9 = "pid"
            int r2 = android.os.Process.myPid()
            r4.putExtra(r9, r2)
            java.lang.String r9 = "uid"
            int r2 = android.os.Process.myUid()
            r4.putExtra(r9, r2)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "Bundle published - size: "
            r9.<init>(r2)
            int r2 = r3.length
            r9.append(r2)
            java.lang.String r2 = ", fromFile: "
            r9.append(r2)
            r2 = 0
            boolean r2 = r4.getBooleanExtra(r6, r2)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            com.tencent.stubs.logger.Log.i(r0, r9)
            r1.sendBroadcast(r4)
            return
        Lca:
            r9 = move-exception
            r4 = r6
        Lcc:
            com.tencent.mm.vfs.e8.c(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.b3.k(android.os.Bundle):void");
    }

    public final void m(boolean z16) {
        if (z16) {
            this.f199508p = this.f199508p.f();
            this.f199507o = this.f199507o.f();
            this.f199506n = this.f199506n.f();
        }
        o5 o5Var = new o5(this.f199508p);
        o5Var.a(this.f199507o);
        o5Var.a(this.f199506n);
        r5 r5Var = new r5(o5Var);
        synchronized (this.f199501f) {
            this.f199502g = r5Var;
            int i16 = this.f199503h + 1;
            this.f199503h = i16;
            this.f199504i = new z2(null, null, i16, null);
        }
    }

    public z2 o(z7 z7Var, z2 z2Var) {
        Pair pairA;
        synchronized (this.f199501f) {
            if (z2Var != null) {
                if (z2Var.f199954c == this.f199503h) {
                    return z2Var;
                }
            }
            r5 r5Var = this.f199502g;
            int i16 = this.f199503h;
            z2 z2Var2 = this.f199504i;
            s5 s5VarF = r5Var.f(z7Var.f199963d);
            return (s5VarF == null || (pairA = s5VarF.a(r5Var, z7Var)) == null) ? z2Var2 : new z2((q2) pairA.first, (String) pairA.second, i16, null);
        }
    }
}
