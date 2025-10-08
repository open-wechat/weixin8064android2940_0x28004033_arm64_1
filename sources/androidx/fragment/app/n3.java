package androidx.fragment.app;

import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class n3 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f7095a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7096b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7097c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f7098d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7099e = false;

    public n3(ViewGroup viewGroup) {
        this.f7095a = viewGroup;
    }

    public static n3 f(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return g(viewGroup, fragmentManager.getSpecialEffectsControllerFactory());
    }

    public static n3 g(ViewGroup viewGroup, o3 o3Var) {
        Object tag = viewGroup.getTag(R.id.nem);
        if (tag instanceof n3) {
            return (n3) tag;
        }
        ((f1) o3Var).getClass();
        p pVar = new p(viewGroup);
        viewGroup.setTag(R.id.nem, pVar);
        return pVar;
    }

    public final void a(l3 l3Var, k3 k3Var, d2 d2Var) {
        synchronized (this.f7096b) {
            c4.h hVar = new c4.h();
            m3 m3VarD = d(d2Var.f6980c);
            if (m3VarD != null) {
                m3VarD.c(l3Var, k3Var);
                return;
            }
            i3 i3Var = new i3(l3Var, k3Var, d2Var, hVar);
            this.f7096b.add(i3Var);
            ((ArrayList) i3Var.f7078d).add(new g3(this, i3Var));
            ((ArrayList) i3Var.f7078d).add(new h3(this, i3Var));
        }
    }

    public abstract void b(List list, boolean z16);

    public void c() {
        if (this.f7099e) {
            return;
        }
        ViewGroup viewGroup = this.f7095a;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(viewGroup)) {
            e();
            this.f7098d = false;
            return;
        }
        synchronized (this.f7096b) {
            if (!this.f7096b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f7097c);
                this.f7097c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m3 m3Var = (m3) it.next();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(m3Var);
                    }
                    m3Var.a();
                    if (!m3Var.f7081g) {
                        this.f7097c.add(m3Var);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.f7096b);
                this.f7096b.clear();
                this.f7097c.addAll(arrayList2);
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    ((m3) it5.next()).d();
                }
                b(arrayList2, this.f7098d);
                this.f7098d = false;
            }
        }
    }

    public final m3 d(Fragment fragment) {
        Iterator it = this.f7096b.iterator();
        while (it.hasNext()) {
            m3 m3Var = (m3) it.next();
            if (m3Var.f7077c.equals(fragment) && !m3Var.f7080f) {
                return m3Var;
            }
        }
        return null;
    }

    public void e() {
        ViewGroup viewGroup = this.f7095a;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean zB = g4.a1.b(viewGroup);
        synchronized (this.f7096b) {
            i();
            Iterator it = this.f7096b.iterator();
            while (it.hasNext()) {
                ((m3) it.next()).d();
            }
            Iterator it5 = new ArrayList(this.f7097c).iterator();
            while (it5.hasNext()) {
                m3 m3Var = (m3) it5.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!zB) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("Container ");
                        sb6.append(this.f7095a);
                        sb6.append(" is not attached to window. ");
                    }
                    Objects.toString(m3Var);
                }
                m3Var.a();
            }
            Iterator it6 = new ArrayList(this.f7096b).iterator();
            while (it6.hasNext()) {
                m3 m3Var2 = (m3) it6.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!zB) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("Container ");
                        sb7.append(this.f7095a);
                        sb7.append(" is not attached to window. ");
                    }
                    Objects.toString(m3Var2);
                }
                m3Var2.a();
            }
        }
    }

    public void h() {
        synchronized (this.f7096b) {
            i();
            this.f7099e = false;
            int size = this.f7096b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                m3 m3Var = (m3) this.f7096b.get(size);
                l3 l3VarC = l3.c(m3Var.f7077c.mView);
                l3 l3Var = m3Var.f7075a;
                l3 l3Var2 = l3.VISIBLE;
                if (l3Var == l3Var2 && l3VarC != l3Var2) {
                    this.f7099e = m3Var.f7077c.isPostponed();
                    break;
                }
                size--;
            }
        }
    }

    public final void i() {
        Iterator it = this.f7096b.iterator();
        while (it.hasNext()) {
            m3 m3Var = (m3) it.next();
            if (m3Var.f7076b == k3.ADDING) {
                m3Var.c(l3.b(m3Var.f7077c.requireView().getVisibility()), k3.NONE);
            }
        }
    }
}
