package rg;

import android.view.ViewTreeObserverCopyOnWriteArrayVisitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class a4 implements ViewTreeObserverCopyOnWriteArrayVisitor {

    /* renamed from: a */
    public final String f345230a;

    /* renamed from: b */
    public final Class f345231b;

    /* renamed from: c */
    public final List f345232c;

    /* renamed from: d */
    public final boolean f345233d;

    /* renamed from: e */
    public boolean f345234e;

    /* renamed from: f */
    public final oh5.g f345235f;

    public a4(String name, Class proxyClass, List listenerList) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(proxyClass, "proxyClass");
        kotlin.jvm.internal.o.g(listenerList, "listenerList");
        this.f345230a = name;
        this.f345231b = proxyClass;
        this.f345232c = listenerList;
        this.f345233d = k4.f345325a.d(name);
        this.f345235f = oh5.h.b(oh5.i.f319903d, z3.f345447d);
    }

    @Override // android.view.ViewTreeObserverCopyOnWriteArrayVisitor
    public Object add(Object obj) {
        boolean z16 = this.f345233d;
        w3 w3Var = y3.f345435d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "addListener: " + w3Var.a(obj), null);
        }
        return w3Var.b(this.f345230a, obj, this.f345231b, obj != null ? obj.getClass().getName() : null);
    }

    @Override // android.view.ViewTreeObserverCopyOnWriteArrayVisitor
    public void clear() {
        this.f345234e = true;
        if (this.f345233d) {
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "clear", null);
        }
    }

    @Override // android.view.ViewTreeObserverCopyOnWriteArrayVisitor
    public void end() {
        boolean z16 = this.f345233d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "end", null);
        }
        boolean z17 = this.f345234e;
        oh5.g gVar = this.f345235f;
        List list = this.f345232c;
        if (z17) {
            list.clear();
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "end, clear", null);
            }
        } else {
            Iterator it = ((ArrayList) gVar.getValue()).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                list.remove(next);
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "end, remove: " + y3.f345435d.a(next), null);
                }
            }
        }
        this.f345234e = false;
        ((ArrayList) gVar.getValue()).clear();
    }

    @Override // android.view.ViewTreeObserverCopyOnWriteArrayVisitor
    public void remove(Object obj) {
        ((ArrayList) this.f345235f.getValue()).add(obj);
        if (this.f345233d) {
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "removeListener: " + y3.f345435d.a(obj), null);
        }
    }

    @Override // android.view.ViewTreeObserverCopyOnWriteArrayVisitor
    public int size() {
        return -1;
    }
}
