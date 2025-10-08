package com.tencent.mm.view.recyclerview;

import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import c75.b1;
import c75.c;
import c75.c1;
import c75.d1;
import c75.e1;
import c75.f1;
import c75.g1;
import c75.i1;
import c75.j1;
import c75.k1;
import c75.l1;
import c75.m1;
import c75.n0;
import c75.r;
import c75.s;
import c75.s0;
import c75.u;
import c75.v0;
import c75.w;
import c75.y0;
import com.tencent.mm.plugin.address.ui.a1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import qy1.d;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\tR&\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "Lc75/c;", "D", "Lc75/n0;", "Lc75/s0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "data", "Ljava/util/ArrayList;", "c75/b1", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class WxRecyclerAdapter<D extends c> extends n0 {
    public u A;
    public final LongSparseArray B;
    public final LongSparseArray C;
    public final LongSparseArray D;
    public y0 E;
    public b1 F;
    public e2 G;
    private ArrayList<D> data;

    /* renamed from: s */
    public final s f200362s;

    /* renamed from: t */
    public final boolean f200363t;

    /* renamed from: u */
    public final ConcurrentHashMap f200364u;

    /* renamed from: v */
    public final ConcurrentHashMap f200365v;

    /* renamed from: w */
    public boolean f200366w;

    /* renamed from: x */
    public final d1 f200367x;

    /* renamed from: y */
    public final LongSparseArray f200368y;

    /* renamed from: z */
    public boolean f200369z;

    public /* synthetic */ WxRecyclerAdapter(s sVar, ArrayList arrayList, boolean z16, int i16, i iVar) {
        this(sVar, arrayList, (i16 & 4) != 0 ? false : z16);
    }

    public final void A0(ArrayList newData) {
        o.g(newData, "newData");
        this.data = newData;
    }

    @Override // c75.n0
    public h3 G(ViewGroup parent, int i16, w info) {
        o.g(parent, "parent");
        o.g(info, "info");
        r rVarQ0 = q0(i16);
        SystemClock.uptimeMillis();
        View viewInflate = ad.b(parent.getContext()).inflate(rVarQ0.e(), parent, false);
        SystemClock.uptimeMillis();
        s0 s0Var = new s0(viewInflate);
        s0Var.f20436m = Y();
        RecyclerView recyclerView = (RecyclerView) parent;
        rVarQ0.i(recyclerView, s0Var, i16);
        s0Var.f20432f = recyclerView.getAdapter();
        return s0Var;
    }

    @Override // c75.n0
    public h3 H(ViewGroup parent, int i16, w info) {
        o.g(parent, "parent");
        o.g(info, "info");
        r rVarR0 = r0(i16);
        long jUptimeMillis = SystemClock.uptimeMillis();
        View viewInflate = ad.b(parent.getContext()).inflate(rVarR0.e(), parent, false);
        m2.j("RecyclerViewAdapterEx", "CreateView Cost=" + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms viewType=" + i16, null);
        s0 s0Var = new s0(viewInflate);
        s0Var.f20436m = Y();
        RecyclerView recyclerView = (RecyclerView) parent;
        rVarR0.i(recyclerView, s0Var, i16);
        s0Var.f20432f = recyclerView.getAdapter();
        return s0Var;
    }

    @Override // c75.n0
    public void R(h3 h3Var, boolean z16) {
        s0 holder = (s0) h3Var;
        o.g(holder, "holder");
        ConcurrentHashMap concurrentHashMap = this.f200365v;
        if (z16) {
            if (holder.f20430d == null) {
                holder.h();
            }
            x0 x0Var = holder.f20430d;
            if (x0Var != null) {
                concurrentHashMap.put(x0Var, new Object());
                return;
            }
            return;
        }
        x0 x0Var2 = holder.f20430d;
        if (x0Var2 != null) {
            concurrentHashMap.remove(x0Var2);
        }
        holder.h();
        x0 x0Var3 = holder.f20430d;
        if (x0Var3 != null) {
            concurrentHashMap.put(x0Var3, new Object());
        }
    }

    @Override // c75.n0
    public void T(h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(holder, "holder");
        x0 x0Var = holder.f20430d;
        ConcurrentHashMap concurrentHashMap = this.f200365v;
        if (x0Var != null) {
            concurrentHashMap.remove(x0Var);
        }
        holder.h();
        x0 x0Var2 = holder.f20430d;
        if (x0Var2 != null) {
            concurrentHashMap.put(x0Var2, new Object());
        }
    }

    public final List getData() {
        return this.data;
    }

    @Override // c75.n0
    public h3 i0(View view) {
        o.g(view, "view");
        if (view.getParent() != null) {
            boolean z16 = x8.f182599a;
            m2.e("RecyclerViewAdapterEx", String.valueOf(new c4()), null);
        }
        return new s0(view);
    }

    @Override // c75.n0
    /* renamed from: j0 */
    public void y(s0 holder, int i16, w info) {
        o.g(holder, "holder");
        o.g(info, "info");
        super.y(holder, i16, info);
        int itemViewType = getItemViewType(i16);
        holder.f20436m = Y();
        holder.f20435i = info;
        q0(itemViewType).h(holder, info, i16, itemViewType, false, null);
    }

    @Override // c75.n0
    /* renamed from: k0 */
    public void A(s0 holder, int i16, w info) {
        o.g(holder, "holder");
        o.g(info, "info");
        super.A(holder, i16, info);
        int itemViewType = getItemViewType(i16);
        holder.f20436m = Y();
        holder.f20435i = info;
        r0(itemViewType).h(holder, info, i16, itemViewType, false, null);
    }

    @Override // c75.n0
    /* renamed from: l0 */
    public void C(s0 holder, int i16) {
        o.g(holder, "holder");
        int itemViewType = getItemViewType(X() + i16);
        D d16 = this.data.get(i16);
        o.f(d16, "get(...)");
        D d17 = d16;
        holder.f20435i = d17;
        holder.f20436m = Y();
        m2.j("RecyclerViewAdapterEx", "_onBindViewHolder pos:" + i16 + ", item:" + d17.hashCode() + " ry=" + holder.l().hashCode(), null);
        s0(itemViewType).h(holder, d17, i16, itemViewType, false, null);
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        p0(itemView, d17, i16);
        if (this.f200369z) {
            this.f200369z = false;
            Y().post(new c1(this));
        }
    }

    @Override // c75.n0
    /* renamed from: m0 */
    public void F(s0 holder, int i16, List payloads) {
        o.g(holder, "holder");
        o.g(payloads, "payloads");
        int itemViewType = getItemViewType(X() + i16);
        D d16 = this.data.get(i16);
        o.f(d16, "get(...)");
        D d17 = d16;
        holder.f20436m = Y();
        holder.f20435i = d17;
        s0(itemViewType).h(holder, d17, i16, itemViewType, true, payloads);
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        p0(itemView, d17, i16);
    }

    @Override // c75.n0
    /* renamed from: n0 */
    public s0 I(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        r rVarS0 = s0(i16);
        long jUptimeMillis = SystemClock.uptimeMillis();
        View viewC = rVarS0.c(Y());
        if (viewC == null) {
            viewC = ad.b(parent.getContext()).inflate(rVarS0.e(), parent, false);
        }
        StringBuilder sb6 = new StringBuilder("CreateView Cost=");
        sb6.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb6.append("ms viewType=");
        sb6.append(i16);
        sb6.append(" hashCode=");
        sb6.append(viewC != null ? Integer.valueOf(viewC.hashCode()) : null);
        m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        RecyclerView recyclerViewY = Y();
        o.d(viewC);
        s0 s0VarD = rVarS0.d(recyclerViewY, viewC);
        if (s0VarD == null) {
            s0VarD = new s0(viewC);
        }
        s0VarD.f20436m = Y();
        rVarS0.i(Y(), s0VarD, i16);
        s0VarD.f20432f = Y().getAdapter();
        return s0VarD;
    }

    @Override // c75.n0, androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        StringBuilder sb6 = new StringBuilder("rvnotify-test-onAttachedToRecyclerView ");
        sb6.append(d.g().i("clicfg_scope_adapter_notify_all_switch", 0, false, false) == 1);
        m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        if (d.g().i("clicfg_scope_adapter_notify_all_switch", 0, false, false) == 1) {
            recyclerView.addOnAttachStateChangeListener(this.f200367x);
        }
        Iterator it = this.f200364u.entrySet().iterator();
        while (it.hasNext()) {
            r rVar = (r) ((Map.Entry) it.next()).getValue();
            if (!rVar.f()) {
                rVar.g(recyclerView, this);
            }
        }
        if (this.f200363t) {
            b1 b1Var = new b1(this);
            recyclerView.f(b1Var);
            this.F = b1Var;
            i1 i1Var = new i1(recyclerView, this);
            registerAdapterDataObserver(i1Var);
            this.G = i1Var;
        }
    }

    @Override // c75.n0, androidx.recyclerview.widget.c2
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        m2.j("RecyclerViewAdapterEx", "rvnotify-test-onDetachedFromRecyclerView", null);
        recyclerView.removeOnAttachStateChangeListener(this.f200367x);
        ConcurrentHashMap concurrentHashMap = this.f200365v;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.y0.e((x0) ((Map.Entry) it.next()).getKey(), null, 1, null);
        }
        concurrentHashMap.clear();
        Iterator it5 = this.f200364u.entrySet().iterator();
        while (it5.hasNext()) {
            r rVar = (r) ((Map.Entry) it5.next()).getValue();
            if (rVar.f()) {
                rVar.j(recyclerView);
            }
        }
        e2 e2Var = this.G;
        if (e2Var != null) {
            unregisterAdapterDataObserver(e2Var);
        }
    }

    public final void p0(View view, c cVar, int i16) {
        if (t0()) {
            view.setOnTouchListener(new e1(this, i16, view, cVar));
            view.setOnClickListener(new f1(this, i16, view, cVar));
            view.setOnLongClickListener(new g1(this, i16, view, cVar));
        }
    }

    public final r q0(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f200364u;
        r itemConvert = (r) concurrentHashMap.get(Integer.valueOf(i16));
        if (itemConvert == null) {
            itemConvert = this.f200362s.getItemConvert(i16);
            o.e(itemConvert, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.ItemConvert<com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx.FixedViewInfo>");
            concurrentHashMap.put(Integer.valueOf(i16), itemConvert);
            if (!itemConvert.f()) {
                itemConvert.g(Y(), this);
            }
        }
        return itemConvert;
    }

    public final r r0(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f200364u;
        r itemConvert = (r) concurrentHashMap.get(Integer.valueOf(i16));
        if (itemConvert == null) {
            itemConvert = this.f200362s.getItemConvert(i16);
            concurrentHashMap.put(Integer.valueOf(i16), itemConvert);
            if (!itemConvert.f()) {
                itemConvert.g(Y(), this);
            }
        }
        return itemConvert;
    }

    public final r s0(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f200364u;
        r itemConvert = (r) concurrentHashMap.get(Integer.valueOf(i16));
        if (itemConvert == null) {
            itemConvert = this.f200362s.getItemConvert(i16);
            o.e(itemConvert, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.ItemConvert<D of com.tencent.mm.view.recyclerview.WxRecyclerAdapter>");
            concurrentHashMap.put(Integer.valueOf(i16), itemConvert);
            if (!itemConvert.f()) {
                itemConvert.g(Y(), this);
            }
        }
        return itemConvert;
    }

    public boolean t0() {
        return this instanceof a1;
    }

    public void u0(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        b1 b1Var = this.F;
        if (b1Var != null) {
            b1Var.onScrollStateChanged(recyclerView, 5);
        }
    }

    @Override // c75.n0
    public int v() {
        return this.data.size();
    }

    public final void v0() {
        Y().post(new j1(this));
    }

    @Override // c75.n0
    public long w(int i16) {
        return this.data.get(i16).getItemId();
    }

    public final void w0() {
        Y().post(new k1(this));
    }

    @Override // c75.n0
    public int x(int i16) {
        return this.data.get(i16).h();
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(s0 holder) {
        c cVar;
        o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || (cVar = (c) holder.f20435i) == null) {
            return;
        }
        boolean z16 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams;
        LongSparseArray longSparseArray = this.f200368y;
        if (z16) {
            v0 v0Var = new v0(((StaggeredGridLayoutManager.LayoutParams) layoutParams).e(), holder.itemView.getMeasuredWidth(), holder.itemView.getMeasuredHeight());
            if (v0Var.f20452b == 0 || v0Var.f20453c == 0) {
                holder.itemView.post(new l1(v0Var, holder));
            }
            longSparseArray.put(cVar.getItemId(), v0Var);
            return;
        }
        v0 v0Var2 = new v0(0, holder.itemView.getMeasuredWidth(), holder.itemView.getMeasuredHeight());
        if (v0Var2.f20452b == 0 || v0Var2.f20453c == 0) {
            holder.itemView.post(new m1(v0Var2, holder));
        }
        longSparseArray.put(cVar.getItemId(), v0Var2);
    }

    @Override // c75.n0, androidx.recyclerview.widget.c2
    /* renamed from: y0 */
    public void onViewDetachedFromWindow(s0 holder) {
        o.g(holder, "holder");
        r rVar = (r) this.f200364u.get(Integer.valueOf(holder.getItemViewType()));
        if (rVar != null) {
            rVar.k(holder);
        }
        super.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: z0 */
    public void onViewRecycled(s0 holder) {
        r rVar;
        o.g(holder, "holder");
        m2.j("RecyclerViewAdapterEx", "rvnotify-test-onViewRecycled viewType=" + holder.getItemViewType() + " hashCode=" + holder.itemView.hashCode(), null);
        x0 x0Var = holder.f20430d;
        if (x0Var != null) {
            this.f200365v.remove(x0Var);
        }
        x0 x0Var2 = holder.f20430d;
        if (x0Var2 != null) {
            kotlinx.coroutines.y0.c(x0Var2, null);
        }
        holder.f20430d = null;
        if (holder.getAdapterPosition() >= 0 && (rVar = (r) this.f200364u.get(Integer.valueOf(holder.getItemViewType()))) != null) {
            rVar.l(holder);
        }
        super.onViewRecycled(holder);
    }

    public WxRecyclerAdapter(s itemConvertFactory, ArrayList data, boolean z16) {
        o.g(itemConvertFactory, "itemConvertFactory");
        o.g(data, "data");
        this.f200362s = itemConvertFactory;
        this.data = data;
        this.f200363t = z16;
        this.f200364u = new ConcurrentHashMap();
        this.f200365v = new ConcurrentHashMap();
        this.f200367x = new d1(this);
        this.f200368y = new LongSparseArray();
        this.f200369z = true;
        this.B = new LongSparseArray();
        this.C = new LongSparseArray();
        this.D = new LongSparseArray();
    }
}
