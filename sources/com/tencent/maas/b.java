package com.tencent.maas;

import com.tencent.cso.CsoLoader;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
import ls0.j2;
import ns0.t;
import s.e;

/* loaded from: classes10.dex */
public class b implements s7.b {

    /* renamed from: a, reason: collision with root package name */
    public final c f29311a;

    public b(c cVar) {
        this.f29311a = cVar;
    }

    @Override // s7.b
    public boolean a(String str, int i16) {
        String absolutePath;
        String str2;
        ((j2) this.f29311a).getClass();
        if (o.b(str, "MaasSDK")) {
            t tVar = t.f313988a;
            ReentrantLock reentrantLock = t.f313992e;
            reentrantLock.lock();
            try {
                tVar.h();
            } finally {
                reentrantLock.unlock();
            }
        } else {
            Set set = xq.b.f426190a;
            xq.b.class.getClassLoader();
            ClassLoader classLoader = xq.b.class.getClassLoader();
            ClassLoader classLoader2 = (ClassLoader) ((ConcurrentHashMap) xq.b.f426192c).get(str);
            String str3 = null;
            if (classLoader2 == null) {
                String str4 = ShareConstants.SO_PATH + str + ".so";
                Set set2 = xq.b.f426190a;
                synchronized (set2) {
                    Iterator it = ((TreeSet) set2).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            absolutePath = null;
                            break;
                        }
                        File file = new File((String) it.next(), str4);
                        if (!file.isDirectory() && file.canRead()) {
                            absolutePath = file.getAbsolutePath();
                            break;
                        }
                    }
                }
                if (absolutePath != null) {
                    try {
                        CsoLoader.f(Runtime.getRuntime(), absolutePath);
                        xq.b.b(2, "MicroMsg.LoadLibrary", "[+] Library [%s] was loaded, path: %s", str, absolutePath);
                        xq.b.a(str, absolutePath, classLoader);
                    } catch (UnsatisfiedLinkError unused) {
                        try {
                            Thread.sleep(50L);
                        } catch (Throwable unused2) {
                        }
                        CsoLoader.f(Runtime.getRuntime(), absolutePath);
                        xq.b.b(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s", str, absolutePath);
                        xq.b.a(str, absolutePath, classLoader);
                    }
                } else {
                    xq.b.b(2, "MicroMsg.LoadLibrary", "[+] Try to load library [%s] with cl: %s", str, classLoader);
                    Method[] methodArr = xq.b.f426194e;
                    synchronized (methodArr) {
                        try {
                            Method declaredMethod = methodArr[0];
                            if (declaredMethod == null) {
                                declaredMethod = ClassLoader.class.getDeclaredMethod("findLibrary", String.class);
                                declaredMethod.setAccessible(true);
                                methodArr[0] = declaredMethod;
                            }
                            str2 = (String) declaredMethod.invoke(classLoader, str);
                        } catch (Throwable unused3) {
                            String str5 = "[-] Fail to find library in classloader: " + classLoader;
                            Object[] objArr = new Object[0];
                            ThreadLocal threadLocal = xq.b.f426196g;
                            Boolean bool = (Boolean) threadLocal.get();
                            if (bool == null || !bool.booleanValue()) {
                                threadLocal.set(Boolean.TRUE);
                                rc.c.b("MicroMsg.LoadLibrary", str5, objArr);
                                threadLocal.set(Boolean.FALSE);
                            }
                        }
                    }
                    str3 = str2;
                    if (str3 != null) {
                        try {
                            CsoLoader.f(Runtime.getRuntime(), str3);
                            xq.b.b(2, "MicroMsg.LoadLibrary", "[+] Library [%s] was loaded, path: %s", str, str3);
                            xq.b.a(str, str3, classLoader);
                        } catch (UnsatisfiedLinkError unused4) {
                            try {
                                Thread.sleep(5L);
                            } catch (Throwable unused5) {
                            }
                            try {
                                CsoLoader.f(Runtime.getRuntime(), str3);
                                xq.b.b(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s", str, str3);
                                xq.b.a(str, str3, classLoader);
                            } catch (UnsatisfiedLinkError unused6) {
                            }
                        }
                    }
                }
                ((ConcurrentHashMap) xq.b.f426192c).put(str, classLoader);
            } else if (classLoader2 != classLoader) {
                UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("Library " + str + "to be loaded by classloader: " + classLoader + " has already loaded by classloader: " + classLoader2);
                List list = xq.b.f426191b;
                synchronized (list) {
                    Iterator it5 = ((ArrayList) list).iterator();
                    if (!it5.hasNext()) {
                        throw unsatisfiedLinkError;
                    }
                    e.a(it5.next());
                    throw null;
                }
            }
        }
        return true;
    }
}
