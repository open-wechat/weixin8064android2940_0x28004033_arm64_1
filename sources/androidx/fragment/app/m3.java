package androidx.fragment.app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes12.dex */
public abstract class m3 {

    /* renamed from: a, reason: collision with root package name */
    public l3 f7075a;

    /* renamed from: b, reason: collision with root package name */
    public k3 f7076b;

    /* renamed from: c, reason: collision with root package name */
    public final Fragment f7077c;

    /* renamed from: d, reason: collision with root package name */
    public final List f7078d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f7079e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public boolean f7080f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7081g = false;

    public m3(l3 l3Var, k3 k3Var, Fragment fragment, c4.h hVar) {
        this.f7075a = l3Var;
        this.f7076b = k3Var;
        this.f7077c = fragment;
        hVar.b(new j3(this));
    }

    public final void a() {
        if (this.f7080f) {
            return;
        }
        this.f7080f = true;
        HashSet hashSet = this.f7079e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        Iterator it = new ArrayList(hashSet).iterator();
        while (it.hasNext()) {
            ((c4.h) it.next()).a();
        }
    }

    public abstract void b();

    public final void c(l3 l3Var, k3 k3Var) {
        int iOrdinal = k3Var.ordinal();
        Fragment fragment = this.f7077c;
        l3 l3Var2 = l3.REMOVED;
        if (iOrdinal == 0) {
            if (this.f7075a != l3Var2) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.f7075a);
                    Objects.toString(l3Var);
                }
                this.f7075a = l3Var;
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (this.f7075a == l3Var2) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.f7076b);
                }
                this.f7075a = l3.VISIBLE;
                this.f7076b = k3.ADDING;
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragment);
            Objects.toString(this.f7075a);
            Objects.toString(this.f7076b);
        }
        this.f7075a = l3Var2;
        this.f7076b = k3.REMOVING;
    }

    public abstract void d();

    public String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f7075a + "} {mLifecycleImpact = " + this.f7076b + "} {mFragment = " + this.f7077c + "}";
    }
}
