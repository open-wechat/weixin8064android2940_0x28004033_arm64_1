package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.lk;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class lb implements la {

    /* renamed from: ac */
    private static final HashSet<String> f31706ac = new HashSet<>();

    /* renamed from: ad */
    private static final lk.g<a> f31707ad;

    /* renamed from: ae */
    private static final AtomicInteger f31708ae;

    /* renamed from: af */
    private static final Map<String, Map<String, c>> f31709af;

    /* renamed from: ag */
    private static final Map<String, StringBuilder> f31710ag;

    /* renamed from: com.tencent.mapsdk.internal.lb$1 */
    public static class AnonymousClass1 implements lk.e<a> {
        private static a b() {
            return new a();
        }

        @Override // com.tencent.mapsdk.internal.lk.e
        public final /* synthetic */ a a() {
            return new a();
        }
    }

    public static class a implements lk.h {

        /* renamed from: a */
        int f31711a = 3;

        /* renamed from: b */
        String f31712b = kx.f31642e;

        private a a(String str) {
            lb.f31708ae.incrementAndGet();
            this.f31712b = str;
            return this;
        }

        private a a(int i16) {
            lb.f31708ae.incrementAndGet();
            this.f31711a = i16;
            return this;
        }

        public final void a(Object... objArr) throws SecurityException {
            lb.f31708ae.incrementAndGet();
            lb.b(this.f31711a, this.f31712b, objArr);
            lb.f31707ad.a(this);
        }

        @Override // com.tencent.mapsdk.internal.lk.h
        public final lk.l a() {
            return new lk.d();
        }
    }

    public interface b {
        void a();
    }

    public static class c {

        /* renamed from: b */
        String f31714b;

        /* renamed from: d */
        b f31716d;

        /* renamed from: f */
        String f31718f;

        /* renamed from: g */
        String f31719g;

        /* renamed from: h */
        private String f31720h;

        /* renamed from: c */
        List<Long> f31715c = new CopyOnWriteArrayList();

        /* renamed from: a */
        AtomicInteger f31713a = new AtomicInteger(0);

        /* renamed from: e */
        final Map<String, Object> f31717e = new ConcurrentHashMap();

        public c(String str, String str2) {
            this.f31720h = str;
            this.f31714b = str2;
        }

        public final String toString() {
            return "TraceInfo{id='" + this.f31714b + "', values=" + this.f31717e + '}';
        }

        public final Object b(String str) {
            return this.f31717e.get(str);
        }

        public final boolean a(String str) {
            return this.f31714b.equals(str);
        }

        public final void b() {
            this.f31713a.set(0);
            this.f31715c.clear();
            this.f31716d = null;
            this.f31717e.clear();
        }

        public final String a() {
            StringBuilder sb6 = new StringBuilder("[");
            if (!TextUtils.isEmpty(this.f31719g)) {
                sb6.append(this.f31719g);
            }
            if (!this.f31720h.equals(this.f31714b)) {
                sb6.append("|");
                sb6.append(this.f31720h);
                sb6.append("|");
                sb6.append(this.f31714b);
            } else {
                sb6.append("|");
                sb6.append(this.f31720h);
            }
            if (!TextUtils.isEmpty(this.f31718f)) {
                sb6.append("|");
                sb6.append(this.f31718f);
            }
            sb6.append("]");
            return sb6.toString();
        }

        public final void a(String str, Object obj) {
            if (TextUtils.isEmpty(str) || obj == null) {
                return;
            }
            this.f31717e.put(str, obj);
        }
    }

    static {
        b(kx.f31654q);
        b(kx.f31656s);
        b(kx.f31658u);
        f31707ad = lk.a(30, new lk.e<a>() { // from class: com.tencent.mapsdk.internal.lb.1
            private static a b() {
                return new a();
            }

            @Override // com.tencent.mapsdk.internal.lk.e
            public final /* synthetic */ a a() {
                return new a();
            }
        });
        f31708ae = new AtomicInteger();
        f31709af = Collections.synchronizedMap(new Hashtable());
        f31710ag = new ConcurrentHashMap();
    }

    private static String c(String str) {
        return str;
    }

    public static int d(String str, String str2, int i16) {
        if (e(str, i16) && e(str, i16)) {
            Map<String, c> map = f31709af.get(str);
            c cVar = map != null ? map.get(str) : null;
            if (cVar != null) {
                Object objB = cVar.b(str2);
                if (objB instanceof AtomicInteger) {
                    return ((AtomicInteger) objB).get();
                }
            }
        }
        return 0;
    }

    private static String e(String str) {
        return str;
    }

    private static String f(String str, int i16) throws Throwable {
        String str2;
        if (TextUtils.isEmpty(str) || tf.f33003d) {
            return str;
        }
        List<String> listD = ks.d(new File(LogUtil.a(), "kv"));
        if (listD == null || listD.isEmpty() || TextUtils.isEmpty(listD.get(0))) {
            try {
                String strA = lc.a(hn.a() + tf.f33009j + tf.f33008i + tf.f33002c + tf.f33001b);
                try {
                    LogUtil.a(i16).b(kx.f31642e, strA);
                } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
                }
                str2 = strA;
            } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused2) {
                str2 = null;
            }
        } else {
            str2 = listD.get(0);
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                return lc.a(str2, str);
            }
        } catch (GeneralSecurityException unused3) {
        }
        return "";
    }

    private static int g(String str, String str2, int i16) {
        if (e(str, i16) && e(str, i16)) {
            Map<String, c> map = f31709af.get(str);
            c cVar = map != null ? map.get(str) : null;
            if (cVar != null) {
                Object objB = cVar.b(str2);
                if (objB instanceof AtomicInteger) {
                    AtomicInteger atomicInteger = (AtomicInteger) objB;
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    if (iDecrementAndGet >= 0) {
                        return iDecrementAndGet;
                    }
                    atomicInteger.set(0);
                    return 0;
                }
            }
        }
        return -1;
    }

    private static long h(String str, String str2, int i16) {
        if (e(str, i16)) {
            return a(str, str, str2, "", null, i16);
        }
        return 0L;
    }

    public static void b(String str, int i16) {
        if (e(str, i16)) {
            a(str, str, (b) null, i16);
        }
    }

    private static boolean c() {
        return LogUtil.e(kx.f31642e);
    }

    private static boolean e(String str, int i16) {
        return LogUtil.a(i16).a(4, kx.f31642e) && !f31706ac.contains(str);
    }

    public static void a(String str, int i16) {
        if (e(str, i16)) {
            a(str, str, (b) null, i16);
        }
    }

    public static Object c(String str, String str2, int i16) {
        if (e(str, i16) && e(str, i16)) {
            Map<String, c> map = f31709af.get(str);
            c cVar = map != null ? map.get(str) : null;
            if (cVar != null) {
                return cVar.b(str2);
            }
        }
        return null;
    }

    public static int e(String str, String str2, int i16) {
        if (e(str, i16) && e(str, i16)) {
            Map<String, c> map = f31709af.get(str);
            c cVar = map != null ? map.get(str) : null;
            if (cVar != null) {
                Object objB = cVar.b(str2);
                if (objB instanceof AtomicInteger) {
                    return ((AtomicInteger) objB).incrementAndGet();
                }
                cVar.a(str2, new AtomicInteger(1));
                return 1;
            }
        }
        return -1;
    }

    public static void b(String str, String str2, int i16) {
        if (e(str, i16)) {
            a(str, str2, (b) null, i16);
        }
    }

    public static void a(String str, String str2, int i16) {
        if (e(str, i16)) {
            a(str, str2, (b) null, i16);
        }
    }

    private static int b(String str, String str2, String str3, int i16) {
        if (!e(str, i16)) {
            return 0;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar != null) {
            Object objB = cVar.b(str3);
            if (objB instanceof AtomicInteger) {
                return ((AtomicInteger) objB).get();
            }
        }
        return 0;
    }

    private static void a(String str, b bVar, int i16) {
        if (e(str, i16)) {
            a(str, str, bVar, i16);
        }
    }

    private static int c(String str, String str2, String str3, int i16) {
        if (!e(str, i16)) {
            return -1;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar == null) {
            return -1;
        }
        Object objB = cVar.b(str3);
        if (objB instanceof AtomicInteger) {
            return ((AtomicInteger) objB).incrementAndGet();
        }
        cVar.a(str3, new AtomicInteger(1));
        return 1;
    }

    private static int d(String str, String str2, String str3, int i16) {
        if (!e(str, i16)) {
            return -1;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar != null) {
            Object objB = cVar.b(str3);
            if (objB instanceof AtomicInteger) {
                AtomicInteger atomicInteger = (AtomicInteger) objB;
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                if (iDecrementAndGet >= 0) {
                    return iDecrementAndGet;
                }
                atomicInteger.set(0);
                return 0;
            }
        }
        return -1;
    }

    private static void a(String str, String str2, b bVar, int i16) {
        c cVar;
        if (e(str, i16)) {
            Map<String, Map<String, c>> map = f31709af;
            Map<String, c> map2 = map.get(str);
            if (map2 == null) {
                HashMap map3 = new HashMap();
                cVar = new c(str, str2);
                map3.put(str2, cVar);
                map.put(str, map3);
            } else {
                cVar = map2.get(str2);
                if (cVar == null) {
                    cVar = new c(str, str2);
                    map2.put(str2, cVar);
                } else {
                    cVar.b();
                }
            }
            cVar.f31714b = str2;
            cVar.f31716d = bVar;
            cVar.f31715c.add(Long.valueOf(System.currentTimeMillis()));
            cVar.f31719g = "Begin";
            a(cVar, i16);
        }
    }

    public static long b(String str, String str2, Object obj, int i16) {
        if (e(str, i16)) {
            return a(str, str, "", str2, obj, i16);
        }
        return 0L;
    }

    private static boolean b(String str, String str2) {
        return a(str, str2) != null;
    }

    public static long f(String str, String str2, int i16) {
        if (!e(str, i16)) {
            return 0L;
        }
        c cVarA = a(str, str2);
        if (cVarA != null) {
            cVarA.f31719g = "End";
        }
        long jA = a(cVarA, i16);
        if (jA != -1) {
            f31709af.remove(str);
        }
        return jA;
    }

    public static void b(String str) {
        f31706ac.add(str);
    }

    public static long c(String str, int i16) {
        if (e(str, i16)) {
            return f(str, str, i16);
        }
        return 0L;
    }

    public static long d(String str, int i16) {
        if (e(str, i16) && e(str, i16)) {
            return a(str, str, str, "", null, i16);
        }
        return 0L;
    }

    public static void b(int i16, String str, Object... objArr) throws SecurityException {
        Class<?>[] parameterTypes;
        if (LogUtil.e(kx.f31642e)) {
            if (f31706ac.contains(str)) {
                f31708ae.set(0);
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
            if (stackTrace != null) {
                int length = stackTrace.length;
                AtomicInteger atomicInteger = f31708ae;
                if (length <= atomicInteger.get() + 3) {
                    return;
                }
                StackTraceElement stackTraceElement = stackTrace[atomicInteger.get() + 3];
                atomicInteger.set(0);
                StringBuilder sb6 = new StringBuilder();
                try {
                    for (Method method : Class.forName(stackTraceElement.getClassName()).getDeclaredMethods()) {
                        if (method.getName().equals(stackTraceElement.getMethodName())) {
                            parameterTypes = method.getParameterTypes();
                            break;
                        }
                    }
                } catch (ClassNotFoundException unused) {
                }
                parameterTypes = null;
                if (stackTraceElement.isNativeMethod()) {
                    sb6.append("(Native Method)");
                } else if (stackTraceElement.getFileName() != null) {
                    if (stackTraceElement.getLineNumber() >= 0) {
                        sb6.append("(");
                        sb6.append(stackTraceElement.getFileName());
                        sb6.append(":");
                        sb6.append(stackTraceElement.getLineNumber());
                        sb6.append(")");
                    } else {
                        sb6.append("(");
                        sb6.append(stackTraceElement.getFileName());
                        sb6.append(")");
                    }
                } else if (stackTraceElement.getLineNumber() >= 0) {
                    sb6.append("(Unknown Source:");
                    sb6.append(stackTraceElement.getLineNumber());
                    sb6.append(")");
                } else {
                    sb6.append("(Unknown Source)");
                }
                sb6.append("==");
                sb6.append(threadCurrentThread.getName());
                sb6.append(":");
                sb6.append(threadCurrentThread.getId());
                sb6.append("==#");
                sb6.append(stackTraceElement.getMethodName());
                sb6.append("(");
                if (parameterTypes != null && parameterTypes.length > 0) {
                    int i17 = 0;
                    for (Class<?> cls : parameterTypes) {
                        sb6.append(cls.getSimpleName());
                        if (i17 != parameterTypes.length - 1) {
                            sb6.append(",");
                        }
                        i17++;
                    }
                }
                sb6.append(")");
                StringBuilder sb7 = new StringBuilder();
                int i18 = 0;
                for (Object obj : objArr) {
                    i18++;
                    sb7.append("[");
                    sb7.append(i18);
                    sb7.append("] ");
                    sb7.append(obj);
                }
                if (i18 > 0) {
                    sb6.append((CharSequence) sb7);
                }
                if (TextUtils.isEmpty(str)) {
                    str = kx.f31642e;
                }
                if (i16 == 2) {
                    LogUtil.a(str, sb6.toString());
                    return;
                }
                if (i16 == 3) {
                    LogUtil.b(str, sb6.toString());
                    return;
                }
                if (i16 == 4) {
                    LogUtil.c(str, sb6.toString());
                } else if (i16 != 5) {
                    if (i16 != 6) {
                        return;
                    }
                    LogUtil.e(str, sb6.toString());
                } else {
                    LogUtil.d(str, sb6.toString());
                }
            }
        }
    }

    private static boolean d(String str) {
        return a(str, str) != null;
    }

    public static void a(String str, String str2, Object obj, int i16) {
        if (e(str, i16)) {
            a(str, str, str2, obj, i16);
        }
    }

    public static void a(String str, String str2, String str3, Object obj, int i16) {
        if (e(str, i16)) {
            Map<String, c> map = f31709af.get(str);
            c cVar = map != null ? map.get(str2) : null;
            if (cVar != null) {
                cVar.a(str3, obj);
                cVar.f31719g = "Set";
                LogUtil.a(i16).b(kx.f31642e, cVar.a() + ":" + str3 + "=>" + obj);
            }
        }
    }

    private static Object a(String str, String str2, String str3, int i16) {
        if (!e(str, i16)) {
            return null;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar != null) {
            return cVar.b(str3);
        }
        return null;
    }

    private static int a(String str, String str2, String str3, int i16, int i17) {
        int i18 = -1;
        if (!e(str, i17)) {
            return -1;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar != null) {
            Object objB = cVar.b(str3);
            i18 = 1;
            if (objB instanceof AtomicInteger) {
                if (i16 <= 0) {
                    i16 = 1;
                }
                AtomicInteger atomicInteger = (AtomicInteger) objB;
                int i19 = atomicInteger.get() + i16;
                atomicInteger.set(i19);
                return i19;
            }
            cVar.a(str3, new AtomicInteger(1));
        }
        return i18;
    }

    private static long a(String str, String str2, String str3, String str4, Object obj, int i16) {
        if (!e(str, i16)) {
            return 0L;
        }
        a(str, str2, str4, obj, i16);
        c cVarA = a(str, str2);
        if (cVarA != null) {
            cVarA.f31719g = "Log";
            cVarA.f31713a.incrementAndGet();
            cVarA.f31718f = str3;
            cVarA.f31715c.add(Long.valueOf(System.currentTimeMillis()));
        }
        return a(cVarA, i16);
    }

    private static long a(c cVar, int i16) {
        long jLongValue;
        long jLongValue2 = -1;
        if (cVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVar.f31715c.size() > 0) {
                jLongValue2 = jCurrentTimeMillis - cVar.f31715c.get(0).longValue();
                jLongValue = jCurrentTimeMillis - cVar.f31715c.get(r4.size() - 1).longValue();
            } else {
                jLongValue = -1;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(cVar.a());
            if (cVar.f31713a.get() != 0) {
                sb6.append("$idx:");
                sb6.append(cVar.f31713a.get());
            }
            if (jLongValue2 > 0) {
                sb6.append("$ut:");
                sb6.append(jLongValue2);
                sb6.append("ms");
            }
            if (jLongValue > 0) {
                sb6.append("$it:");
                sb6.append(jLongValue);
                sb6.append("ms");
            }
            Map<String, Object> map = cVar.f31717e;
            if (map != null && !map.isEmpty()) {
                sb6.append("$val:");
                sb6.append(cVar.f31717e);
            }
            LogUtil.a(i16).c(kx.f31642e, sb6.toString());
        }
        return jLongValue2;
    }

    private static c a(String str, String str2) {
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str2) : null;
        if (cVar == null || !cVar.a(str2)) {
            return null;
        }
        return cVar;
    }

    private static a a(int i16) {
        f31708ae.incrementAndGet();
        a aVarA = f31707ad.a();
        aVarA.f31711a = i16;
        return aVarA;
    }

    public static a a(String str) {
        f31708ae.incrementAndGet();
        a aVarA = f31707ad.a();
        aVarA.f31712b = str;
        return aVarA;
    }

    private static void a(Throwable th6, int i16) {
        if (th6 != null) {
            StringBuilder sb6 = new StringBuilder();
            try {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th6.printStackTrace(printWriter);
                for (Throwable cause = th6.getCause(); cause != null; cause = cause.getCause()) {
                    cause.printStackTrace(printWriter);
                }
                printWriter.close();
                sb6.append(stringWriter.toString());
                sb6.append("\n =============== ");
            } catch (Throwable unused) {
            }
            LogUtil.a(i16).e(kx.f31642e, sb6.toString());
        }
    }

    public static void a(Object... objArr) throws SecurityException {
        if (LogUtil.e(kx.f31642e)) {
            f31708ae.incrementAndGet();
            b(3, kx.f31642e, objArr);
        }
    }

    private static int a(String str, String str2, int i16, int i17) {
        if (!e(str, i17)) {
            return -1;
        }
        Map<String, c> map = f31709af.get(str);
        c cVar = map != null ? map.get(str) : null;
        if (cVar == null) {
            return -1;
        }
        Object objB = cVar.b(str2);
        if (objB instanceof AtomicInteger) {
            if (i16 <= 0) {
                i16 = 1;
            }
            AtomicInteger atomicInteger = (AtomicInteger) objB;
            int i18 = atomicInteger.get() + i16;
            atomicInteger.set(i18);
            return i18;
        }
        cVar.a(str2, new AtomicInteger(1));
        return 1;
    }
}
