package com.tencent.mm.plugin.appbrand.ui.recents;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.j2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class a2 extends androidx.recyclerview.widget.z {
    public final ArrayList A;
    public final ArrayList B;
    public final ArrayList C;
    public final ArrayList D;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList I;

    /* renamed from: J */
    public final ArrayList f84798J;
    public final ArrayList K;
    public boolean L;

    /* renamed from: t */
    public boolean f84799t = false;

    /* renamed from: u */
    public boolean f84800u = true;

    /* renamed from: v */
    public final h2 f84801v = new q1(this);

    /* renamed from: w */
    public final Set f84802w = new HashSet();

    /* renamed from: x */
    public final ArrayList f84803x;

    /* renamed from: y */
    public final ArrayList f84804y;

    /* renamed from: z */
    public final ArrayList f84805z;

    public a2() {
        new AccelerateDecelerateInterpolator();
        this.f84803x = new ArrayList();
        this.f84804y = new ArrayList();
        this.f84805z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.f84798J = new ArrayList();
        this.K = new ArrayList();
        this.L = false;
    }

    private void H(h3 h3Var) {
        h3Var.itemView.animate().setInterpolator(new ValueAnimator().getInterpolator());
        j(h3Var);
        View view = h3Var.itemView;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        view.setTranslationY(0.0f);
        g4.o1.m(h3Var.itemView, 1.0f);
    }

    @Override // androidx.recyclerview.widget.l3
    public void A(h3 h3Var) {
        if (this.H.contains(h3Var)) {
            RecentsRecyclerView recentsRecyclerView = (RecentsRecyclerView) h3Var.itemView.getParent();
            View view = h3Var.itemView;
            recentsRecyclerView.getClass();
            if (view.getParent() != recentsRecyclerView) {
                return;
            }
            view.setZ(1.0f);
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public void C(h3 h3Var) {
        if (this.G.contains(h3Var)) {
            return;
        }
        this.L = true;
    }

    public void I(h2 h2Var) {
        if (h2Var != null) {
            synchronized (this.f84802w) {
                ((HashSet) this.f84802w).add(h2Var);
            }
        }
    }

    public void J(h2 h2Var) {
        if (h2Var != null) {
            synchronized (this.f84802w) {
                ((HashSet) this.f84802w).remove(h2Var);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean a(h3 h3Var, j2 j2Var, j2 j2Var2) {
        int i16;
        int i17;
        if (!this.f84800u) {
            H(h3Var);
            h(h3Var);
            return false;
        }
        if (j2Var != null && ((i16 = j2Var.f7793a) != (i17 = j2Var2.f7793a) || j2Var.f7794b != j2Var2.f7794b)) {
            return super.v(h3Var, i16, j2Var.f7794b, i17, j2Var2.f7794b);
        }
        if (this.f84799t && (h3Var.itemView.getParent() instanceof RecyclerView) && (h3Var instanceof c1)) {
            RecyclerView recyclerView = (RecyclerView) h3Var.itemView.getParent();
            if (recyclerView.getHeight() > 0) {
                int i18 = j2Var2.f7795c;
                int height = recyclerView.getHeight();
                ArrayList arrayList = this.I;
                if (i18 >= height) {
                    c1 c1Var = (c1) h3Var;
                    View view = c1Var.itemView;
                    float height2 = view.getHeight();
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    view.setTranslationY(height2);
                    arrayList.add(c1Var);
                    return true;
                }
                if (j2Var2.f7794b <= 0) {
                    c1 c1Var2 = (c1) h3Var;
                    View view2 = c1Var2.itemView;
                    float f16 = -view2.getHeight();
                    WeakHashMap weakHashMap2 = g4.o1.f235921a;
                    view2.setTranslationY(f16);
                    arrayList.add(c1Var2);
                    return true;
                }
            }
        }
        H(h3Var);
        h(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean b(h3 h3Var, h3 h3Var2, j2 j2Var, j2 j2Var2) {
        if (this.f84800u) {
            return super.b(h3Var, h3Var2, j2Var, j2Var2);
        }
        h(h3Var);
        h(h3Var2);
        return false;
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean c(h3 h3Var, j2 j2Var, j2 j2Var2) {
        boolean z16 = false;
        if (!this.f84800u) {
            H(h3Var);
            y(h3Var);
            return false;
        }
        if (j2Var instanceof x1) {
            H(h3Var);
            return true;
        }
        if (j2Var instanceof y1) {
            H(h3Var);
            return true;
        }
        if ((j2Var.f7796d & 2048) > 0 && (h3Var instanceof c1) && j2Var2 == null) {
            try {
                z16 = ((c1) h3Var).h().B;
            } catch (Exception unused) {
            }
            if (!z16) {
                H(h3Var);
                this.F.add(new z1((c1) h3Var, j2Var.f7793a, j2Var.f7794b, null));
                return true;
            }
        }
        return super.c(h3Var, j2Var, j2Var2);
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean d(h3 h3Var, j2 j2Var, j2 j2Var2) {
        if (this.f84800u) {
            return super.d(h3Var, j2Var, j2Var2);
        }
        H(h3Var);
        x(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public boolean g(h3 h3Var, List list) {
        return (h3Var instanceof c1) || super.g(h3Var, list);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public void j(h3 h3Var) {
        if ((h3Var instanceof c1) && this.I.remove(h3Var)) {
            View view = h3Var.itemView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            view.setTranslationY(0.0f);
            h(h3Var);
        }
        super.j(h3Var);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public boolean o() {
        return (this.f84803x.isEmpty() && this.f84804y.isEmpty() && this.f84805z.isEmpty() && this.A.isEmpty() && this.B.isEmpty() && this.C.isEmpty() && this.D.isEmpty() && this.E.isEmpty() && this.F.isEmpty() && this.G.isEmpty() && this.I.isEmpty() && this.f84798J.isEmpty() && this.K.isEmpty() && !super.o()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void q(h3 h3Var) {
        ViewParent parent = h3Var.itemView.getParent();
        if (parent instanceof RecentsRecyclerView) {
            RecentsRecyclerView recentsRecyclerView = (RecentsRecyclerView) parent;
            View view = h3Var.itemView;
            recentsRecyclerView.getClass();
            if (view.getParent() != recentsRecyclerView) {
                return;
            }
            view.setZ(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.k2
    public j2 r(e3 e3Var, h3 h3Var, int i16, List list) {
        if ((i16 & 2) > 0) {
            for (Object obj : list) {
                if (obj instanceof Bundle) {
                    Boolean bool = (Boolean) ((Bundle) obj).get("star");
                    if (bool != null && bool.booleanValue()) {
                        x1 x1Var = new x1(null);
                        x1Var.a(h3Var, i16);
                        return x1Var;
                    }
                    if (bool != null && !bool.booleanValue()) {
                        y1 y1Var = new y1(null);
                        y1Var.a(h3Var, i16);
                        return y1Var;
                    }
                }
            }
        }
        j2 j2Var = new j2();
        j2Var.a(h3Var, 0);
        j2Var.f7796d = i16;
        return j2Var;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public void s() {
        float f16;
        p(this.f84801v);
        ArrayList arrayList = this.f84803x;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
            arrayList.clear();
        }
        ArrayList arrayList2 = this.f84805z;
        if (!arrayList2.isEmpty()) {
            Iterator it5 = arrayList2.iterator();
            if (it5.hasNext()) {
                s.e.a(it5.next());
                throw null;
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.B;
        float f17 = 0.1f;
        float f18 = 1.0f;
        float f19 = 0.0f;
        if (!arrayList3.isEmpty()) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                c1 c1Var = (c1) it6.next();
                this.C.add(c1Var);
                View view = c1Var.f84822m;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                view.setScaleX(f17);
                View view2 = c1Var.f84822m;
                view2.setScaleY(f17);
                g4.o1.m(view2, f19);
                View view3 = c1Var.f84822m;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator", "runPendingAnimations", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator", "runPendingAnimations", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                g4.b2 b2VarA = g4.o1.a(view2);
                b2VarA.c(this.f7812f);
                b2VarA.d(new r1(this, c1Var, b2VarA));
                b2VarA.a(1.0f);
                WeakReference weakReference = b2VarA.f235874a;
                View view4 = (View) weakReference.get();
                if (view4 != null) {
                    view4.animate().scaleX(1.0f);
                }
                View view5 = (View) weakReference.get();
                if (view5 != null) {
                    view5.animate().scaleY(1.0f);
                }
                b2VarA.f();
                f17 = 0.1f;
                f19 = 0.0f;
            }
            arrayList3.clear();
        }
        ArrayList arrayList5 = this.D;
        if (!arrayList5.isEmpty()) {
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                c1 c1Var2 = (c1) it7.next();
                this.E.add(c1Var2);
                View view6 = c1Var2.f84822m;
                WeakHashMap weakHashMap2 = g4.o1.f235921a;
                view6.setScaleX(f18);
                View view7 = c1Var2.f84822m;
                view7.setScaleY(f18);
                g4.o1.m(view7, f18);
                View view8 = c1Var2.f84822m;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator", "runPendingAnimations", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/appbrand/ui/recents/RecentsItemAnimator", "runPendingAnimations", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                g4.b2 b2VarA2 = g4.o1.a(view7);
                b2VarA2.c(this.f7812f);
                b2VarA2.d(new s1(this, c1Var2));
                b2VarA2.a(0.0f);
                WeakReference weakReference2 = b2VarA2.f235874a;
                View view9 = (View) weakReference2.get();
                if (view9 != null) {
                    f16 = 0.1f;
                    view9.animate().scaleX(0.1f);
                } else {
                    f16 = 0.1f;
                }
                View view10 = (View) weakReference2.get();
                if (view10 != null) {
                    view10.animate().scaleY(f16);
                }
                b2VarA2.f();
                f18 = 1.0f;
            }
            arrayList5.clear();
        }
        ArrayList arrayList7 = this.F;
        if (!arrayList7.isEmpty()) {
            Iterator it8 = arrayList7.iterator();
            while (it8.hasNext()) {
                z1 z1Var = (z1) it8.next();
                this.G.add(z1Var.f84949a);
                c1 c1Var3 = z1Var.f84949a;
                View view11 = c1Var3.itemView;
                WeakHashMap weakHashMap3 = g4.o1.f235921a;
                view11.setTranslationY(0.0f);
                g4.o1.m(view11, 1.0f);
                g4.b2 b2VarA3 = g4.o1.a(view11);
                b2VarA3.c(this.f7811e);
                b2VarA3.d(new t1(this, c1Var3));
                b2VarA3.a(0.0f);
                b2VarA3.g(-view11.getHeight());
                b2VarA3.f();
            }
            arrayList7.clear();
        }
        super.s();
        ArrayList arrayList8 = this.I;
        if (arrayList8.isEmpty()) {
            return;
        }
        ArrayList arrayList9 = this.f84798J;
        arrayList9.addAll(arrayList8);
        u1 u1Var = new u1(this);
        arrayList8.clear();
        if (!this.L) {
            u1Var.run();
            return;
        }
        View view12 = ((c1) arrayList9.get(0)).itemView;
        long j16 = this.f7810d;
        WeakHashMap weakHashMap4 = g4.o1.f235921a;
        g4.x0.n(view12, u1Var, j16);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean t(h3 h3Var) {
        H(h3Var);
        h(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean u(h3 h3Var, h3 h3Var2, int i16, int i17, int i18, int i19) {
        g4.o1.a(h3Var.itemView);
        g4.o1.a(h3Var2.itemView);
        h(h3Var);
        h(h3Var2);
        return false;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean v(h3 h3Var, int i16, int i17, int i18, int i19) {
        if (this.f84800u) {
            return super.v(h3Var, i16, i17, i18, i19);
        }
        H(h3Var);
        x(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean w(h3 h3Var) {
        if (this.f84800u) {
            super.w(h3Var);
            return true;
        }
        H(h3Var);
        y(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.l3
    public void z(h3 h3Var) {
        ArrayList arrayList = this.H;
        if (arrayList.contains(h3Var)) {
            arrayList.remove(h3Var);
            RecentsRecyclerView recentsRecyclerView = (RecentsRecyclerView) h3Var.itemView.getParent();
            View view = h3Var.itemView;
            recentsRecyclerView.getClass();
            if (view.getParent() != recentsRecyclerView) {
                return;
            }
            view.setZ(0.0f);
        }
    }
}
