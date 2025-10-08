package com.facebook.soloader;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public abstract class c0 {

    /* renamed from: b */
    public static y f25634b;

    /* renamed from: f */
    public static m0[] f25638f;

    /* renamed from: g */
    public static d f25639g;

    /* renamed from: k */
    public static int f25643k;

    /* renamed from: c */
    public static final ReentrantReadWriteLock f25635c = new ReentrantReadWriteLock();

    /* renamed from: d */
    public static d0[] f25636d = null;

    /* renamed from: e */
    public static final AtomicInteger f25637e = new AtomicInteger(0);

    /* renamed from: h */
    public static final HashSet f25640h = new HashSet();

    /* renamed from: i */
    public static final Map f25641i = new HashMap();

    /* renamed from: j */
    public static final Set f25642j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: l */
    public static int f25644l = 0;

    /* renamed from: a */
    public static final boolean f25633a = true;

    public static void a(Context context, ArrayList arrayList, int i16) throws IOException {
        if ((f25643k & 8) != 0) {
            f25638f = null;
            File fileI = m0.i(context, "lib-main");
            try {
                e0.a(fileI);
                return;
            } catch (IOException unused) {
                fileI.getCanonicalPath();
                return;
            }
        }
        File file = new File(context.getApplicationInfo().sourceDir);
        ArrayList arrayList2 = new ArrayList();
        c cVar = new c(context, file, "lib-main", i16);
        arrayList2.add(cVar);
        cVar.toString();
        if (context.getApplicationInfo().splitSourceDirs != null) {
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i17 = 0;
            int i18 = 0;
            while (i17 < length) {
                c cVar2 = new c(context, new File(strArr[i17]), "lib-" + i18, i16);
                cVar2.toString();
                arrayList2.add(cVar2);
                i17++;
                i18++;
            }
        }
        f25638f = (m0[]) arrayList2.toArray(new m0[arrayList2.size()]);
        arrayList.addAll(0, arrayList2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0049, code lost:
    
        r5 = r6.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x004b, code lost:
    
        if (r7 >= r5) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x004d, code lost:
    
        r8 = r6[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x004f, code lost:
    
        monitor-enter(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0050, code lost:
    
        r9 = r8.h(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0054, code lost:
    
        monitor-enter(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0055, code lost:
    
        r8.f25678d = r11;
        r8.b(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x005b, code lost:
    
        monitor-exit(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x005c, code lost:
    
        monitor-exit(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x005d, code lost:
    
        r8 = r8.a(r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0061, code lost:
    
        if (r8 != 1) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0063, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0065, code lost:
    
        r7 = r7 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(java.lang.String r11, int r12, android.os.StrictMode.ThreadPolicy r13) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.c0.b(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    public static synchronized void c(y yVar) {
        Method declaredMethod;
        String strJoin;
        if (yVar == null) {
            if (f25634b != null) {
                return;
            }
        }
        if (yVar != null) {
            f25634b = yVar;
            return;
        }
        Runtime runtime = Runtime.getRuntime();
        if (Build.VERSION.SDK_INT > 27) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        boolean z16 = declaredMethod != null;
        String strA = z16 ? a0.a() : null;
        if (strA == null) {
            strJoin = null;
        } else {
            String[] strArrSplit = strA.split(":");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str : strArrSplit) {
                if (!str.contains("!")) {
                    arrayList.add(str);
                }
            }
            strJoin = TextUtils.join(":", arrayList);
        }
        f25634b = new z(z16, strA, strJoin, runtime, declaredMethod);
    }

    public static void d(Context context, int i16, y yVar) {
        int i17;
        if (f25636d != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f25635c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            f25643k = i16;
            ArrayList arrayList = new ArrayList();
            String str = System.getenv("LD_LIBRARY_PATH");
            if (str == null) {
                str = Process.is64Bit() ? "/vendor/lib64:/system/lib64" : "/vendor/lib:/system/lib";
            }
            for (String str2 : str.split(":")) {
                arrayList.add(new f(new File(str2), 2));
            }
            if (context != null) {
                if ((i16 & 1) != 0) {
                    f25638f = null;
                    arrayList.add(0, new n(context, "lib-main"));
                } else {
                    if (e0.d(context, f25644l)) {
                        e eVar = new e(context);
                        eVar.toString();
                        arrayList.add(0, eVar);
                    } else {
                        int i18 = f25644l;
                        if (i18 != 1) {
                            if (i18 != 2 && i18 != 3) {
                                throw new RuntimeException("Unsupported app type, we should not reach here");
                            }
                            i17 = 1;
                        } else {
                            i17 = 0;
                        }
                        d dVar = new d(context, i17);
                        f25639g = dVar;
                        dVar.toString();
                        arrayList.add(0, f25639g);
                    }
                    a(context, arrayList, 1);
                }
            }
            d0[] d0VarArr = (d0[]) arrayList.toArray(new d0[arrayList.size()]);
            reentrantReadWriteLock.writeLock().lock();
            int i19 = (f25643k & 2) != 0 ? 1 : 0;
            reentrantReadWriteLock.writeLock().unlock();
            int length = d0VarArr.length;
            while (true) {
                int i26 = length - 1;
                if (length <= 0) {
                    f25636d = d0VarArr;
                    f25637e.getAndIncrement();
                    int length2 = f25636d.length;
                    return;
                } else {
                    Objects.toString(d0VarArr[i26]);
                    d0VarArr[i26].b(i19);
                    length = i26;
                }
            }
        } catch (Throwable th6) {
            throw th6;
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public static boolean e(String str, int i16) {
        Boolean boolValueOf;
        boolean z16;
        if (f25636d == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = f25635c;
            reentrantReadWriteLock.readLock().lock();
            try {
            } catch (Throwable th6) {
                reentrantReadWriteLock = f25635c;
                throw th6;
            }
            if (f25636d == null) {
                if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        if (!(f25636d != null)) {
                            throw new IllegalStateException("SoLoader.init() not yet called");
                        }
                    } finally {
                        reentrantReadWriteLock.readLock().unlock();
                    }
                } else {
                    synchronized (c0.class) {
                        boolean z17 = !f25640h.contains(str);
                        if (z17) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(str);
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/facebook/soloader/SoLoader", "loadLibraryOnNonAndroid", "(Ljava/lang/String;)Ljava/lang/Boolean;", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                            CsoLoader.e((String) arrayList.get(0));
                            ie0.a.f(obj, "com/facebook/soloader/SoLoader", "loadLibraryOnNonAndroid", "(Ljava/lang/String;)Ljava/lang/Boolean;", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                        }
                        boolValueOf = Boolean.valueOf(z17);
                    }
                }
                reentrantReadWriteLock = f25635c;
                throw th6;
            }
            boolValueOf = null;
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (f25644l != 2) {
        }
        String strMapLibraryName = System.mapLibraryName(str);
        boolean zF = false;
        do {
            try {
                zF = f(strMapLibraryName, str, null, i16, null);
                z16 = false;
            } catch (UnsatisfiedLinkError e16) {
                AtomicInteger atomicInteger = f25637e;
                int i17 = atomicInteger.get();
                ReentrantReadWriteLock reentrantReadWriteLock2 = f25635c;
                reentrantReadWriteLock2.writeLock().lock();
                try {
                    try {
                        if (f25639g == null || !f25639g.c()) {
                            z16 = false;
                        } else {
                            atomicInteger.getAndIncrement();
                            z16 = true;
                        }
                        reentrantReadWriteLock2.writeLock().unlock();
                        if (atomicInteger.get() == i17) {
                            throw e16;
                        }
                    } catch (IOException e17) {
                        throw new RuntimeException(e17);
                    }
                } catch (Throwable th7) {
                    reentrantReadWriteLock2.writeLock().unlock();
                    throw th7;
                }
            }
        } while (z16);
        return zF;
    }

    public static boolean f(String str, String str2, String str3, int i16, StrictMode.ThreadPolicy threadPolicy) {
        boolean z16;
        Object obj;
        boolean z17 = false;
        if (!TextUtils.isEmpty(str2) && f25642j.contains(str2)) {
            return false;
        }
        synchronized (c0.class) {
            HashSet hashSet = f25640h;
            if (!hashSet.contains(str)) {
                z16 = false;
            } else {
                if (str3 == null) {
                    return false;
                }
                z16 = true;
            }
            Map map = f25641i;
            if (((HashMap) map).containsKey(str)) {
                obj = ((HashMap) map).get(str);
            } else {
                Object obj2 = new Object();
                ((HashMap) map).put(str, obj2);
                obj = obj2;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = f25635c;
            reentrantReadWriteLock.readLock().lock();
            try {
                synchronized (obj) {
                    if (!z16) {
                        try {
                            synchronized (c0.class) {
                                if (hashSet.contains(str)) {
                                    if (str3 == null) {
                                        reentrantReadWriteLock.readLock().unlock();
                                        return false;
                                    }
                                    z16 = true;
                                }
                                if (!z16) {
                                    try {
                                        b(str, i16, threadPolicy);
                                        synchronized (c0.class) {
                                            try {
                                                hashSet.add(str);
                                            } finally {
                                            }
                                        }
                                    } catch (UnsatisfiedLinkError e16) {
                                        String message = e16.getMessage();
                                        if (message == null || !message.contains("unexpected e_machine:")) {
                                            throw e16;
                                        }
                                        throw new b0(e16, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    if ((i16 & 16) == 0) {
                        if (!TextUtils.isEmpty(str2) && f25642j.contains(str2)) {
                            z17 = true;
                        }
                        if (str3 != null && !z17) {
                            if (f25633a) {
                                a.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                            }
                            try {
                                try {
                                    u.a(str2);
                                    throw null;
                                } catch (UnsatisfiedLinkError e17) {
                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e17);
                                }
                            } finally {
                                boolean z18 = f25633a;
                            }
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return !z16;
                }
            } catch (Throwable th7) {
                f25635c.readLock().unlock();
                throw th7;
            }
        }
    }
}
