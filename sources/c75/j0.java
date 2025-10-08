package c75;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class j0 extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f20387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20388b;

    public j0(n0 n0Var, RecyclerView recyclerView) {
        this.f20387a = n0Var;
        this.f20388b = recyclerView;
        new Handler(Looper.getMainLooper());
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                m2.s("RecyclerViewAdapterEx", "[onChanged] Cannot call this method while RecyclerView is computing a layout or scrolling", null);
                recyclerView.post(new d0(n0Var));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).b();
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                StringBuilder sb6 = new StringBuilder("[onItemRangeChanged] Cannot call this method while RecyclerView is computing a layout or scrolling, positionStart=");
                sb6.append(i16);
                sb6.append(" itemCount=");
                sb6.append(i17);
                sb6.append(' ');
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.s("RecyclerViewAdapterEx", sb6.toString(), null);
                recyclerView.post(new e0(this, i17, n0Var, i16));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).c(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                StringBuilder sb6 = new StringBuilder("[onItemRangeChanged] Cannot call this method while RecyclerView is computing a layout or scrolling, positionStart=");
                sb6.append(i16);
                sb6.append(" itemCount=");
                sb6.append(i17);
                sb6.append(" payload=");
                sb6.append(obj);
                sb6.append(' ');
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.s("RecyclerViewAdapterEx", sb6.toString(), null);
                recyclerView.post(new f0(this, i17, this.f20387a, i16, obj));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).d(i16, i17, obj);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                StringBuilder sb6 = new StringBuilder("[onItemRangeInserted] Cannot call this method while RecyclerView is computing a layout or scrolling, positionStart=");
                sb6.append(i16);
                sb6.append(" itemCount=");
                sb6.append(i17);
                sb6.append(' ');
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.s("RecyclerViewAdapterEx", sb6.toString(), null);
                recyclerView.post(new g0(this, i17, n0Var, i16));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).e(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                StringBuilder sb6 = new StringBuilder("[onItemRangeMoved] Cannot call this method while RecyclerView is computing a layout or scrolling, fromPosition=");
                sb6.append(i16);
                sb6.append(" toPosition=");
                sb6.append(i17);
                sb6.append(" itemCount=");
                sb6.append(i18);
                sb6.append(' ');
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.s("RecyclerViewAdapterEx", sb6.toString(), null);
                recyclerView.post(new h0(this, i18, this.f20387a, i16, i17));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).f(i16, i17, i18);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        n0 n0Var = this.f20387a;
        if (n0Var.f20408d) {
            RecyclerView recyclerView = this.f20388b;
            if (recyclerView.D0()) {
                StringBuilder sb6 = new StringBuilder("[onItemRangeRemoved] Cannot call this method while RecyclerView is computing a layout or scrolling, positionStart=");
                sb6.append(i16);
                sb6.append(" itemCount=");
                sb6.append(i17);
                sb6.append(' ');
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                m2.s("RecyclerViewAdapterEx", sb6.toString(), null);
                recyclerView.post(new i0(this, i17, n0Var, i16));
                return;
            }
        }
        Iterator it = n0Var.f20412h.iterator();
        while (it.hasNext()) {
            ((e2) it.next()).g(i16, i17);
        }
    }

    public final boolean h(int i16) {
        return i16 == this.f20387a.getItemCount();
    }
}
