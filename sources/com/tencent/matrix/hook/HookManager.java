package com.tencent.matrix.hook;

import android.text.TextUtils;
import eh.b;
import eh.c;
import eh.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kh.a;
import vi.j;

/* loaded from: classes11.dex */
public class HookManager {

    /* renamed from: e, reason: collision with root package name */
    public static final HookManager f34045e = new HookManager();

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f34046a = false;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f34047b = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public final Set f34048c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public d f34049d = null;

    public static String d(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (!stackTraceElement.getClassName().contains("java.lang.Thread")) {
                sb6.append(stackTraceElement);
                sb6.append(';');
            }
        }
        return sb6.toString();
    }

    private native void doFinalInitializeNative(boolean z16);

    private native boolean doPreHookInitializeNative(boolean z16);

    public static String getStack() {
        try {
            Thread threadCurrentThread = Thread.currentThread();
            if (!a.a(threadCurrentThread)) {
                return "ERROR: invalid";
            }
            f34045e.getClass();
            return d(threadCurrentThread.getStackTrace());
        } catch (Throwable th6) {
            return "ERROR: " + d(th6.getStackTrace());
        }
    }

    public HookManager a(b bVar) {
        if (bVar != null && bVar.f221298a != eh.a.COMMIT_SUCCESS) {
            synchronized (this.f34048c) {
                ((HashSet) this.f34048c).add(bVar);
            }
        }
        return this;
    }

    public void b() {
        j.c("Matrix.HookManager", "commitHooks", new Object[0]);
        synchronized (this.f34047b) {
            synchronized (this.f34048c) {
                if (((HashSet) this.f34048c).isEmpty()) {
                    return;
                }
                if (this.f34046a) {
                    c();
                } else {
                    try {
                        d dVar = this.f34049d;
                        if (dVar != null) {
                            dVar.loadLibrary("matrix-hookcommon");
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add("matrix-hookcommon");
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/hook/HookManager", "commitHooks", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                            System.loadLibrary((String) arrayList.get(0));
                            ie0.a.f(obj, "com/tencent/matrix/hook/HookManager", "commitHooks", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                        }
                        if (!doPreHookInitializeNative(false)) {
                            throw new c("Fail to do hook common pre-hook initialize.");
                        }
                        c();
                        doFinalInitializeNative(false);
                        this.f34046a = true;
                    } catch (Throwable th6) {
                        j.d("Matrix.HookManager", th6, "", new Object[0]);
                    }
                }
            }
        }
    }

    public final void c() {
        j.c("Matrix.HookManager", "commitHooksLocked, hooks=" + this.f34048c, new Object[0]);
        synchronized (this.f34048c) {
            Iterator it = ((HashSet) this.f34048c).iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                String strA = bVar.a();
                if (!TextUtils.isEmpty(strA)) {
                    try {
                        d dVar = this.f34049d;
                        if (dVar != null) {
                            dVar.loadLibrary(strA);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strA);
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/hook/HookManager", "commitHooksLocked", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                            System.loadLibrary((String) arrayList.get(0));
                            ie0.a.f(obj, "com/tencent/matrix/hook/HookManager", "commitHooksLocked", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                        }
                    } catch (Throwable th6) {
                        j.d("Matrix.HookManager", th6, "", new Object[0]);
                        j.b("Matrix.HookManager", "Fail to load native library for %s, skip next steps.", bVar.getClass().getName());
                        bVar.f221298a = eh.a.COMMIT_FAIL_ON_LOAD_LIB;
                    }
                }
            }
            Iterator it5 = ((HashSet) this.f34048c).iterator();
            while (it5.hasNext()) {
                b bVar2 = (b) it5.next();
                if (bVar2.f221298a != eh.a.UNCOMMIT) {
                    j.b("Matrix.HookManager", "%s has failed steps before, skip calling onConfigure on it.", bVar2.getClass().getName());
                } else if (!bVar2.b()) {
                    j.b("Matrix.HookManager", "Fail to configure %s, skip next steps", bVar2.getClass().getName());
                    bVar2.f221298a = eh.a.COMMIT_FAIL_ON_CONFIGURE;
                }
            }
            Iterator it6 = ((HashSet) this.f34048c).iterator();
            while (it6.hasNext()) {
                b bVar3 = (b) it6.next();
                if (bVar3.f221298a != eh.a.UNCOMMIT) {
                    j.b("Matrix.HookManager", "%s has failed steps before, skip calling onHook on it.", bVar3.getClass().getName());
                } else if (bVar3.c(false)) {
                    j.c("Matrix.HookManager", "%s is committed successfully.", bVar3.getClass().getName());
                    bVar3.f221298a = eh.a.COMMIT_SUCCESS;
                } else {
                    j.b("Matrix.HookManager", "Fail to do hook in %s.", bVar3.getClass().getName());
                    bVar3.f221298a = eh.a.COMMIT_FAIL_ON_HOOK;
                }
            }
            ((HashSet) this.f34048c).clear();
        }
    }
}
