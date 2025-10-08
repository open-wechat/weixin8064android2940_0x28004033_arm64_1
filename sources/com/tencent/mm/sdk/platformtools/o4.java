package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.LruCache;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public class o4 implements SharedPreferences {

    /* renamed from: s */
    public static q3 f182391s;

    /* renamed from: t */
    public static final Object f182392t = new Object();

    /* renamed from: u */
    public static final LruCache f182393u = new LruCache(5);

    /* renamed from: d */
    public final FLock f182394d;

    /* renamed from: e */
    public final File f182395e;

    /* renamed from: f */
    public final File f182396f;

    /* renamed from: g */
    public final int f182397g;

    /* renamed from: h */
    public final boolean f182398h;

    /* renamed from: i */
    public Map f182399i = null;

    /* renamed from: m */
    public int f182400m = 0;

    /* renamed from: n */
    public boolean f182401n = false;

    /* renamed from: o */
    public long f182402o = 0;

    /* renamed from: p */
    public long f182403p = 0;

    /* renamed from: q */
    public final Object f182404q = new Object();

    /* renamed from: r */
    public final WeakHashMap f182405r = new WeakHashMap();

    public o4(Context context, String str, int i16) {
        this.f182394d = null;
        this.f182395e = null;
        this.f182396f = null;
        this.f182397g = 0;
        this.f182398h = false;
        Context applicationContext = context.getApplicationContext();
        if (f182391s == null) {
            f182391s = new q3(Looper.getMainLooper());
        }
        String parent = applicationContext.getApplicationInfo().dataDir;
        if (parent == null || parent.length() == 0) {
            m2.s("MicroMsg.MultiProcSharedPreferences", "Failed to retrive data path by ApplicationInfo.dataDir, use prefix hardcoded version instead.", null);
            parent = applicationContext.getCacheDir().getParent();
        }
        m2.j("MicroMsg.MultiProcSharedPreferences", "Path to store sp data: " + parent, null);
        File file = new File(parent, "shared_prefs");
        if (!file.exists()) {
            file.mkdirs();
        } else if (!file.canRead() || !file.canWrite()) {
            file.setReadable(true, true);
            file.setWritable(true, true);
        }
        File file2 = new File(file, str + ".xml");
        this.f182395e = file2;
        this.f182396f = new File(file2.getPath() + ".bak");
        this.f182397g = i16;
        boolean z16 = (i16 & 4) != 0;
        this.f182398h = z16;
        if (z16) {
            this.f182394d = new FLock(file2.getPath() + ".lock", true);
        }
        d();
    }

    public static void a(o4 o4Var) {
        FLock fLock = o4Var.f182394d;
        boolean z16 = o4Var.f182398h;
        if (z16) {
            try {
                fLock.b();
            } catch (Exception e16) {
                m2.n("MicroMsg.MultiProcSharedPreferences", e16, "", new Object[0]);
            }
        }
        try {
            if (!o4Var.f182401n) {
                File file = o4Var.f182396f;
                boolean zExists = file.exists();
                File file2 = o4Var.f182395e;
                if (zExists) {
                    file2.delete();
                    file.renameTo(file2);
                }
                HashMap mapA = null;
                if (file2.exists() && !file2.canRead()) {
                    m2.s("MicroMsg.MultiProcSharedPreferences", "Attempt to read preferences file " + file2 + " without permission", null);
                }
                if (file2.canRead()) {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2), 16384);
                        mapA = ea.a(bufferedInputStream);
                        bufferedInputStream.close();
                    } catch (FileNotFoundException e17) {
                        m2.s("MicroMsg.MultiProcSharedPreferences", "getSharedPreferences", e17);
                    } catch (IOException e18) {
                        m2.s("MicroMsg.MultiProcSharedPreferences", "getSharedPreferences", e18);
                    } catch (XmlPullParserException e19) {
                        m2.s("MicroMsg.MultiProcSharedPreferences", "getSharedPreferences", e19);
                    }
                }
                o4Var.f182401n = true;
                if (mapA != null) {
                    o4Var.f182399i = mapA;
                    o4Var.f182402o = file2.lastModified();
                    o4Var.f182403p = file2.length();
                } else {
                    o4Var.f182399i = new HashMap();
                }
                o4Var.notifyAll();
                if (!z16) {
                    return;
                }
            } else if (!z16) {
                return;
            }
            try {
                fLock.e();
            } catch (Exception unused) {
            }
        } catch (Throwable th6) {
            if (z16) {
                try {
                    fLock.e();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.SharedPreferences c(android.content.Context r8, java.lang.String r9, int r10, boolean r11) {
        /*
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r9)
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.h4.f182119c
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "pref_MultiProcSP_dyncfg"
            r4 = 4
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r4)
            com.tencent.mm.sdk.platformtools.h4.f182117a = r2
            r3 = 0
            r5 = 0
            if (r2 != 0) goto L1e
            java.lang.String r1 = "MicroMsg.MultiProcSharedPreferences"
            java.lang.String r2 = "SharedPreferences in DynamicConfigStorage initialize failed."
            com.tencent.mm.sdk.platformtools.m2.s(r1, r2, r3)
            r1 = r5
            goto L22
        L1e:
            boolean r1 = r2.getBoolean(r1, r5)
        L22:
            r2 = 1
            if (r1 != 0) goto L44
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.h4.f182118b
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r7 = "pref_MultiProcSP_dyncfg"
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r7, r4)
            com.tencent.mm.sdk.platformtools.h4.f182117a = r6
            if (r6 != 0) goto L3c
            java.lang.String r1 = "MicroMsg.MultiProcSharedPreferences"
            java.lang.String r6 = "SharedPreferences in DynamicConfigStorage initialize failed."
            com.tencent.mm.sdk.platformtools.m2.s(r1, r6, r3)
            r1 = r5
            goto L40
        L3c:
            boolean r1 = r6.getBoolean(r1, r5)
        L40:
            if (r1 == 0) goto L44
            r1 = r2
            goto L45
        L44:
            r1 = r5
        L45:
            if (r1 == 0) goto L9c
            java.lang.String r1 = "MicroMsg.MultiProcSharedPreferences"
            java.lang.String r3 = "sp: %s, use Flock version MultiProcessSP."
            java.lang.Object[] r6 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r6)
            android.util.LruCache r1 = com.tencent.mm.sdk.platformtools.o4.f182393u
            java.lang.Object r3 = r1.get(r9)
            com.tencent.mm.sdk.platformtools.o4 r3 = (com.tencent.mm.sdk.platformtools.o4) r3
            if (r3 != 0) goto L65
            com.tencent.mm.sdk.platformtools.o4 r3 = new com.tencent.mm.sdk.platformtools.o4
            r3.<init>(r8, r9, r10)
            r1.put(r9, r3)
            goto L98
        L65:
            r8 = r10 & 4
            if (r8 == 0) goto L98
            if (r11 == 0) goto L6f
            r3.d()
            goto L98
        L6f:
            monitor-enter(r3)
            int r8 = r3.f182400m     // Catch: java.lang.Throwable -> L95
            if (r8 <= 0) goto L75
            goto L8c
        L75:
            long r8 = r3.f182402o     // Catch: java.lang.Throwable -> L95
            java.io.File r10 = r3.f182395e     // Catch: java.lang.Throwable -> L95
            long r6 = r10.lastModified()     // Catch: java.lang.Throwable -> L95
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L8b
            long r8 = r3.f182403p     // Catch: java.lang.Throwable -> L95
            long r10 = r10.length()     // Catch: java.lang.Throwable -> L95
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L8c
        L8b:
            r5 = r2
        L8c:
            if (r5 != 0) goto L90
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L95
            goto L98
        L90:
            r3.d()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L95
            goto L98
        L95:
            r8 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L95
            throw r8
        L98:
            com.tencent.mm.sdk.platformtools.r4.U(r3, r0)
            return r0
        L9c:
            java.lang.String r11 = "MicroMsg.MultiProcSharedPreferences"
            java.lang.String r0 = "sp: %s, use system sp."
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.j(r11, r0, r1)
            android.content.SharedPreferences r8 = r8.getSharedPreferences(r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.o4.c(android.content.Context, java.lang.String, int, boolean):android.content.SharedPreferences");
    }

    public final void b() throws InterruptedException {
        while (!this.f182401n) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        boolean zContainsKey;
        synchronized (this) {
            b();
            zContainsKey = this.f182399i.containsKey(str);
        }
        return zContainsKey;
    }

    public final void d() {
        synchronized (this) {
            this.f182401n = false;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new g4(this));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        synchronized (this) {
            b();
        }
        return new m4(this, null);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        HashMap map;
        synchronized (this) {
            b();
            map = new HashMap(this.f182399i);
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z16) {
        synchronized (this) {
            b();
            Boolean bool = (Boolean) this.f182399i.get(str);
            if (bool != null) {
                z16 = bool.booleanValue();
            }
        }
        return z16;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f16) {
        synchronized (this) {
            b();
            Float f17 = (Float) this.f182399i.get(str);
            if (f17 != null) {
                f16 = f17.floatValue();
            }
        }
        return f16;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i16) {
        synchronized (this) {
            b();
            Integer num = (Integer) this.f182399i.get(str);
            if (num != null) {
                i16 = num.intValue();
            }
        }
        return i16;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j16) {
        synchronized (this) {
            b();
            Long l16 = (Long) this.f182399i.get(str);
            if (l16 != null) {
                j16 = l16.longValue();
            }
        }
        return j16;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        synchronized (this) {
            b();
            String str3 = (String) this.f182399i.get(str);
            if (str3 != null) {
                str2 = str3;
            }
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        synchronized (this) {
            b();
            Set set2 = (Set) this.f182399i.get(str);
            if (set2 != null) {
                set = set2;
            }
        }
        return set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this) {
            this.f182405r.put(onSharedPreferenceChangeListener, f182392t);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this) {
            this.f182405r.remove(onSharedPreferenceChangeListener);
        }
    }
}
