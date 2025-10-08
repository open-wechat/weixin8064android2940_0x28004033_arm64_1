package com.tencent.mm.storage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class n2 {

    /* renamed from: a, reason: collision with root package name */
    public String f183635a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Map f183636b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f183637c;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f183639e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f183641g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f183642h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f183643i;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f183638d = false;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f183640f = false;

    /* renamed from: j, reason: collision with root package name */
    public final Runnable f183644j = new m2(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public n2(String str) {
        Throwable th6;
        Exception e16;
        ObjectInputStream objectInputStream;
        File file;
        boolean zA;
        this.f183635a = "";
        this.f183637c = false;
        this.f183639e = false;
        this.f183641g = true;
        this.f183642h = false;
        if (!new File(str).exists()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorage", "ConfigFileStorage not exit path[%s]", str);
        }
        this.f183635a = str;
        this.f183641g = true;
        if (!TextUtils.isEmpty(str)) {
            this.f183643i = new q2(this.f183635a);
        }
        ?? fileInputStream = "ConfigFileStorage openCfg file len == 0 path = ";
        synchronized (this) {
            ?? r26 = 0;
            r26 = 0;
            try {
                try {
                    try {
                        file = new File(this.f183635a);
                        if (!file.exists()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConfigFileStorage", "ConfigFileStorage openCfg not exit path[%s], created[%b]", this.f183635a, Boolean.valueOf(file.createNewFile()));
                        }
                    } catch (Exception e17) {
                        e16 = e17;
                        fileInputStream = 0;
                        objectInputStream = null;
                    } catch (Throwable th7) {
                        th6 = th7;
                        fileInputStream = 0;
                    }
                    if (file.length() == 0) {
                        this.f183636b = new HashMap();
                        throw new Exception("ConfigFileStorage openCfg file len == 0 path = " + this.f183635a);
                    }
                    fileInputStream = new FileInputStream(file);
                    try {
                        objectInputStream = new ObjectInputStream(fileInputStream);
                    } catch (Exception e18) {
                        e16 = e18;
                        objectInputStream = null;
                    } catch (Throwable th8) {
                        th6 = th8;
                        if (r26 != 0) {
                            try {
                                r26.close();
                            } catch (Exception unused) {
                                throw th6;
                            }
                        }
                        if (fileInputStream != 0) {
                            fileInputStream.close();
                        }
                        throw th6;
                    }
                    try {
                        this.f183636b = (Map) objectInputStream.readObject();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorage", "openCfg end, file :[%s], keys count:[%d]", this.f183635a, Integer.valueOf(this.f183636b.size()));
                        this.f183637c = false;
                        this.f183639e = true;
                        if (i() && this.f183641g) {
                            q2 q2Var = this.f183643i;
                            Map map = this.f183636b;
                            synchronized (q2Var) {
                                zA = map == null ? false : q2Var.a(map);
                            }
                            if (zA) {
                                this.f183643i.h(34);
                                this.f183643i.j(34, null);
                                j();
                            }
                        }
                        objectInputStream.close();
                    } catch (Exception e19) {
                        e16 = e19;
                        this.f183636b = new HashMap();
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorage", e16, "openCfg Exception!", new Object[0]);
                        this.f183637c = true;
                        if (i()) {
                            this.f183643i.h(42);
                            this.f183643i.j(42, null);
                            this.f183643i.g(this.f183636b);
                        }
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        if (fileInputStream != 0) {
                            fileInputStream.close();
                        }
                        this.f183642h = false;
                    }
                    fileInputStream.close();
                } catch (Throwable th9) {
                    th6 = th9;
                    r26 = "ConfigFileStorage not exit path[%s]";
                }
            } catch (Throwable th10) {
                throw th10;
            }
        }
        this.f183642h = false;
    }

    public synchronized Object a(int i16) {
        Object obj = this.f183636b.get(Integer.valueOf(i16));
        if (!i()) {
            return obj;
        }
        Object objC = this.f183643i.c(i16, null);
        if (!Objects.equals(obj, objC)) {
            this.f183643i.h(16);
            this.f183643i.k(null, false, 0L, 0L, 0L, String.valueOf(i16), String.valueOf(obj), String.valueOf(objC), 16, false);
            this.f183636b.put(Integer.valueOf(i16), objC);
        }
        return objC;
    }

    public synchronized Object b(int i16, Object obj) {
        Object obj2 = this.f183636b.get(Integer.valueOf(i16));
        if (!i()) {
            return obj2 == null ? obj : obj2;
        }
        Object objC = this.f183643i.c(i16, obj);
        if (!Objects.equals(obj2, objC)) {
            this.f183643i.h(17);
            this.f183643i.k(null, false, 0L, 0L, 0L, String.valueOf(i16), String.valueOf(obj2), String.valueOf(objC), 17, false);
            this.f183636b.put(Integer.valueOf(i16), objC);
        }
        return objC == null ? obj : objC;
    }

    public synchronized int c(int i16, int i17) {
        if (i()) {
            Object objC = this.f183643i.c(i16, Integer.valueOf(i17));
            if (objC instanceof Integer) {
                i17 = ((Integer) objC).intValue();
            }
            return i17;
        }
        Object objB = b(i16, Integer.valueOf(i17));
        if (!(objB instanceof Integer)) {
            return i17;
        }
        return ((Integer) objB).intValue();
    }

    public synchronized long d(int i16, long j16) {
        if (i()) {
            return this.f183643i.d(i16, j16);
        }
        Object objB = b(i16, Long.valueOf(j16));
        if (!(objB instanceof Long)) {
            return j16;
        }
        return ((Long) objB).longValue();
    }

    public void e(int i16) {
        q2 q2Var = this.f183643i;
        if (q2Var != null) {
            q2Var.h(i16);
            this.f183643i.j(i16, null);
        }
    }

    public synchronized void f(int i16, Object obj) {
        this.f183640f = true;
        if (i()) {
            this.f183643i.l(i16, obj);
        }
        if (this.f183636b != null) {
            this.f183636b.put(Integer.valueOf(i16), obj);
        }
        if (!this.f183642h) {
            j();
        }
    }

    public void finalize() throws Throwable {
        q2 q2Var;
        super.finalize();
        if (this.f183639e && this.f183640f && (q2Var = this.f183643i) != null) {
            q2Var.h(27);
            this.f183643i.j(27, null);
        }
    }

    public synchronized void g(int i16, int i17) {
        f(i16, Integer.valueOf(i17));
    }

    public synchronized void h(int i16, long j16) {
        f(i16, Long.valueOf(j16));
    }

    public boolean i() {
        q2 q2Var = this.f183643i;
        return q2Var != null && q2Var.f183694a;
    }

    public final synchronized void j() {
        if (!i()) {
            k();
            return;
        }
        if (i() && this.f183641g) {
            this.f183643i.n(this.f183636b);
        }
        ((rd5.t0) rd5.t0.f344539d).A(Integer.toString(hashCode()));
        ((rd5.t0) rd5.t0.f344539d).k(this.f183644j, 100L, Integer.toString(hashCode()));
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0110: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:65:0x0110 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: Exception -> 0x010d, all -> 0x0117, PHI: r4
  0x00bf: PHI (r4v7 java.io.FileOutputStream) = (r4v5 java.io.FileOutputStream), (r4v6 java.io.FileOutputStream), (r4v8 java.io.FileOutputStream) binds: [B:41:0x00bd, B:60:0x010a, B:51:0x00e5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x010d, blocks: (B:14:0x004c, B:40:0x00ba, B:42:0x00bf, B:50:0x00e2, B:59:0x0107), top: B:77:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void k() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.n2.k():void");
    }
}
