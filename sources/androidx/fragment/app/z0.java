package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f7201a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final FragmentManager f7202b;

    public z0(FragmentManager fragmentManager) {
        this.f7202b = fragmentManager;
    }

    public void a(Fragment fragment, Bundle bundle, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().a(fragment, bundle, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void b(Fragment fragment, boolean z16) {
        FragmentManager fragmentManager = this.f7202b;
        Context context = fragmentManager.getHost().f7169e;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().b(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void c(Fragment fragment, Bundle bundle, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().c(fragment, bundle, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void d(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().d(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void e(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().e(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void f(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().f(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void g(Fragment fragment, boolean z16) {
        FragmentManager fragmentManager = this.f7202b;
        Context context = fragmentManager.getHost().f7169e;
        Fragment parent = fragmentManager.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().g(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void h(Fragment fragment, Bundle bundle, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().h(fragment, bundle, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void i(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().i(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void j(Fragment fragment, Bundle bundle, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().j(fragment, bundle, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void k(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().k(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void l(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().l(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void m(Fragment fragment, View view, Bundle bundle, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().m(fragment, view, bundle, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }

    public void n(Fragment fragment, boolean z16) {
        Fragment parent = this.f7202b.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().n(fragment, true);
        }
        Iterator it = this.f7201a.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            if (!z16 || y0Var.f7189a) {
                y0Var.getClass();
                throw null;
            }
        }
    }
}
