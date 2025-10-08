package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import android.os.Looper;
import c70.f3;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class x1 {

    /* renamed from: f, reason: collision with root package name */
    public static final g1 f63562f = new g1(null);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f63563g = oh5.h.a(f1.f63472d);

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f63564h = oh5.h.a(e1.f63469d);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f63565i = oh5.h.a(d1.f63466d);

    /* renamed from: d, reason: collision with root package name */
    public final String f63566d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f63567e;

    public x1(String policyName, List bindingUiList) {
        kotlin.jvm.internal.o.g(policyName, "policyName");
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63566d = policyName;
        this.f63567e = oh5.h.a(w1.f63557d);
        oh5.h.a(new u1(this));
    }

    public final boolean a() {
        boolean zContains;
        for (String activityName : d()) {
            ((zj.n) ((f3) bv4.n0.c(f3.class))).getClass();
            kotlin.jvm.internal.o.g(activityName, "activityName");
            zj.l lVar = zj.n.f445165d;
            synchronized (zj.l.a(lVar)) {
                zContains = zj.l.a(lVar).contains(activityName);
            }
            if (zContains) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "checkIfUiBounded: true, by bindingUI: ".concat(activityName), null);
                return true;
            }
        }
        return false;
    }

    public final boolean b(c70.d callback) {
        Object next;
        kotlin.jvm.internal.o.g(callback, "callback");
        synchronized (f()) {
            Iterator it = f().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((b) ((c70.e) next)).f63449d, callback)) {
                    break;
                }
            }
            return ((c70.e) next) != null;
        }
    }

    public abstract x0 c(String str);

    public abstract List d();

    public String e() {
        return this.f63566d;
    }

    public final List f() {
        return (List) ((oh5.n) this.f63567e).getValue();
    }

    public final void g(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        x0 x0VarC = c(source);
        synchronized (f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", e() + " dispatchSignal: " + x0VarC + ", list=" + f().size(), null);
            if (f().isEmpty()) {
                return;
            }
            r1 r1Var = new r1(this, x0VarC);
            Looper looperMyLooper = Looper.myLooper();
            oh5.g gVar = a2.f63446a;
            if (kotlin.jvm.internal.o.b(looperMyLooper, ((Handler) ((oh5.n) gVar).getValue()).getLooper())) {
                r1Var.invoke();
            } else {
                ((Handler) ((oh5.n) gVar).getValue()).post(new v1(r1Var));
            }
        }
    }

    public abstract void h();

    public final boolean i(c70.d callback) {
        Object next;
        kotlin.jvm.internal.o.g(callback, "callback");
        synchronized (f()) {
            Iterator it = f().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((b) ((c70.e) next)).f63449d, callback)) {
                    break;
                }
            }
            c70.e eVar = (c70.e) next;
            if (eVar == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", e() + " remove: " + callback.getName(), null);
            f().remove(eVar);
            return true;
        }
    }

    public final int j() {
        int size;
        synchronized (f()) {
            size = f().size();
        }
        return size;
    }

    public abstract void k();
}
