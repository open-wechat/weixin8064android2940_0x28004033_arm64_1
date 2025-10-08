package com.tencent.mm.sdk.platformtools;

import android.content.SharedPreferences;
import android.os.Looper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class m4 implements SharedPreferences.Editor {

    /* renamed from: d, reason: collision with root package name */
    public final Map f182336d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public boolean f182337e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o4 f182338f;

    public m4(o4 o4Var, g4 g4Var) {
        this.f182338f = o4Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:20|21|(2:23|(5:25|26|(0)|86|72))(1:29)|92|33|(5:35|36|(0)|86|72)(11:41|(1:43)(1:44)|45|(1:47)(1:48)|49|d1|53|54|(0)|86|72)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ff, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MultiProcSharedPreferences", "writeToFile: Got exception:", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010d, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MultiProcSharedPreferences", "writeToFile: Got exception:", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0121, code lost:
    
        if (r7.f182338f.f182395e.exists() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012d, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiProcSharedPreferences", "Couldn't clean up partially-written file " + r7.f182338f.f182395e, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        r8.f182356f = false;
        r8.f182355e.countDown();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014e, code lost:
    
        r7 = r7.f182338f;
        r8 = r7.f182398h;
        r7 = r7;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        if (r8 != false) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097 A[Catch: IOException -> 0x00a6, XmlPullParserException -> 0x010c, all -> 0x015a, TRY_LEAVE, TryCatch #8 {IOException -> 0x00a6, XmlPullParserException -> 0x010c, blocks: (B:33:0x008d, B:35:0x0097, B:41:0x00a8, B:45:0x00c4, B:49:0x00ce, B:50:0x00d1, B:53:0x00e7, B:59:0x00fe), top: B:92:0x008d, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8 A[Catch: IOException -> 0x00a6, XmlPullParserException -> 0x010c, all -> 0x015a, TRY_ENTER, TryCatch #8 {IOException -> 0x00a6, XmlPullParserException -> 0x010c, blocks: (B:33:0x008d, B:35:0x0097, B:41:0x00a8, B:45:0x00c4, B:49:0x00ce, B:50:0x00d1, B:53:0x00e7, B:59:0x00fe), top: B:92:0x008d, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0154 A[EXC_TOP_SPLITTER, PHI: r7
  0x0154: PHI (r7v8 com.tencent.mm.sdk.platformtools.o4) = 
  (r7v12 com.tencent.mm.sdk.platformtools.o4)
  (r7v13 com.tencent.mm.sdk.platformtools.o4)
  (r7v14 com.tencent.mm.sdk.platformtools.o4)
  (r7v15 com.tencent.mm.sdk.platformtools.o4)
  (r7v16 com.tencent.mm.sdk.platformtools.o4)
 binds: [B:70:0x0152, B:55:0x00f9, B:37:0x00a2, B:27:0x007f, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.sdk.platformtools.m4 r7, com.tencent.mm.sdk.platformtools.n4 r8) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.m4.a(com.tencent.mm.sdk.platformtools.m4, com.tencent.mm.sdk.platformtools.n4):void");
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        n4 n4VarB = b();
        i4 i4Var = new i4(this, n4VarB);
        n6.f182357a.add(i4Var);
        d(n4VarB, new j4(this, i4Var));
        e(n4VarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0070 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.sdk.platformtools.n4 b() {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.m4.b():com.tencent.mm.sdk.platformtools.n4");
    }

    public final FileOutputStream c(File file) {
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            File parentFile = file.getParentFile();
            if (!parentFile.mkdir()) {
                m2.e("MicroMsg.MultiProcSharedPreferences", "Couldn't create directory for SharedPreferences file " + file, null);
                return null;
            }
            int i16 = this.f182338f.f182397g;
            parentFile.setReadable(true, (i16 & 1) == 0);
            parentFile.setWritable(true, (i16 & 2) == 0);
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e16) {
                m2.e("MicroMsg.MultiProcSharedPreferences", "Couldn't create SharedPreferences file " + file, e16);
                return null;
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        synchronized (this) {
            this.f182337e = true;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() throws InterruptedException {
        n4 n4VarB = b();
        d(n4VarB, null);
        try {
            n4VarB.f182355e.await();
            e(n4VarB);
            return n4VarB.f182356f;
        } catch (InterruptedException unused) {
            return false;
        }
    }

    public final void d(n4 n4Var, Runnable runnable) {
        ExecutorService executorService;
        boolean z16;
        k4 k4Var = new k4(this, n4Var, runnable);
        if (runnable == null) {
            synchronized (this.f182338f) {
                z16 = this.f182338f.f182400m == 1;
            }
            if (z16) {
                k4Var.run();
                return;
            }
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = n6.f182357a;
        synchronized (n6.class) {
            if (n6.f182358b == null) {
                n6.f182358b = Executors.newSingleThreadExecutor();
            }
            executorService = n6.f182358b;
        }
        executorService.execute(k4Var);
    }

    public final void e(n4 n4Var) {
        List list;
        if (n4Var.f182353c == null || (list = n4Var.f182352b) == null || list.size() == 0) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            o4.f182391s.post(new l4(this, n4Var));
            return;
        }
        for (int size = n4Var.f182352b.size() - 1; size >= 0; size--) {
            String str = (String) n4Var.f182352b.get(size);
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : n4Var.f182353c) {
                if (onSharedPreferenceChangeListener != null) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f182338f, str);
                }
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z16) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, Boolean.valueOf(z16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f16) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, Float.valueOf(f16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i16) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, Integer.valueOf(i16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j16) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, Long.valueOf(j16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, str2);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, set);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        synchronized (this) {
            ((HashMap) this.f182336d).put(str, this);
        }
        return this;
    }
}
