package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class k2 {

    /* renamed from: a */
    public i2 f7807a = null;

    /* renamed from: b */
    public final ArrayList f7808b = new ArrayList();

    /* renamed from: c */
    public long f7809c = 120;

    /* renamed from: d */
    public long f7810d = 120;

    /* renamed from: e */
    public long f7811e = 250;

    /* renamed from: f */
    public long f7812f = 250;

    public static int e(h3 h3Var) {
        int i16 = h3Var.mFlags & 14;
        if (h3Var.isInvalid()) {
            return 4;
        }
        if ((i16 & 4) != 0) {
            return i16;
        }
        int oldPosition = h3Var.getOldPosition();
        int adapterPosition = h3Var.getAdapterPosition();
        return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i16 : i16 | 2048;
    }

    public abstract boolean a(h3 h3Var, j2 j2Var, j2 j2Var2);

    public abstract boolean b(h3 h3Var, h3 h3Var2, j2 j2Var, j2 j2Var2);

    public abstract boolean c(h3 h3Var, j2 j2Var, j2 j2Var2);

    public abstract boolean d(h3 h3Var, j2 j2Var, j2 j2Var2);

    public abstract boolean f(h3 h3Var);

    public boolean g(h3 h3Var, List list) {
        return f(h3Var);
    }

    public final void h(h3 h3Var) {
        q(h3Var);
        i2 i2Var = this.f7807a;
        if (i2Var != null) {
            l2 l2Var = (l2) i2Var;
            boolean z16 = true;
            h3Var.setIsRecyclable(true);
            if (h3Var.mShadowedHolder != null && h3Var.mShadowingHolder == null) {
                h3Var.mShadowedHolder = null;
            }
            h3Var.mShadowingHolder = null;
            if (h3Var.shouldBeKeptAsChild()) {
                return;
            }
            View view = h3Var.itemView;
            RecyclerView recyclerView = l2Var.f7826a;
            recyclerView.c1();
            o oVar = recyclerView.f7566h;
            a2 a2Var = (a2) oVar.f7859a;
            int iIndexOfChild = a2Var.f7640a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                oVar.m(view);
            } else {
                m mVar = oVar.f7860b;
                if (mVar.d(iIndexOfChild)) {
                    mVar.f(iIndexOfChild);
                    oVar.m(view);
                    a2Var.b(iIndexOfChild);
                } else {
                    z16 = false;
                }
            }
            if (z16) {
                h3 h3VarW0 = RecyclerView.w0(view);
                recyclerView.f7563e.n(h3VarW0);
                recyclerView.f7563e.j(h3VarW0);
            }
            recyclerView.d1(!z16);
            if (z16 || !h3Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(h3Var.itemView, false);
        }
    }

    public final void i() {
        ArrayList arrayList = this.f7808b;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((h2) arrayList.get(i16)).a();
        }
        arrayList.clear();
    }

    public abstract void j(h3 h3Var);

    public abstract void k();

    public long l() {
        return n();
    }

    public long m() {
        return this.f7809c;
    }

    public long n() {
        return this.f7810d;
    }

    public abstract boolean o();

    public final boolean p(h2 h2Var) {
        boolean zO = o();
        if (h2Var != null) {
            if (zO) {
                this.f7808b.add(h2Var);
            } else {
                h2Var.a();
            }
        }
        return zO;
    }

    public void q(h3 h3Var) {
    }

    public j2 r(e3 e3Var, h3 h3Var, int i16, List list) {
        j2 j2Var = new j2();
        j2Var.a(h3Var, 0);
        return j2Var;
    }

    public abstract void s();
}
