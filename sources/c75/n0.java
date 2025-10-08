package c75;

import android.database.Observable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.recyclerview.SynchronizedAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public abstract class n0 extends SynchronizedAdapter {

    /* renamed from: e */
    public RecyclerView f20409e;

    /* renamed from: f */
    public Observable f20410f;

    /* renamed from: n */
    public y f20415n;

    /* renamed from: o */
    public x f20416o;

    /* renamed from: p */
    public z f20417p;

    /* renamed from: q */
    public boolean f20418q;

    /* renamed from: r */
    public boolean f20419r;

    /* renamed from: d */
    public boolean f20408d = true;

    /* renamed from: g */
    public final oh5.g f20411g = oh5.h.a(new c0(this));

    /* renamed from: h */
    public final ConcurrentLinkedQueue f20412h = new ConcurrentLinkedQueue();

    /* renamed from: i */
    public final ArrayList f20413i = new ArrayList();

    /* renamed from: m */
    public final ArrayList f20414m = new ArrayList();

    public static void J(n0 n0Var, w info, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooter");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        n0Var.getClass();
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = n0Var.f20414m;
        if (arrayList.contains(info)) {
            return;
        }
        arrayList.add(info);
        if (z16) {
            n0Var.notifyItemInserted(n0Var.getItemCount() - 1);
        } else {
            n0Var.notifyDataSetChanged();
        }
    }

    public static /* synthetic */ w L(n0 n0Var, View view, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooterView");
        }
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        return n0Var.K(view, i16, z16);
    }

    public static /* synthetic */ void O(n0 n0Var, w wVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeader");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        n0Var.M(wVar, z16);
    }

    public static /* synthetic */ w Q(n0 n0Var, View view, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeaderView");
        }
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        return n0Var.P(view, i16, z16);
    }

    public static /* synthetic */ h3 V(n0 n0Var, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findViewHolderByItemId");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return n0Var.U(j16, z16);
    }

    public static /* synthetic */ void d0(n0 n0Var, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFooter");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        n0Var.c0(j16, z16);
    }

    public static /* synthetic */ void f0(n0 n0Var, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeHeader");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        n0Var.e0(j16, z16);
    }

    public void A(h3 holder, int i16, w info) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
    }

    public abstract void C(h3 h3Var, int i16);

    public abstract void F(h3 h3Var, int i16, List list);

    public h3 G(ViewGroup parent, int i16, w info) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(info, "info");
        return null;
    }

    public h3 H(ViewGroup parent, int i16, w info) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(info, "info");
        return null;
    }

    public abstract h3 I(ViewGroup viewGroup, int i16);

    public final w K(View resource, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(resource, "resource");
        a0 a0Var = new a0(resource, i16);
        ArrayList arrayList = this.f20414m;
        if (!arrayList.contains(a0Var)) {
            arrayList.add(a0Var);
            if (z16) {
                notifyItemInserted(getItemCount() - 1);
            } else {
                m2.j("RecyclerViewAdapterEx", "[addFooterView] notifyDataSetChanged", null);
                notifyDataSetChanged();
            }
        }
        return a0Var;
    }

    public final void M(w info, boolean z16) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = this.f20413i;
        if (arrayList.contains(info)) {
            return;
        }
        arrayList.add(info);
        if (z16) {
            notifyItemInserted(arrayList.size() - 1);
        } else {
            m2.j("RecyclerViewAdapterEx", "[addHeader] notifyDataSetChanged", null);
            notifyDataSetChanged();
        }
    }

    public final void N(w info, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = this.f20413i;
        if (arrayList.contains(info)) {
            return;
        }
        arrayList.add(i16, info);
        if (z16) {
            notifyItemInserted(i16);
        } else {
            m2.j("RecyclerViewAdapterEx", "[addHeader] notifyDataSetChanged", null);
            notifyDataSetChanged();
        }
    }

    public final w P(View resource, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(resource, "resource");
        b0 b0Var = new b0(resource, i16);
        ArrayList arrayList = this.f20413i;
        if (!arrayList.contains(b0Var)) {
            arrayList.add(b0Var);
            m2.j("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", "headerInfoList.add : " + b0Var.getItemId(), null);
            if (z16) {
                notifyItemInserted(arrayList.size() - 1);
            } else {
                m2.j("RecyclerViewAdapterEx", "[addHeaderView] notifyDataSetChanged", null);
                notifyDataSetChanged();
            }
        }
        return b0Var;
    }

    public void R(h3 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final boolean S(w info) {
        kotlin.jvm.internal.o.g(info, "info");
        return this.f20413i.contains(info);
    }

    public void T(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public h3 U(long j16, boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        try {
            int childCount = Y().getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = Y().getChildAt(i16);
                if (childAt == null) {
                    return null;
                }
                h3 h3VarL0 = Y().l0(childAt);
                if (h3VarL0 != null && h3VarL0.getAdapterPosition() != -1) {
                    long itemId = getItemId(h3VarL0.getAdapterPosition());
                    if (z16) {
                        sb6.append("adapterPosition=" + h3VarL0.getAdapterPosition() + " itemId=" + itemId + '\n');
                    }
                    if (j16 == itemId) {
                        return h3VarL0;
                    }
                }
            }
            if (z16) {
                m2.s("RecyclerViewAdapterEx", "[findViewHolderByItemId] " + ((Object) sb6), null);
            }
            return null;
        } catch (Throwable th6) {
            m2.e("RecyclerViewAdapterEx", "findViewHolderByItemId failed, error=" + th6, null);
            return null;
        }
    }

    public final int W() {
        return this.f20414m.size();
    }

    public final int X() {
        return this.f20413i.size();
    }

    public final RecyclerView Y() {
        RecyclerView recyclerView = this.f20409e;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final void Z(long j16) {
        h3 h3VarV = V(this, j16, false, 2, null);
        if (h3VarV != null) {
            notifyItemChanged(h3VarV.getAdapterPosition());
        }
    }

    public final void a0(long j16, Object obj) {
        h3 h3VarV = V(this, j16, false, 2, null);
        if (h3VarV != null) {
            notifyItemChanged(h3VarV.getAdapterPosition(), obj);
        }
    }

    public final void b0(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    childAt.animate().cancel();
                    childAt.hasTransientState();
                    b0(childAt);
                }
            }
            view.animate().cancel();
        }
    }

    public final void c0(long j16, boolean z16) {
        Iterator it = this.f20414m.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        boolean z17 = false;
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (((w) next).getItemId() == j16) {
                it.remove();
                if (z16) {
                    notifyItemRemoved(X() + v() + i16);
                }
                z17 = true;
            }
            i16++;
        }
        if (!z17 || z16) {
            return;
        }
        m2.j("RecyclerViewAdapterEx", "[removeFooter] notifyDataSetChanged", null);
        notifyDataSetChanged();
    }

    public final void e0(long j16, boolean z16) {
        Iterator it = this.f20413i.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        boolean z17 = false;
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (((w) next).getItemId() == j16) {
                it.remove();
                if (z16) {
                    notifyItemRemoved(i16);
                }
                z17 = true;
            }
            i16++;
        }
        if (!z17 || z16) {
            return;
        }
        m2.j("RecyclerViewAdapterEx", "[removeHeader] notifyDataSetChanged", null);
        notifyDataSetChanged();
    }

    public String g0(Exception e16, h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(e16, "e");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        return "";
    }

    @Override // androidx.recyclerview.widget.c2
    public final int getItemCount() {
        return this.f20413i.size() + v() + this.f20414m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public final long getItemId(int i16) {
        if (getItemCount() > i16 && i16 >= 0) {
            ArrayList arrayList = this.f20413i;
            if (i16 < arrayList.size()) {
                return ((w) arrayList.get(i16)).getItemId();
            }
            if (i16 < v() + arrayList.size()) {
                return w(i16 - X());
            }
            return ((w) this.f20414m.get(i16 - (arrayList.size() + v()))).getItemId();
        }
        StringBuilder sb6 = new StringBuilder("[getItemId] position=");
        sb6.append(i16);
        sb6.append(" itemCount=");
        sb6.append(getItemCount());
        sb6.append(" headerCount=");
        sb6.append(X());
        sb6.append(" footerCount=");
        sb6.append(W());
        sb6.append(' ');
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        String string = sb6.toString();
        m2.e("RecyclerViewAdapterEx", string, null);
        ql3.f.INSTANCE.c(CdnLogic.kMediaTypeWxamThumb, 3, string);
        return 0L;
    }

    @Override // androidx.recyclerview.widget.c2
    public final int getItemViewType(int i16) {
        ArrayList arrayList = this.f20413i;
        if (i16 < arrayList.size()) {
            return ((w) arrayList.get(i16)).h();
        }
        if (i16 < v() + arrayList.size()) {
            return x(i16 - X());
        }
        return ((w) this.f20414m.get(i16 - (arrayList.size() + v()))).h();
    }

    public String h0(Exception e16, int i16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return "viewType=" + i16;
    }

    public abstract h3 i0(View view);

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Observable observable;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f20409e = recyclerView;
        this.f20419r = true;
        if (!((Boolean) ((oh5.n) this.f20411g).getValue()).booleanValue() || (observable = this.f20410f) == null) {
            return;
        }
        observable.registerObserver(new j0(this, recyclerView));
    }

    @Override // androidx.recyclerview.widget.c2
    public final void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f20413i;
        if (i16 < arrayList.size()) {
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            w wVar = (w) obj;
            if (!wVar.c()) {
                A(holder, i16, wVar);
            }
        } else if (i16 >= v() + arrayList.size()) {
            Object obj2 = this.f20414m.get(i16 - (arrayList.size() + v()));
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            w wVar2 = (w) obj2;
            if (!wVar2.c()) {
                y(holder, i16, wVar2);
            }
        } else {
            C(holder, i16 - arrayList.size());
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (jUptimeMillis2 > 17) {
            try {
                m2.j("RecyclerViewAdapterEx", "[onBindViewHolder] pos:" + i16 + ", itemId=" + getItemId(i16) + " itemType=" + getItemViewType(i16) + " cost=" + jUptimeMillis2, null);
            } catch (Exception e16) {
                m2.j("RecyclerViewAdapterEx", "[onBindViewHolder] pos:" + i16 + ",cost=" + jUptimeMillis2 + ",errMsg=" + e16.getMessage(), null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public final h3 onCreateViewHolder(ViewGroup parent, int i16) {
        int i17;
        h3 h3VarI;
        h3 h3VarG;
        kotlin.jvm.internal.o.g(parent, "parent");
        ArrayList arrayList = this.f20413i;
        try {
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (true) {
                i17 = -1;
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (((w) it.next()).h() == i16) {
                    break;
                }
                i18++;
            }
            ArrayList arrayList2 = this.f20414m;
            Iterator it5 = arrayList2.iterator();
            int i19 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((w) it5.next()).h() == i16) {
                    i17 = i19;
                    break;
                }
                i19++;
            }
            if (i18 >= 0) {
                Object obj = arrayList.get(i18);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                w wVar = (w) obj;
                if (wVar.c()) {
                    View viewB = wVar.b();
                    if (viewB == null || (h3VarI = i0(viewB)) == null) {
                        View viewInflate = ad.b(parent.getContext()).inflate(wVar.a(), parent, false);
                        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                        h3VarI = i0(viewInflate);
                    }
                } else {
                    h3VarI = H(parent, i16, wVar);
                    kotlin.jvm.internal.o.d(h3VarI);
                }
            } else if (i17 >= 0) {
                Object obj2 = arrayList2.get(i17);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                w wVar2 = (w) obj2;
                if (wVar2.c()) {
                    View viewB2 = wVar2.b();
                    if (viewB2 == null || (h3VarI = i0(viewB2)) == null) {
                        View viewInflate2 = ad.b(parent.getContext()).inflate(wVar2.a(), parent, false);
                        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                        h3VarG = i0(viewInflate2);
                    }
                } else {
                    Object obj3 = arrayList2.get(i17);
                    kotlin.jvm.internal.o.f(obj3, "get(...)");
                    h3VarG = G(parent, i16, (w) obj3);
                    kotlin.jvm.internal.o.d(h3VarG);
                }
                h3VarI = h3VarG;
            } else {
                h3VarI = I(parent, i16);
            }
            View itemView = h3VarI.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            if (!itemView.hasOnClickListeners() && !this.f20418q) {
                itemView.setOnClickListener(new k0(this, h3VarI));
                itemView.setOnLongClickListener(new l0(this, h3VarI));
                itemView.setOnTouchListener(new m0(this, h3VarI));
            }
            T(h3VarI);
            return h3VarI;
        } catch (Exception e16) {
            throw new RuntimeException(e16.getMessage() + '\n' + (h0(e16, i16) + " crashActivity=" + parent.getContext().getClass().getName()), e16);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f20419r = false;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        b0(itemView);
    }

    @Override // androidx.recyclerview.widget.c2
    public void registerAdapterDataObserver(e2 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((Boolean) ((oh5.n) this.f20411g).getValue()).booleanValue()) {
            this.f20412h.add(observer);
        } else {
            super.registerAdapterDataObserver(observer);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void unregisterAdapterDataObserver(e2 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((Boolean) ((oh5.n) this.f20411g).getValue()).booleanValue()) {
            this.f20412h.remove(observer);
        } else {
            super.unregisterAdapterDataObserver(observer);
        }
    }

    public abstract int v();

    public long w(int i16) {
        return 0L;
    }

    public int x(int i16) {
        return 0;
    }

    public void y(h3 holder, int i16, w info) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.ui.recyclerview.SynchronizedAdapter, androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        try {
            if (payloads.isEmpty()) {
                R(holder, false);
                super.onBindViewHolder(holder, i16, payloads);
                return;
            }
            R(holder, true);
            ArrayList arrayList = this.f20413i;
            if (i16 < arrayList.size()) {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                A(holder, i16, (w) obj);
            } else {
                if (i16 >= v() + arrayList.size()) {
                    Object obj2 = this.f20414m.get(i16 - (arrayList.size() + v()));
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    y(holder, i16, (w) obj2);
                    return;
                }
                F(holder, i16 - arrayList.size(), payloads);
            }
        } catch (Exception e16) {
            throw new RuntimeException(e16.getMessage() + '\n' + (g0(e16, holder, i16, payloads) + " crashActivity=" + holder.itemView.getContext().getClass().getName()), e16);
        }
    }
}
