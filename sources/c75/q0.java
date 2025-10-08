package c75;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class q0 extends c2 {

    /* renamed from: f */
    public boolean f20427f;

    /* renamed from: d */
    public final String f20425d = "ScopeRecyclerAdapter";

    /* renamed from: e */
    public final HashSet f20426e = new HashSet();

    /* renamed from: g */
    public final p0 f20428g = new p0(this);

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        StringBuilder sb6 = new StringBuilder("rvnotify-test-onAttachedToRecyclerView ");
        sb6.append(qy1.d.g().i("clicfg_scope_adapter_notify_all_switch", 0, false, false) == 1);
        m2.j(this.f20425d, sb6.toString(), null);
        if (qy1.d.g().i("clicfg_scope_adapter_notify_all_switch", 0, false, false) == 1) {
            recyclerView.addOnAttachStateChangeListener(this.f20428g);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        r0 holder = (r0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        v(holder, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        r0 r0VarX = x(parent, i16);
        kotlinx.coroutines.x0 x0Var = r0VarX.f20430d;
        HashSet hashSet = this.f20426e;
        if (x0Var != null) {
            hashSet.remove(x0Var);
        }
        r0VarX.h();
        kotlinx.coroutines.x0 x0Var2 = r0VarX.f20430d;
        if (x0Var2 != null) {
            hashSet.add(x0Var2);
        }
        return r0VarX;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        m2.j(this.f20425d, "rvnotify-test-onDetachedFromRecyclerView", null);
        recyclerView.removeOnAttachStateChangeListener(this.f20428g);
        HashSet hashSet = this.f20426e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.y0.e((kotlinx.coroutines.x0) it.next(), null, 1, null);
        }
        hashSet.clear();
    }

    public abstract void v(r0 r0Var, int i16);

    public abstract void w(r0 r0Var, int i16, List list);

    public abstract r0 x(ViewGroup viewGroup, int i16);

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: y */
    public void onViewRecycled(r0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j(this.f20425d, "rvnotify-test-onViewRecycled, " + holder.getAdapterPosition(), null);
        kotlinx.coroutines.x0 x0Var = holder.f20430d;
        if (x0Var != null) {
            this.f20426e.remove(x0Var);
        }
        kotlinx.coroutines.x0 x0Var2 = holder.f20430d;
        if (x0Var2 != null) {
            kotlinx.coroutines.y0.c(x0Var2, null);
        }
        holder.f20430d = null;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        r0 holder = (r0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        boolean zIsEmpty = payloads.isEmpty();
        HashSet hashSet = this.f20426e;
        if (zIsEmpty) {
            kotlinx.coroutines.x0 x0Var = holder.f20430d;
            if (x0Var != null) {
                hashSet.remove(x0Var);
            }
            holder.h();
            kotlinx.coroutines.x0 x0Var2 = holder.f20430d;
            if (x0Var2 != null) {
                hashSet.add(x0Var2);
            }
            super.onBindViewHolder(holder, i16, payloads);
            return;
        }
        if (holder.f20430d == null) {
            holder.h();
        }
        kotlinx.coroutines.x0 x0Var3 = holder.f20430d;
        if (x0Var3 != null) {
            hashSet.add(x0Var3);
        }
        w(holder, i16, payloads);
    }
}
