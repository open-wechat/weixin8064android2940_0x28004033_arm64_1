package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class i1 {

    /* renamed from: b */
    public static boolean f279988b;

    /* renamed from: a */
    public static final i1 f279987a = new i1();

    /* renamed from: c */
    public static final oh5.g f279989c = oh5.h.a(h1.f279967d);

    public final void a(j0 j0Var) {
        m2.j("TaskManager", "setTask pkgId=" + j0Var.a() + ", task=" + j0Var.hashCode(), null);
        synchronized (c()) {
            f279987a.c().put(Long.valueOf(j0Var.a()), j0Var);
        }
        ((rd5.t0) rd5.t0.f344539d).g(new e1(j0Var));
    }

    public final int b(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        int i16 = 0;
        if (!f279988b) {
            return 0;
        }
        synchronized (c()) {
            HashMap mapC = f279987a.c();
            if (!mapC.isEmpty()) {
                Iterator it = mapC.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Boolean) predicate.invoke(((Map.Entry) it.next()).getValue())).booleanValue()) {
                        i16++;
                    }
                }
            }
        }
        return i16;
    }

    public final HashMap c() {
        return (HashMap) ((oh5.n) f279989c).getValue();
    }

    public final j0 d(long j16) {
        j0 g0Var;
        synchronized (c()) {
            i1 i1Var = f279987a;
            g0Var = (j0) i1Var.c().get(Long.valueOf(j16));
            if (g0Var == null) {
                g0Var = new g0(j16);
                i1Var.a(g0Var);
            }
        }
        return g0Var;
    }

    public final oh5.f0 e(long j16, boolean z16) {
        oh5.f0 f0Var;
        synchronized (c()) {
            i1 i1Var = f279987a;
            j0 j0Var = (j0) i1Var.c().get(Long.valueOf(j16));
            if (j0Var != null && (j0Var instanceof f0)) {
                oh5.l lVarD = j0Var.d();
                com.tencent.wechat.aff.affroam.q0 q0Var = (com.tencent.wechat.aff.affroam.q0) lVarD.f319907d;
                i0 i0Var = (i0) lVarD.f319908e;
                if (q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED || q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED || ((z16 && q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR) || (z16 && q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PAUSED))) {
                    m2.j("TaskManager", "remove invalid task, packageId = " + j16 + ", state = " + q0Var + ", error = " + i0Var, null);
                    i1Var.f(j16);
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        return f0Var;
    }

    public final void f(long j16) {
        m2.j("TaskManager", "removeTask pkgId=" + j16, null);
        g0 g0Var = new g0(j16);
        synchronized (c()) {
            i1 i1Var = f279987a;
            j0 j0Var = (j0) i1Var.c().get(Long.valueOf(j16));
            if ((j0Var instanceof f0) && ((f0) j0Var).b()) {
                m2.e("TaskManager", "Remove running task will cause crash, pkgId=" + j16 + ", task=" + ((f0) j0Var).hashCode() + '.', null);
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            i1Var.c().put(Long.valueOf(j16), g0Var);
        }
        ((rd5.t0) rd5.t0.f344539d).g(new g1(g0Var));
    }

    public final d1 g(com.tencent.wechat.aff.affroam.g pkgInfo) {
        boolean z16;
        d1 d1Var;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        boolean z17 = true;
        com.tencent.wechat.aff.affroam.r0 r0Var = (pkgInfo.f202446m & 1) != 0 ? com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP : com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_BACKUP;
        long j16 = pkgInfo.f202440d;
        m2.j("TaskManager", "Start to backup for package(%s), type(%s)", Long.valueOf(j16), r0Var);
        synchronized (c()) {
            HashMap mapC = f279987a.c();
            if (mapC.isEmpty()) {
                z16 = false;
            } else {
                for (Map.Entry entry : mapC.entrySet()) {
                    if ((entry.getValue() instanceof c1) && ((j0) entry.getValue()).b()) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                m2.e("TaskManager", "Fail to launch a backup task. A restore task is running on current device.", null);
                d1Var = d1.f279932f;
            } else {
                i1 i1Var = f279987a;
                j0 j0Var = (j0) i1Var.c().get(Long.valueOf(j16));
                if (j0Var == null || !j0Var.b()) {
                    z17 = false;
                }
                if (z17) {
                    m2.e("TaskManager", "A running task(" + j0Var.hashCode() + ") is existed for pkgId=" + j16 + '.', null);
                    d1Var = d1.f279931e;
                } else if (j0Var instanceof v0) {
                    m2.j("TaskManager", "Launch backup task from cache", null);
                    ((v0) j0Var).start();
                    d1Var = d1.f279930d;
                } else {
                    v0 v0Var = new v0(pkgInfo, r0Var);
                    m2.j("TaskManager", "create new backup task. task=" + v0Var.hashCode(), null);
                    i1Var.c().put(Long.valueOf(v0Var.f279950i), v0Var);
                    v0Var.start();
                    d1Var = d1.f279930d;
                }
            }
        }
        return d1Var;
    }

    public final d1 h(com.tencent.wechat.aff.affroam.g pkgInfo, List convList) {
        Map.Entry entry;
        d1 d1Var;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(convList, "convList");
        m2.j("TaskManager", "startRestore, pkgId=" + pkgInfo.f202440d + ", convList.size = " + convList.size(), null);
        vg1.g gVar = vg1.g.f381517a;
        synchronized (vg1.g.f381527k) {
            vg1.g.f381526j = null;
        }
        synchronized (c()) {
            HashMap mapC = f279987a.c();
            kotlin.jvm.internal.o.g(mapC, "<this>");
            Iterator it = mapC.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    entry = null;
                    break;
                }
                entry = (Map.Entry) it.next();
                kotlin.jvm.internal.o.g(entry, "<name for destructuring parameter 0>");
                if (Boolean.valueOf(((j0) entry.getValue()).b()).booleanValue()) {
                    break;
                }
            }
            if (entry != null) {
                j0 j0Var = (j0) entry.getValue();
                m2.e("TaskManager", "Fail to launch a restore task. A task is running on current device, pkgId=" + j0Var.a() + '.', null);
                return j0Var instanceof c1 ? d1.f279932f : d1.f279933g;
            }
            if (convList.isEmpty()) {
                i1 i1Var = f279987a;
                j0 j0Var2 = (j0) i1Var.c().get(Long.valueOf(pkgInfo.f202440d));
                if (j0Var2 != null && (j0Var2 instanceof c1)) {
                    m2.j("TaskManager", "Launch restore task from cache", null);
                    j0Var2.start();
                    d1Var = d1.f279930d;
                    return d1Var;
                }
                c1 c1Var = new c1(pkgInfo, null, 2, null);
                m2.j("TaskManager", "create new restore task. task=" + c1Var.hashCode(), null);
                i1Var.c().put(Long.valueOf(c1Var.f279950i), c1Var);
                c1Var.start();
            } else {
                c1 c1Var2 = new c1(pkgInfo, convList);
                m2.j("TaskManager", "create new restore task with specific convs. task=" + c1Var2.hashCode(), null);
                f279987a.c().put(Long.valueOf(c1Var2.f279950i), c1Var2);
                c1Var2.start();
            }
            d1Var = d1.f279930d;
            return d1Var;
        }
    }

    public final oh5.f0 i(long j16) {
        oh5.f0 f0Var;
        synchronized (c()) {
            f0Var = null;
            m2.j("TaskManager", "stopRoamTask, packageId = " + j16, null);
            j0 j0Var = (j0) f279987a.c().get(Long.valueOf(j16));
            if (j0Var != null) {
                j0Var.stop();
                f0Var = oh5.f0.f319900a;
            }
        }
        return f0Var;
    }
}
