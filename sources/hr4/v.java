package hr4;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class v implements x {

    /* renamed from: a */
    public final File f264622a;

    /* renamed from: b */
    public final Bundle f264623b;

    /* renamed from: c */
    public final AtomicBoolean f264624c;

    public v(Context context, String str) {
        File file = new File(new File(context.getFilesDir().getParentFile(), "MicroMsg/recovery"), str);
        this.f264623b = new Bundle();
        this.f264624c = new AtomicBoolean();
        this.f264622a = new File(file, "fast_persist_data");
    }

    @Override // hr4.x
    public x a() {
        try {
            m0.a(this.f264622a);
        } catch (Throwable th6) {
            q0.a("MicroMsg.recovery.fastPersist", "create persist dir fail", th6);
        }
        this.f264624c.set(true);
        return this;
    }

    @Override // hr4.x
    public x b() {
        g();
        return this;
    }

    @Override // hr4.x
    public /* bridge */ /* synthetic */ x c() {
        g();
        return this;
    }

    public final void d() {
        if (!this.f264624c.get()) {
            throw new IllegalStateException("Persis#load() has not yet been called");
        }
    }

    public x e(String str) {
        d();
        this.f264623b.remove(str);
        Pair pairF = f(str);
        if (pairF != null) {
            m0.d((File) pairF.second);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0093 A[LOOP:3: B:95:0x008d->B:97:0x0093, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair f(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "__KEY__"
            java.lang.String r1 = "__VALUE__"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.io.File r3 = r11.f264622a
            r4 = 0
            java.io.File[] r3 = r3.listFiles()     // Catch: java.lang.Throwable -> L16
            if (r3 == 0) goto L13
            goto L18
        L13:
            java.io.File[] r3 = new java.io.File[r4]     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            java.io.File[] r3 = new java.io.File[r4]
        L18:
            int r5 = r3.length
            r6 = r4
        L1a:
            if (r6 >= r5) goto Ld6
            r7 = r3[r6]
            java.lang.String r8 = r7.getName()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r9 = ".FP"
            boolean r9 = r8.startsWith(r9)     // Catch: java.lang.Throwable -> L9d
            if (r9 == 0) goto L89
            boolean r9 = r8.contains(r0)     // Catch: java.lang.Throwable -> L9d
            if (r9 == 0) goto L89
            int r9 = r8.indexOf(r0)     // Catch: java.lang.Throwable -> L9d
            int r9 = r9 + 7
            java.lang.String r8 = r8.substring(r9)     // Catch: java.lang.Throwable -> L9d
            boolean r9 = r8.contains(r1)     // Catch: java.lang.Throwable -> L9d
            if (r9 == 0) goto L86
            int r9 = r8.indexOf(r1)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r9 = r8.substring(r4, r9)     // Catch: java.lang.Throwable -> L9d
            boolean r9 = r9.equals(r12)     // Catch: java.lang.Throwable -> L9d
            if (r9 == 0) goto L72
            int r9 = r8.indexOf(r1)     // Catch: java.lang.Throwable -> L9d
            int r9 = r9 + 9
            java.lang.String r8 = r8.substring(r9)     // Catch: java.lang.Throwable -> L9d
            android.util.Pair r9 = new android.util.Pair     // Catch: java.lang.Throwable -> L9d
            r9.<init>(r8, r7)     // Catch: java.lang.Throwable -> L9d
            java.util.Iterator r12 = r2.iterator()
        L61:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r12.next()
            java.io.File r0 = (java.io.File) r0
            hr4.m0.d(r0)
            goto L61
        L71:
            return r9
        L72:
            java.util.Iterator r7 = r2.iterator()
        L76:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lbc
            java.lang.Object r8 = r7.next()
            java.io.File r8 = (java.io.File) r8
            hr4.m0.d(r8)
            goto L76
        L86:
            r2.add(r7)     // Catch: java.lang.Throwable -> L9d
        L89:
            java.util.Iterator r7 = r2.iterator()
        L8d:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lbc
            java.lang.Object r8 = r7.next()
            java.io.File r8 = (java.io.File) r8
            hr4.m0.d(r8)
            goto L8d
        L9d:
            r8 = move-exception
            java.lang.String r9 = "MicroMsg.recovery.fastPersist"
            java.lang.String r10 = "find persist file fail"
            hr4.q0.a(r9, r10, r8)     // Catch: java.lang.Throwable -> Lc0
            r2.add(r7)     // Catch: java.lang.Throwable -> Lc0
            java.util.Iterator r7 = r2.iterator()
        Lac:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lbc
            java.lang.Object r8 = r7.next()
            java.io.File r8 = (java.io.File) r8
            hr4.m0.d(r8)
            goto Lac
        Lbc:
            int r6 = r6 + 1
            goto L1a
        Lc0:
            r12 = move-exception
            java.util.Iterator r0 = r2.iterator()
        Lc5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            hr4.m0.d(r1)
            goto Lc5
        Ld5:
            throw r12
        Ld6:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: hr4.v.f(java.lang.String):android.util.Pair");
    }

    public v g() {
        d();
        Bundle bundle = this.f264623b;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                Pair pairF = f(str);
                if (pairF != null) {
                    m0.d((File) pairF.second);
                }
                try {
                    m0.b(new File(this.f264622a, ".FP__KEY__" + str + "__VALUE__" + obj));
                } catch (Throwable th6) {
                    q0.a("MicroMsg.recovery.fastPersist", "create file pair store fail", th6);
                }
            }
        }
        return this;
    }

    @Override // hr4.x
    public boolean getBoolean(String str, boolean z16) {
        d();
        Bundle bundle = this.f264623b;
        if (bundle.containsKey(str)) {
            return bundle.getBoolean(str);
        }
        Pair pairF = f(str);
        if (pairF != null) {
            String str2 = (String) pairF.first;
            if (str2.equalsIgnoreCase("true") || str2.equalsIgnoreCase("false")) {
                return Boolean.parseBoolean(str2);
            }
        }
        return z16;
    }

    @Override // hr4.x
    public int getInt(String str, int i16) {
        return n0.d(getLong(str, i16), i16);
    }

    @Override // hr4.x
    public long getLong(String str, long j16) {
        d();
        Bundle bundle = this.f264623b;
        if (bundle.containsKey(str)) {
            return bundle.getLong(str);
        }
        Pair pairF = f(str);
        if (pairF != null) {
            String str2 = (String) pairF.first;
            if (n0.b(str2)) {
                try {
                    return Long.parseLong(str2);
                } catch (Throwable unused) {
                }
            }
        }
        return j16;
    }

    @Override // hr4.x
    public String getString(String str, String str2) {
        d();
        Bundle bundle = this.f264623b;
        if (bundle.containsKey(str)) {
            return bundle.getString(str);
        }
        Pair pairF = f(str);
        return pairF != null ? (String) pairF.first : str2;
    }

    @Override // hr4.x
    public x putBoolean(String str, boolean z16) {
        this.f264623b.putBoolean(str, z16);
        return this;
    }

    @Override // hr4.x
    public x putInt(String str, int i16) {
        this.f264623b.putLong(str, i16);
        return this;
    }

    @Override // hr4.x
    public x putLong(String str, long j16) {
        this.f264623b.putLong(str, j16);
        return this;
    }

    @Override // hr4.x
    public x putString(String str, String str2) {
        this.f264623b.putString(str, str2);
        return this;
    }
}
