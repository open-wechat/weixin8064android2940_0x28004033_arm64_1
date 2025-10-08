package et4;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph5.p0;

/* loaded from: classes9.dex */
public class a extends o {

    /* renamed from: b */
    public final y f223940b;

    /* renamed from: c */
    public n f223941c;

    /* renamed from: d */
    public ConcurrentHashMap f223942d;

    public a(y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f223940b = owner;
        this.f223941c = n.INITIALIZED;
        this.f223942d = new ConcurrentHashMap();
    }

    @Override // androidx.lifecycle.o
    public void a(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        ConcurrentHashMap concurrentHashMap = this.f223942d;
        if (concurrentHashMap != null) {
        }
    }

    @Override // androidx.lifecycle.o
    public n b() {
        return this.f223941c;
    }

    @Override // androidx.lifecycle.o
    public void c(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        ConcurrentHashMap concurrentHashMap = this.f223942d;
        if (concurrentHashMap != null) {
        }
    }

    public final void d() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        List<x> arrayList;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToCreateState start", null);
        ConcurrentHashMap concurrentHashMap = this.f223942d;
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
                ((v) xVar).onStateChanged(this.f223940b, m.ON_CREATE);
            } else {
                Method[] methods = xVar.getClass().getMethods();
                kotlin.jvm.internal.o.f(methods, "getMethods(...)");
                for (Method method : methods) {
                    l0 l0Var = (l0) method.getAnnotation(l0.class);
                    if (l0Var != null && l0Var.value() == m.ON_CREATE) {
                        method.invoke(xVar, new Object[0]);
                    }
                }
            }
        }
        this.f223941c = n.CREATED;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToCreateState end", null);
    }

    public final void e() {
        List<x> arrayList;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToDestroyState start", null);
        ConcurrentHashMap concurrentHashMap = this.f223942d;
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
            try {
                if (xVar instanceof v) {
                    ((v) xVar).onStateChanged(this.f223940b, m.ON_DESTROY);
                } else {
                    Method[] methods = xVar.getClass().getMethods();
                    kotlin.jvm.internal.o.f(methods, "getMethods(...)");
                    for (Method method : methods) {
                        l0 l0Var = (l0) method.getAnnotation(l0.class);
                        if (l0Var != null && l0Var.value() == m.ON_DESTROY) {
                            method.invoke(xVar, new Object[0]);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        this.f223942d = null;
        this.f223941c = n.DESTROYED;
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", "moveToDestroyState end", null);
    }
}
