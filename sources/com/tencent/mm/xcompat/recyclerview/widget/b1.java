package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes14.dex */
public abstract class b1 {

    /* renamed from: a */
    public z0 f201083a = null;

    /* renamed from: b */
    public final ArrayList f201084b = new ArrayList();

    /* renamed from: c */
    public final long f201085c = 120;

    /* renamed from: d */
    public final long f201086d = 120;

    /* renamed from: e */
    public final long f201087e = 250;

    /* renamed from: f */
    public final long f201088f = 250;

    public static int b(y1 y1Var) {
        int i16 = y1Var.f201334p & 14;
        if (y1Var.l()) {
            return 4;
        }
        if ((i16 & 4) != 0) {
            return i16;
        }
        int i17 = y1Var.f201328g;
        RecyclerView recyclerView = y1Var.f201342x;
        int I = recyclerView == null ? -1 : recyclerView.I(y1Var);
        return (i17 == -1 || I == -1 || i17 == I) ? i16 : i16 | 2048;
    }

    public abstract boolean a(y1 y1Var, y1 y1Var2, a1 a1Var, a1 a1Var2);

    public final void c(y1 y1Var) {
        z0 z0Var = this.f201083a;
        if (z0Var != null) {
            c1 c1Var = (c1) z0Var;
            boolean z16 = true;
            y1Var.x(true);
            if (y1Var.f201332n != null && y1Var.f201333o == null) {
                y1Var.f201332n = null;
            }
            y1Var.f201333o = null;
            if ((y1Var.f201334p & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = c1Var.f201108a;
            recyclerView.f0();
            f fVar = recyclerView.f201017i;
            r0 r0Var = (r0) fVar.f201129a;
            RecyclerView recyclerView2 = r0Var.f201245a;
            View view = y1Var.f201325d;
            int iIndexOfChild = recyclerView2.indexOfChild(view);
            if (iIndexOfChild == -1) {
                fVar.k(view);
            } else {
                d dVar = fVar.f201130b;
                if (dVar.d(iIndexOfChild)) {
                    dVar.f(iIndexOfChild);
                    fVar.k(view);
                    r0Var.b(iIndexOfChild);
                } else {
                    z16 = false;
                }
            }
            if (z16) {
                y1 y1VarK = RecyclerView.K(view);
                n1 n1Var = recyclerView.f201014f;
                n1Var.k(y1VarK);
                n1Var.h(y1VarK);
                if (RecyclerView.S1) {
                    Objects.toString(view);
                    recyclerView.toString();
                }
            }
            recyclerView.g0(!z16);
            if (z16 || !y1Var.u()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(y1 y1Var);

    public abstract void e();

    public abstract boolean f();
}
