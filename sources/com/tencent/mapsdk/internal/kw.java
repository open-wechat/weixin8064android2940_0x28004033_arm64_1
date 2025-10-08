package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.tencent.mapsdk.internal.kp;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class kw implements ky {

    /* renamed from: a, reason: collision with root package name */
    static Set<String> f31631a;

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f31632g;

    /* renamed from: b, reason: collision with root package name */
    boolean f31633b;

    /* renamed from: c, reason: collision with root package name */
    private long f31634c;

    /* renamed from: d, reason: collision with root package name */
    private int f31635d;

    /* renamed from: e, reason: collision with root package name */
    private File f31636e;

    /* renamed from: f, reason: collision with root package name */
    private final Map<String, int[]> f31637f = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        f31631a = hashSet;
        hashSet.add(kx.f31646i);
        f31631a.add("NetManager");
        f31631a.add("asset");
        f31632g = new int[]{2, 3, 4, 5, 6};
    }

    public kw(Context context, TencentMapOptions tencentMapOptions) {
        String[] debugTags;
        this.f31636e = ks.a(new File(mz.a(context, tencentMapOptions).c().getAbsolutePath()), "logs");
        if (tencentMapOptions == null || (debugTags = tencentMapOptions.getDebugTags()) == null) {
            return;
        }
        a(debugTags);
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(String str) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void b(String str) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void c(String str) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void d() {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void e(String str) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(String str, Throwable th6) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void b(String str, Throwable th6) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void c(String str, Throwable th6) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void d(String str) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void e(String str, Throwable th6) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public final boolean b() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void c(String str, String str2) {
        if (a(4, str)) {
            a(4, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void d(String str, Throwable th6) {
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void e(String str, String str2) {
        if (a(6, str)) {
            a(6, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public final boolean a() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void b(String str, String str2) {
        if (a(3, str)) {
            a(3, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void d(String str, String str2) {
        if (a(5, str)) {
            a(5, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public boolean a(int i16, String str) {
        return this.f31637f.containsKey(str) || this.f31633b || (tf.f33003d && !f31631a.contains(str));
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void c(String str, String str2, Throwable th6) {
        if (a(4, str)) {
            a(4, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void e(String str, String str2, Throwable th6) {
        if (a(6, str)) {
            a(6, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void b(String str, String str2, Throwable th6) {
        if (a(3, str)) {
            a(3, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void d(String str, String str2, Throwable th6) {
        if (a(5, str)) {
            a(5, str, str2, th6);
        }
    }

    private static void a(int i16, String str, String str2) {
        a(i16, str, str2, null);
    }

    @Override // com.tencent.mapsdk.internal.ky
    public String c() {
        return this.f31636e.getAbsolutePath();
    }

    public static void a(int i16, String str, String str2, Throwable th6) {
        if (th6 == null) {
            Log.println(i16, str, str2);
        } else {
            if (i16 != 7) {
                return;
            }
            Log.wtf(str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(String str, String str2) {
        if (a(2, str)) {
            a(2, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(String str, String str2, Throwable th6) {
        if (a(2, str)) {
            a(2, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public void a(Context context, kp.a aVar) {
        if (context != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j16 = this.f31634c;
            if (j16 != 0 && jUptimeMillis - j16 >= 400) {
                this.f31635d = 0;
                this.f31634c = 0L;
                this.f31633b = false;
                return;
            }
            this.f31634c = jUptimeMillis;
            this.f31635d++;
            String str = "\u89e6\u53d1\u8c03\u8bd5\u6a21\u5f0f" + this.f31635d + "\u6b21";
            int i16 = this.f31635d;
            if (i16 >= 5 && i16 < 10) {
                str = "\u5f00\u53d1\u8005\u8c03\u8bd5\u5728" + (10 - this.f31635d) + "\u6b21\u540e\u5f00\u542f";
                if (aVar != null) {
                    aVar.a(str, 1).b();
                }
            } else if (i16 == 10) {
                this.f31633b = true;
                str = "\u5f00\u53d1\u8005\u8c03\u8bd5\u5df2\u5f00\u542f";
                if (aVar != null) {
                    aVar.a("\u5f00\u53d1\u8005\u8c03\u8bd5\u5df2\u5f00\u542f", 1).b();
                }
            }
            a(5, kx.f31641d, str, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public final void a(String... strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                this.f31637f.remove(str);
                this.f31637f.put(str, f31632g);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.ky
    public final void a(boolean z16, int i16, String... strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                this.f31637f.remove(str);
                if (z16) {
                    this.f31637f.put(str, new int[]{i16});
                }
            }
        }
    }
}
