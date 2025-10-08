package com.tencent.mm.ipcinvoker;

import android.app.Application;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import com.tencent.mm.app.h5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public abstract class d0 {
    public static void a(String str, s0 s0Var) {
        q qVarB = q.b();
        if (s0Var == null) {
            qVarB.getClass();
            return;
        }
        synchronized (qVarB.f64393f) {
            Set hashSet = (Set) ((HashMap) qVarB.f64393f).get(str);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(s0Var);
            ((HashMap) qVarB.f64393f).put(str, hashSet);
        }
    }

    public static void b(String str, t0 t0Var) {
        q qVarB = q.b();
        if (t0Var == null) {
            qVarB.getClass();
            return;
        }
        synchronized (qVarB.f64391d) {
            Set hashSet = (Set) ((HashMap) qVarB.f64391d).get(str);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(t0Var);
            ((HashMap) qVarB.f64391d).put(str, hashSet);
        }
    }

    public static void c(String str, u0 u0Var) {
        q qVarB = q.b();
        if (u0Var == null) {
            qVarB.getClass();
            return;
        }
        synchronized (qVarB.f64392e) {
            Set hashSet = (Set) ((HashMap) qVarB.f64392e).get(str);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(u0Var);
            ((HashMap) qVarB.f64392e).put(str, hashSet);
        }
    }

    public static boolean d(String str, Parcelable parcelable, Class cls, r rVar) {
        return e(str, parcelable, cls, rVar, null);
    }

    public static boolean e(String str, Parcelable parcelable, Class cls, r rVar, String str2) {
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.IPCInvoker", "invokeAsync failed, process is null or nil.", new Object[0]);
            return false;
        }
        if (cls == null) {
            af0.c.a("IPC.IPCInvoker", "invokeAsync failed, taskClass is null(process : %s).", str);
            return false;
        }
        i0.b();
        z zVar = new z(cls, str, parcelable, rVar, str2);
        r0 r0Var = r0.f64395b;
        a0 a0Var = new a0(str2, zVar);
        if (y.f64471d == null) {
            a0Var.run();
            return true;
        }
        if (h5.a(a3.f181960a) == h5.f50836h && !a3.f181960a.getPackageName().equals(str)) {
            ol.i iVar = (ol.i) ol.i.f320405g.b();
            Application[] applicationArr = iVar.f320408c;
            if (applicationArr[0] == null) {
                synchronized (applicationArr) {
                    if (iVar.f320408c[0] == null) {
                        throw new IllegalStateException("Please call install(...) first.");
                    }
                }
            }
            synchronized (iVar.f320409d) {
                Boolean bool = iVar.f320409d[0];
                if (bool == null) {
                    m2.j("MicroMsg.FirstScreenArrangement2", "[+] Undetermined startup type, but run action %s directly with run_immediately:%s, first_ui_shown:%s", a0Var, Boolean.TRUE, Boolean.valueOf(iVar.f320411f));
                    ((rd5.t0) rd5.t0.f344539d).h(a0Var, "FirstScreenArrangedTasks");
                } else if (!bool.booleanValue() || iVar.f320411f) {
                    ((rd5.t0) rd5.t0.f344539d).h(a0Var, "FirstScreenArrangedTasks");
                } else {
                    m2.j("MicroMsg.FirstScreenArrangement2", "[+] Startup by ui and the first biz ui is not shown, pending action %s.", a0Var);
                    ((ArrayList) iVar.f320410e).add(a0Var);
                }
            }
        } else {
            a0Var.run();
        }
        return true;
    }

    public static Parcelable f(String str, Parcelable parcelable, Class cls) {
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.IPCInvoker", "invokeSync failed, process is null or nil.", new Object[0]);
            return null;
        }
        if (cls == null) {
            af0.c.a("IPC.IPCInvoker", "invokeSync failed, taskClass is null(process : %s).", str);
            return null;
        }
        i0.b();
        if (y.b(str)) {
            Object objInvoke = ((k0) v0.a(cls, k0.class)).invoke(parcelable);
            if (objInvoke == null) {
                return null;
            }
            return (Parcelable) objInvoke;
        }
        l(cls);
        ue0.c cVarA = q.b().a(str, false);
        try {
            if (cVarA == null) {
                af0.c.a("IPC.IPCInvoker", "invokeSync failed, get bridge is null by process(%s).", str);
                return null;
            }
            af0.c.b("IPC.IPCInvoker", "invokeSync run, task=" + cls + ", proc=" + str, new Object[0]);
            Bundle bundle = new Bundle();
            bundle.putParcelable("__remote_task_data", parcelable);
            Bundle bundleS4 = cVarA.S4(bundle, cls.getName());
            if (bundleS4 == null) {
                return null;
            }
            bundleS4.setClassLoader(d0.class.getClassLoader());
            return bundleS4.getParcelable("__remote_task_result_data");
        } catch (RemoteException e16) {
            af0.c.f2836a.a(3, "IPC.IPCInvoker", "invokeSync failed, ipc invoke error : %s", e16);
            return null;
        } finally {
            l(null);
        }
    }

    public static boolean g(String str) {
        if (y.b(str)) {
            return true;
        }
        q qVarB = q.b();
        qVarB.getClass();
        if (!((y.b(str) || ((ConcurrentHashMap) qVarB.f64390c).get(str) == null) ? false : true)) {
            return false;
        }
        p pVar = (p) ((ConcurrentHashMap) qVarB.f64390c).get(str);
        return (pVar == null || pVar.f64383c || pVar.f64382b == null || pVar.f64381a == null) ? false : true;
    }

    public static void h(r rVar) {
        b0 b0Var;
        if (rVar == null) {
            return;
        }
        Map map = b0.f64332g;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) ((WeakHashMap) map).get(rVar);
            b0Var = weakReference == null ? null : (b0) weakReference.get();
        }
        if (b0Var != null) {
            b0Var.e();
        }
        Set set = ye0.a.f435040a;
        synchronized (set) {
            ((HashSet) set).remove(rVar);
        }
    }

    public static boolean i(String str, s0 s0Var) {
        q qVarB = q.b();
        boolean zRemove = false;
        if (s0Var == null) {
            qVarB.getClass();
        } else {
            synchronized (qVarB.f64393f) {
                Set set = (Set) ((HashMap) qVarB.f64393f).get(str);
                if (set != null) {
                    zRemove = set.remove(s0Var);
                }
            }
        }
        return zRemove;
    }

    public static void j(String str, t0 t0Var) {
        q qVarB = q.b();
        if (t0Var == null) {
            qVarB.getClass();
            return;
        }
        synchronized (qVarB.f64391d) {
            Set set = (Set) ((HashMap) qVarB.f64391d).get(str);
            if (set != null) {
                set.remove(t0Var);
            }
        }
    }

    public static void k(String str, u0 u0Var) {
        q qVarB = q.b();
        if (u0Var == null) {
            qVarB.getClass();
            return;
        }
        synchronized (qVarB.f64392e) {
            Set set = (Set) ((HashMap) qVarB.f64392e).get(str);
            if (set != null) {
                set.remove(u0Var);
            }
        }
    }

    public static void l(Class cls) {
        if (q.f64387i == null) {
            q.f64387i = new ThreadLocal();
        }
        q.f64387i.set(cls);
    }
}
