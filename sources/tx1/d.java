package tx1;

import android.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class d implements ux1.s {

    /* renamed from: a, reason: collision with root package name */
    public List f367908a;

    /* renamed from: b, reason: collision with root package name */
    public px1.k f367909b;

    /* renamed from: d, reason: collision with root package name */
    public q0 f367911d;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f367910c = null;

    /* renamed from: e, reason: collision with root package name */
    public final c f367912e = new c(this, null);

    /* renamed from: f, reason: collision with root package name */
    public final e2 f367913f = new a(this);

    /* renamed from: g, reason: collision with root package name */
    public final ie0.b f367914g = new b(this);

    public static void g(d dVar) {
        c75.n0 n0Var;
        WeakReference weakReference = dVar.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            return;
        }
        c cVar = dVar.f367912e;
        cVar.f367901d = false;
        n0Var.Y().post(cVar);
    }

    @Override // ux1.s
    public void a(String str, ux1.c0 c0Var) {
        c75.n0 n0Var;
        WeakReference weakReference = this.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            return;
        }
        c cVar = this.f367912e;
        cVar.f367901d = false;
        n0Var.Y().post(cVar);
    }

    @Override // ux1.s
    public void b(String str, ux1.c0 c0Var) {
        c75.n0 n0Var;
        if (c0Var == null) {
            return;
        }
        List list = c0Var.f376703a;
        if (list == null || list.isEmpty()) {
            m2.s("HABBYGE-MALI.FeedFlowCallback", "mRefreshEndListener, onRefreshEnd: incrementList is NULL", null);
            return;
        }
        m2.s("HABBYGE-MALI.FeedFlowCallback", "mRefreshEndListener, onRefreshEnd: %s, %d", Integer.valueOf(c0Var.f376705c), Integer.valueOf(list.size()));
        WeakReference weakReference = this.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            return;
        }
        c cVar = this.f367912e;
        cVar.f367901d = false;
        n0Var.Y().post(cVar);
    }

    @Override // ux1.s
    public void c() {
    }

    @Override // ux1.s
    public void d() {
    }

    @Override // ux1.s
    public void e(RecyclerView recyclerView, int i16, int i17) {
        int iMax;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        c75.n0 n0Var = null;
        LinearLayoutManager linearLayoutManager = !(layoutManager instanceof LinearLayoutManager) ? null : (LinearLayoutManager) layoutManager;
        if (linearLayoutManager == null) {
            return;
        }
        int iMax2 = -1;
        try {
            iMax = linearLayoutManager.w();
            try {
                iMax2 = linearLayoutManager.y();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            iMax = -1;
        }
        int itemCount = linearLayoutManager.getItemCount();
        int iMin = Math.min((iMax2 - iMax) + 1, recyclerView.getChildCount());
        WeakReference weakReference = this.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            c2 adapter = recyclerView.getAdapter();
            if (adapter instanceof c75.n0) {
                n0Var = (c75.n0) adapter;
                this.f367910c = new WeakReference(n0Var);
            }
        }
        if (n0Var != null) {
            iMax = Math.max(iMax - n0Var.X(), 0);
            iMax2 = Math.max(iMax2 - n0Var.X(), 0);
            e2 e2Var = this.f367913f;
            n0Var.unregisterAdapterDataObserver(e2Var);
            n0Var.registerAdapterDataObserver(e2Var);
        }
        int i18 = iMax;
        int iMax3 = Math.max(Math.min((iMax2 - i18) + 1, iMin), 0);
        px1.k kVar = this.f367909b;
        if (kVar != null) {
            kVar.b(recyclerView, i18, iMax3, itemCount, i16, i17);
        }
    }

    @Override // ux1.s
    public void f(RecyclerView recyclerView, int i16) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        c75.n0 n0Var = null;
        if ((!(layoutManager instanceof LinearLayoutManager) ? null : (LinearLayoutManager) layoutManager) == null) {
            return;
        }
        WeakReference weakReference = this.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            c2 adapter = recyclerView.getAdapter();
            if (adapter instanceof c75.n0) {
                n0Var = (c75.n0) adapter;
                this.f367910c = new WeakReference(n0Var);
            }
        }
        if (n0Var != null) {
            e2 e2Var = this.f367913f;
            n0Var.unregisterAdapterDataObserver(e2Var);
            n0Var.registerAdapterDataObserver(e2Var);
        }
        px1.k kVar = this.f367909b;
        if (kVar != null) {
            kVar.a(recyclerView, i16);
        }
    }

    public void h(px1.k kVar, q0 q0Var) {
        synchronized (ux1.y.f376797a) {
            List list = ux1.y.f376800d;
            if (!((ArrayList) list).contains(this)) {
                ((ArrayList) list).add(this);
            }
        }
        ArrayList arrayList = new ArrayList();
        this.f367908a = arrayList;
        arrayList.add(Pair.create("smoothScrollToPosition", "(I)V"));
        ((ArrayList) this.f367908a).add(Pair.create("scrollToPosition", "(I)V"));
        he0.a.h().i(this.f367908a, this.f367914g);
        this.f367909b = kVar;
        this.f367911d = q0Var;
    }

    public void i() {
        c75.n0 n0Var;
        synchronized (ux1.y.f376797a) {
            ((ArrayList) ux1.y.f376800d).remove(this);
        }
        this.f367909b = null;
        he0.a.h().o(this.f367908a, this.f367914g);
        this.f367911d = null;
        WeakReference weakReference = this.f367910c;
        if (weakReference == null || (n0Var = (c75.n0) weakReference.get()) == null) {
            return;
        }
        n0Var.unregisterAdapterDataObserver(this.f367913f);
        this.f367910c.clear();
        this.f367910c = null;
    }
}
