package ug0;

import androidx.lifecycle.l0;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph5.p0;

/* loaded from: classes9.dex */
public class s extends androidx.lifecycle.o {

    /* renamed from: b, reason: collision with root package name */
    public final y f372771b;

    /* renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.n f372772c;

    /* renamed from: d, reason: collision with root package name */
    public ConcurrentHashMap f372773d;

    public s(y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f372771b = owner;
        this.f372772c = androidx.lifecycle.n.INITIALIZED;
        this.f372773d = new ConcurrentHashMap();
    }

    @Override // androidx.lifecycle.o
    public void a(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        if (concurrentHashMap != null) {
        }
    }

    @Override // androidx.lifecycle.o
    public androidx.lifecycle.n b() {
        return this.f372772c;
    }

    @Override // androidx.lifecycle.o
    public void c(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        if (concurrentHashMap != null) {
        }
    }

    public final void d() {
        List<x> arrayList;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToCreateState start", null);
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        if (concurrentHashMap != null) {
            arrayList = new ArrayList(concurrentHashMap.size());
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((x) ((Map.Entry) it.next()).getValue());
            }
        } else {
            arrayList = p0.f327427d;
        }
        for (x xVar : arrayList) {
            if (xVar instanceof v) {
                ((v) xVar).onStateChanged(this.f372771b, androidx.lifecycle.m.ON_CREATE);
            } else {
                Method[] methods = xVar.getClass().getMethods();
                kotlin.jvm.internal.o.f(methods, "getMethods(...)");
                for (Method method : methods) {
                    l0 l0Var = (l0) method.getAnnotation(l0.class);
                    if (l0Var != null && l0Var.value() == androidx.lifecycle.m.ON_CREATE) {
                        method.invoke(xVar, new Object[0]);
                    }
                }
            }
        }
        this.f372772c = androidx.lifecycle.n.CREATED;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToCreateState end", null);
    }

    public final void e() {
        List<x> arrayList;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToDestroyState start", null);
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        if (concurrentHashMap != null) {
            arrayList = new ArrayList(concurrentHashMap.size());
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((x) ((Map.Entry) it.next()).getValue());
            }
        } else {
            arrayList = p0.f327427d;
        }
        for (x xVar : arrayList) {
            if (xVar instanceof v) {
                ((v) xVar).onStateChanged(this.f372771b, androidx.lifecycle.m.ON_DESTROY);
            } else {
                Method[] methods = xVar.getClass().getMethods();
                kotlin.jvm.internal.o.f(methods, "getMethods(...)");
                for (Method method : methods) {
                    l0 l0Var = (l0) method.getAnnotation(l0.class);
                    if (l0Var != null && l0Var.value() == androidx.lifecycle.m.ON_DESTROY) {
                        method.invoke(xVar, new Object[0]);
                    }
                }
            }
        }
        this.f372773d = null;
        this.f372772c = androidx.lifecycle.n.DESTROYED;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToDestroyState end", null);
    }
}
