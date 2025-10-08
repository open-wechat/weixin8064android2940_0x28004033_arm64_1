package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a */
    public final e f201129a;

    /* renamed from: b */
    public final d f201130b = new d();

    /* renamed from: c */
    public final List f201131c = new ArrayList();

    public f(e eVar) {
        this.f201129a = eVar;
    }

    public void a(View view, int i16, boolean z16) {
        e eVar = this.f201129a;
        int iA = i16 < 0 ? ((r0) eVar).a() : f(i16);
        this.f201130b.e(iA, z16);
        if (z16) {
            i(view);
        }
        RecyclerView recyclerView = ((r0) eVar).f201245a;
        recyclerView.addView(view, iA);
        RecyclerView.K(view);
        List list = recyclerView.H;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((com.tencent.mm.xcompat.viewpager2.widget.k) ((h1) ((ArrayList) recyclerView.H).get(size))).getClass();
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    public void b(View view, int i16, ViewGroup.LayoutParams layoutParams, boolean z16) {
        e eVar = this.f201129a;
        int iA = i16 < 0 ? ((r0) eVar).a() : f(i16);
        this.f201130b.e(iA, z16);
        if (z16) {
            i(view);
        }
        r0 r0Var = (r0) eVar;
        r0Var.getClass();
        y1 y1VarK = RecyclerView.K(view);
        RecyclerView recyclerView = r0Var.f201245a;
        if (y1VarK != null) {
            if (!y1VarK.u() && !y1VarK.y()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + y1VarK + recyclerView.B());
            }
            if (RecyclerView.S1) {
                y1VarK.toString();
            }
            y1VarK.f201334p &= -257;
        } else if (RecyclerView.R1) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + iA + recyclerView.B());
        }
        recyclerView.attachViewToParent(view, iA, layoutParams);
    }

    public void c(int i16) {
        int iF = f(i16);
        this.f201130b.f(iF);
        r0 r0Var = (r0) this.f201129a;
        View childAt = r0Var.f201245a.getChildAt(iF);
        RecyclerView recyclerView = r0Var.f201245a;
        if (childAt != null) {
            y1 y1VarK = RecyclerView.K(childAt);
            if (y1VarK != null) {
                if (y1VarK.u() && !y1VarK.y()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + y1VarK + recyclerView.B());
                }
                if (RecyclerView.S1) {
                    y1VarK.toString();
                }
                y1VarK.d(256);
            }
        } else if (RecyclerView.R1) {
            throw new IllegalArgumentException("No view at offset " + iF + recyclerView.B());
        }
        recyclerView.detachViewFromParent(iF);
    }

    public View d(int i16) {
        return ((r0) this.f201129a).f201245a.getChildAt(f(i16));
    }

    public int e() {
        return ((r0) this.f201129a).a() - ((ArrayList) this.f201131c).size();
    }

    public final int f(int i16) {
        if (i16 < 0) {
            return -1;
        }
        int iA = ((r0) this.f201129a).a();
        int i17 = i16;
        while (i17 < iA) {
            d dVar = this.f201130b;
            int iB = i16 - (i17 - dVar.b(i17));
            if (iB == 0) {
                while (dVar.d(i17)) {
                    i17++;
                }
                return i17;
            }
            i17 += iB;
        }
        return -1;
    }

    public View g(int i16) {
        return ((r0) this.f201129a).f201245a.getChildAt(i16);
    }

    public int h() {
        return ((r0) this.f201129a).a();
    }

    public final void i(View view) {
        ((ArrayList) this.f201131c).add(view);
        r0 r0Var = (r0) this.f201129a;
        r0Var.getClass();
        y1 y1VarK = RecyclerView.K(view);
        if (y1VarK != null) {
            int i16 = y1VarK.f201341w;
            View view2 = y1VarK.f201325d;
            if (i16 != -1) {
                y1VarK.f201340v = i16;
            } else {
                WeakHashMap weakHashMap = g4.o1.f235921a;
                y1VarK.f201340v = g4.x0.c(view2);
            }
            RecyclerView recyclerView = r0Var.f201245a;
            if (recyclerView.L()) {
                y1VarK.f201341w = 4;
                ((ArrayList) recyclerView.L1).add(y1VarK);
            } else {
                WeakHashMap weakHashMap2 = g4.o1.f235921a;
                g4.x0.s(view2, 4);
            }
        }
    }

    public boolean j(View view) {
        return ((ArrayList) this.f201131c).contains(view);
    }

    public final boolean k(View view) {
        if (!((ArrayList) this.f201131c).remove(view)) {
            return false;
        }
        r0 r0Var = (r0) this.f201129a;
        r0Var.getClass();
        y1 y1VarK = RecyclerView.K(view);
        if (y1VarK == null) {
            return true;
        }
        int i16 = y1VarK.f201340v;
        RecyclerView recyclerView = r0Var.f201245a;
        if (recyclerView.L()) {
            y1VarK.f201341w = i16;
            ((ArrayList) recyclerView.L1).add(y1VarK);
        } else {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.s(y1VarK.f201325d, i16);
        }
        y1VarK.f201340v = 0;
        return true;
    }

    public String toString() {
        return this.f201130b.toString() + ", hidden list:" + ((ArrayList) this.f201131c).size();
    }
}
