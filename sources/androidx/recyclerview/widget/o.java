package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final n f7859a;

    /* renamed from: b, reason: collision with root package name */
    public final m f7860b = new m();

    /* renamed from: c, reason: collision with root package name */
    public final List f7861c = new ArrayList();

    public o(n nVar) {
        this.f7859a = nVar;
    }

    public void a(View view, int i16, boolean z16) {
        n nVar = this.f7859a;
        int iA = i16 < 0 ? ((a2) nVar).a() : f(i16);
        this.f7860b.e(iA, z16);
        if (z16) {
            i(view);
        }
        RecyclerView recyclerView = ((a2) nVar).f7640a;
        recyclerView.addView(view, iA);
        h3 h3VarW0 = RecyclerView.w0(view);
        c2 c2Var = recyclerView.f7577r;
        if (c2Var != null && h3VarW0 != null) {
            c2Var.onViewAttachedToWindow(h3VarW0);
        }
        List list = recyclerView.H;
        if (list == null) {
            return;
        }
        int size = ((ArrayList) list).size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((RecyclerView.a) ((ArrayList) recyclerView.H).get(size)).h2(view);
            }
        }
    }

    public void b(View view, int i16, ViewGroup.LayoutParams layoutParams, boolean z16) {
        n nVar = this.f7859a;
        int iA = i16 < 0 ? ((a2) nVar).a() : f(i16);
        this.f7860b.e(iA, z16);
        if (z16) {
            i(view);
        }
        a2 a2Var = (a2) nVar;
        a2Var.getClass();
        h3 h3VarW0 = RecyclerView.w0(view);
        RecyclerView recyclerView = a2Var.f7640a;
        if (h3VarW0 != null) {
            if (!h3VarW0.isTmpDetached() && !h3VarW0.shouldIgnore()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + h3VarW0 + recyclerView.h0());
            }
            h3VarW0.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, iA, layoutParams);
    }

    public void c(int i16) {
        h3 h3VarW0;
        int iF = f(i16);
        this.f7860b.f(iF);
        a2 a2Var = (a2) this.f7859a;
        View childAt = a2Var.f7640a.getChildAt(iF);
        RecyclerView recyclerView = a2Var.f7640a;
        if (childAt != null && (h3VarW0 = RecyclerView.w0(childAt)) != null) {
            if (h3VarW0.isTmpDetached() && !h3VarW0.shouldIgnore()) {
                throw new IllegalArgumentException("called detach on an already detached child " + h3VarW0 + recyclerView.h0());
            }
            h3VarW0.addFlags(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public View d(int i16) {
        return ((a2) this.f7859a).f7640a.getChildAt(f(i16));
    }

    public int e() {
        return ((a2) this.f7859a).a() - ((ArrayList) this.f7861c).size();
    }

    public final int f(int i16) {
        if (i16 < 0) {
            return -1;
        }
        int iA = ((a2) this.f7859a).a();
        int i17 = i16;
        while (i17 < iA) {
            m mVar = this.f7860b;
            int iB = i16 - (i17 - mVar.b(i17));
            if (iB == 0) {
                while (mVar.d(i17)) {
                    i17++;
                }
                return i17;
            }
            i17 += iB;
        }
        return -1;
    }

    public View g(int i16) {
        return ((a2) this.f7859a).f7640a.getChildAt(i16);
    }

    public int h() {
        return ((a2) this.f7859a).a();
    }

    public final void i(View view) {
        ((ArrayList) this.f7861c).add(view);
        a2 a2Var = (a2) this.f7859a;
        a2Var.getClass();
        h3 h3VarW0 = RecyclerView.w0(view);
        if (h3VarW0 != null) {
            h3VarW0.onEnteredHiddenState(a2Var.f7640a);
        }
    }

    public int j(View view) {
        int iIndexOfChild = ((a2) this.f7859a).f7640a.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return -1;
        }
        m mVar = this.f7860b;
        if (mVar.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - mVar.b(iIndexOfChild);
    }

    public boolean k(View view) {
        return ((ArrayList) this.f7861c).contains(view);
    }

    public void l(int i16) {
        int iF = f(i16);
        a2 a2Var = (a2) this.f7859a;
        View childAt = a2Var.f7640a.getChildAt(iF);
        if (childAt == null) {
            return;
        }
        if (this.f7860b.f(iF)) {
            m(childAt);
        }
        a2Var.b(iF);
    }

    public final boolean m(View view) {
        if (!((ArrayList) this.f7861c).remove(view)) {
            return false;
        }
        a2 a2Var = (a2) this.f7859a;
        a2Var.getClass();
        h3 h3VarW0 = RecyclerView.w0(view);
        if (h3VarW0 == null) {
            return true;
        }
        h3VarW0.onLeftHiddenState(a2Var.f7640a);
        return true;
    }

    public String toString() {
        return this.f7860b.toString() + ", hidden list:" + ((ArrayList) this.f7861c).size();
    }
}
