package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import android.os.Process;
import c70.o3;
import c70.p3;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;
import fl0.z6;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class b extends c70.e {

    /* renamed from: c */
    public final x1 f63448c;

    /* renamed from: d */
    public final c70.d f63449d;

    /* renamed from: e */
    public final String f63450e;

    /* renamed from: f */
    public o3 f63451f;

    /* renamed from: g */
    public int f63452g;

    /* renamed from: h */
    public Runnable f63453h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(x1 scheduler, c70.d callback) {
        super(callback);
        kotlin.jvm.internal.o.g(scheduler, "scheduler");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f63448c = scheduler;
        this.f63449d = callback;
        callback.attach(this);
        this.f63450e = callback.getName();
    }

    public static final void c(b bVar, int i16, int i17) {
        throw new IllegalStateException((bVar.f63450e + '(' + c.b(i16) + ") handleSignal " + c.a(i17) + " error: signal=" + c.a(i17) + ", currTaskStatus=" + c.b(i16)).toString());
    }

    public static final void f(b bVar, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", bVar.f63450e + " onLowEnergy fail: transfer to " + c.b(i17), null);
        if (i16 == i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", bVar.f63450e + " onLowEnergy fail: transfer skip, already in " + c.b(i17), null);
            return;
        }
        if (i17 == 1) {
            bVar.k();
        } else if (i17 == 2) {
            bVar.i();
        } else {
            throw new IllegalStateException(("Unknown fallback status: " + i17).toString());
        }
    }

    public static final void g(b bVar, int i16) {
        Annotation annotation = bVar.f63449d.getClass().getAnnotation(AdpfAnno$Callbacks$RunThreadsWithLowEnergy.class);
        kotlin.jvm.internal.o.d(annotation);
        if (((AdpfAnno$Callbacks$RunThreadsWithLowEnergy) annotation).suspendWhenFailed()) {
            f(bVar, i16, 1);
        } else {
            f(bVar, i16, 2);
        }
    }

    public static final void h(b bVar, int i16) {
        synchronized (bVar.f19834a) {
            bVar.f19835b = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", bVar.f63450e + " onLowEnergy done: curr=" + c.b(bVar.a()), null);
        bVar.d(bVar.a());
    }

    @Override // c70.e
    public boolean b(List tidList) {
        boolean z16;
        kotlin.jvm.internal.o.g(tidList, "tidList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " runWithLowEnergy: tidList=" + tidList + ", curr=" + c.b(a()), null);
        if (tidList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " runWithLowEnergy fail: empty tidList", null);
            return false;
        }
        if (a() != 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " runWithLowEnergy fail: status not meet", null);
            return false;
        }
        o3 o3VarMa = ((z6) ((p3) bv4.n0.c(p3.class))).ma(tidList);
        synchronized (o3VarMa) {
            z16 = !o3VarMa.b().isEmpty();
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " runWithLowEnergy fail: schedLowEnergyAffinity failed", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " runWithLowEnergy success", null);
        synchronized (this) {
            o3 o3Var = this.f63451f;
            if (o3Var == null) {
                this.f63451f = o3VarMa;
            } else {
                o3Var.a(o3VarMa);
            }
        }
        return true;
    }

    public final void d(int i16) {
        if (i16 == 3) {
            zn.a.a(10002, "ThreadProfiler", null, null, "AdpfInspect", "post", this.f63450e + '(' + this.f63448c.e() + ')', c.b(i16));
        }
        synchronized (this) {
            synchronized (this) {
                if (this.f63453h != null) {
                    Handler handlerA = a2.a();
                    Runnable runnable = this.f63453h;
                    kotlin.jvm.internal.o.d(runnable);
                    handlerA.removeCallbacks(runnable);
                    this.f63453h = null;
                }
            }
        }
        this.f63453h = new a(this, i16);
        Handler handlerA2 = a2.a();
        Runnable runnable2 = this.f63453h;
        kotlin.jvm.internal.o.d(runnable2);
        handlerA2.postDelayed(runnable2, 3600000L);
    }

    public final void e() {
        boolean z16;
        boolean z17;
        List listRunThreadWithLowEnergy;
        boolean z18;
        int iA = a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy: " + c.b(iA) + ">>" + c.b(3), null);
        Object obj = this.f63449d;
        if (!obj.getClass().isAnnotationPresent(AdpfAnno$Callbacks$OnLowEnergy.class)) {
            z16 = false;
        } else {
            if (!(obj instanceof c70.a)) {
                throw new IllegalStateException(("AdpfCallback annotated with 'OnLowEnergy' should implements " + c70.a.class).toString());
            }
            ((c70.a) obj).onLowEnergy();
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy: dispatchLowEnergyMode", null);
            h(this, 3);
            return;
        }
        c70.d dVar = this.f63449d;
        if (!dVar.getClass().isAnnotationPresent(AdpfAnno$Callbacks$RunThreadsWithLowEnergy.class)) {
            z17 = false;
        } else {
            if (!(dVar instanceof c70.c)) {
                throw new IllegalStateException(("AdpfCallback annotated with 'RunThreadsWithLowEnergy' should implements " + c70.c.class).toString());
            }
            z17 = true;
        }
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy fail: unsupported", null);
            f(this, iA, 1);
            return;
        }
        Object obj2 = this.f63449d;
        if (obj2.getClass().isAnnotationPresent(AdpfAnno$Callbacks$RunThreadsWithLowEnergy.class) && (obj2 instanceof c70.c)) {
            listRunThreadWithLowEnergy = ((c70.c) obj2).runThreadWithLowEnergy();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listRunThreadWithLowEnergy) {
                if (((Number) obj3).intValue() <= 0) {
                    arrayList.add(obj3);
                }
            }
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                throw new IllegalStateException(("Illegal thread tid: " + arrayList).toString());
            }
            if (listRunThreadWithLowEnergy.contains(Integer.valueOf(Process.myTid()))) {
                throw new IllegalStateException("Can NOT run low-energy mode in the ADPF lifecycle thread, run with your worker thread instead!".toString());
            }
        } else {
            listRunThreadWithLowEnergy = ph5.p0.f327427d;
        }
        if (listRunThreadWithLowEnergy.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy fail: empty tidList", null);
            g(this, iA);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy: runThreadsWithLowEnergyMode, tidList=" + listRunThreadWithLowEnergy, null);
        o3 o3VarMa = ((z6) ((p3) bv4.n0.c(p3.class))).ma(listRunThreadWithLowEnergy);
        synchronized (o3VarMa) {
            z18 = !o3VarMa.b().isEmpty();
        }
        if (!z18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onLowEnergy fail: schedLowEnergyAffinity failed", null);
            g(this, iA);
            return;
        }
        synchronized (this) {
            o3 o3Var = this.f63451f;
            if (o3Var == null) {
                this.f63451f = o3VarMa;
            } else {
                o3Var.a(o3VarMa);
            }
        }
        h(this, 3);
    }

    public final void i() {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onResume: " + c.b(a()) + ">>" + c.b(2), null);
        synchronized (this) {
            if (this.f63451f != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onResume: restore LOW_ENERGY", null);
                o3 o3Var = this.f63451f;
                kotlin.jvm.internal.o.d(o3Var);
                synchronized (o3Var) {
                    synchronized (o3Var) {
                        z16 = !o3Var.b().isEmpty();
                    }
                    this.f63451f = null;
                }
                if (z16) {
                    ((z6) ((p3) bv4.n0.c(p3.class))).ga(o3Var.b());
                }
                this.f63451f = null;
            }
        }
        synchronized (this.f19834a) {
            this.f19835b = 2;
        }
        this.f63449d.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onResume done: curr=" + c.b(a()), null);
        d(a());
    }

    public final void j(x0 adpfSignal) {
        kotlin.jvm.internal.o.g(adpfSignal, "adpfSignal");
        int i16 = this.f63452g;
        StringBuilder sb6 = new StringBuilder();
        String str = this.f63450e;
        sb6.append(str);
        sb6.append(" onSignal: ");
        sb6.append(c.a(i16));
        sb6.append(" >> ");
        int i17 = adpfSignal.f63559a;
        sb6.append(c.a(i17));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", sb6.toString(), null);
        int iA = a();
        if (i17 != 1) {
            if (i17 != 2) {
                if (i17 != 3) {
                    c(this, iA, i17);
                    throw null;
                }
                if (iA == 0 || iA == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", str + '(' + c.b(iA) + ") handleSignal " + c.a(i17) + ": resume from " + c.b(iA) + " first", null);
                    i();
                    int iA2 = a();
                    if (iA2 == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", "then continue low-energy", null);
                        e();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", "resume failed: " + c.b(iA) + ">>" + c.b(iA2) + ", skip", null);
                    }
                } else if (iA == 2) {
                    e();
                } else {
                    if (iA != 3) {
                        c(this, iA, i17);
                        throw null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", str + '(' + c.b(iA) + ") handleSignal " + c.a(i17) + " skip: REENTRANT", null);
                }
            } else if (iA == 0 || iA == 1) {
                i();
            } else if (iA == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", str + '(' + c.b(iA) + ") handleSignal " + c.a(i17) + " skip: REENTRANT", null);
            } else {
                if (iA != 3) {
                    c(this, iA, i17);
                    throw null;
                }
                i();
            }
        } else if (iA == 0) {
            k();
        } else if (iA == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", str + '(' + c.b(iA) + ") handleSignal " + c.a(i17) + " skip: REENTRANT", null);
        } else {
            if (iA != 2 && iA != 3) {
                c(this, iA, i17);
                throw null;
            }
            k();
        }
        this.f63452g = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", str + " onSignalHandled: " + c.a(i16) + ">>" + c.a(i17) + ", curr=" + c.a(this.f63452g), null);
    }

    public final void k() {
        int iA = a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onSuspend: " + c.b(iA) + ">>" + c.b(1), null);
        ((s0) ((c70.f) bv4.n0.c(c70.f.class))).getClass();
        IAdpfState.Companion.getClass();
        ((h2) ((c70.g) ((oh5.n) k2.f63496c).getValue())).getClass();
        if (k2.f63494a.e(IAdpfState.STATE_COMPOSITE_EMERGENCY).active()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onSuspend: suspended by emergency states", null);
            String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
            if (com.tencent.matrix.lifecycle.owners.f0.f34152u && nl.o.j(false, 1, null)) {
                zn.a.a(10002, "ThreadProfiler", null, null, "AdpfInspect", "emergency", this.f63450e + '(' + this.f63448c.e() + ')', c.b(iA) + ">>" + c.b(1));
            }
        }
        synchronized (this.f19834a) {
            this.f19835b = 1;
        }
        this.f63449d.onSuspend();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfContinuation", this.f63450e + " onSuspend done: curr=" + c.b(a()), null);
        synchronized (this) {
            if (this.f63453h != null) {
                Handler handlerA = a2.a();
                Runnable runnable = this.f63453h;
                kotlin.jvm.internal.o.d(runnable);
                handlerA.removeCallbacks(runnable);
                this.f63453h = null;
            }
        }
    }
}
