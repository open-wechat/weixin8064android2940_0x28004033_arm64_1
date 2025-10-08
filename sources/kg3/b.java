package kg3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.b5;
import wq4.d5;
import wq4.e5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final b5 f289176d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f289177e;

    /* renamed from: f, reason: collision with root package name */
    public final ig3.j f289178f;

    /* renamed from: g, reason: collision with root package name */
    public final int f289179g;

    /* renamed from: h, reason: collision with root package name */
    public final ig3.f f289180h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f289181i;

    public b(b5 baseInfo, ArrayList dataList, ig3.j outAdapter, int i16, ig3.f itemStatus, boolean z16) {
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        this.f289176d = baseInfo;
        this.f289177e = dataList;
        this.f289178f = outAdapter;
        this.f289179g = i16;
        this.f289180h = itemStatus;
        this.f289181i = z16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f289177e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((c) this.f289177e.get(i16)).f289195a.f289360d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = holder instanceof a;
        ig3.f itemStatus = this.f289180h;
        ArrayList arrayList = this.f289177e;
        if (z16) {
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ((a) holder).h((c) obj, i16, itemStatus, this.f289181i);
        } else if ((holder instanceof e) && ((c) arrayList.get(i16)).f289197c != null) {
            e eVar = (e) holder;
            h5 h5Var = ((c) arrayList.get(i16)).f289197c;
            kotlin.jvm.internal.o.d(h5Var);
            kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
            String string = eVar.f289223e.getResources().getString(R.string.am6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(h5Var.f400534i.f397930e.size() - 3)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ((TextView) eVar.itemView.findViewById(R.id.dy_)).setText(str);
            eVar.itemView.setOnClickListener(new d(h5Var, eVar));
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dyu);
        if (arrayList.size() == 1) {
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(v(16), v(4), v(16), v(20));
            }
        } else if (i16 == 0) {
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(v(16), v(4), v(16), v(16));
            }
        } else {
            if (i16 != arrayList.size() - 1 || viewFindViewById == null) {
                return;
            }
            viewFindViewById.setPadding(v(16), v(16), v(16), v(20));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        t0 t0Var = t0.f289348e;
        b5 b5Var = this.f289176d;
        ig3.j jVar = this.f289178f;
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0m, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new r0(viewInflate, jVar, b5Var);
        }
        t0 t0Var2 = t0.f289348e;
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0l, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new q0(viewInflate2, jVar, b5Var);
        }
        t0 t0Var3 = t0.f289348e;
        if (i16 == 7) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0i, parent, false);
            kotlin.jvm.internal.o.d(viewInflate3);
            return new p0(viewInflate3, jVar, b5Var);
        }
        t0 t0Var4 = t0.f289348e;
        if (i16 == 3) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0n, parent, false);
            kotlin.jvm.internal.o.d(viewInflate4);
            return new u0(viewInflate4, jVar, b5Var);
        }
        t0 t0Var5 = t0.f289348e;
        if (i16 == 5) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0p, parent, false);
            kotlin.jvm.internal.o.d(viewInflate5);
            return new y0(viewInflate5, jVar, b5Var);
        }
        t0 t0Var6 = t0.f289348e;
        if (i16 == 4) {
            View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0q, parent, false);
            kotlin.jvm.internal.o.d(viewInflate6);
            return new z0(viewInflate6, jVar, b5Var);
        }
        t0 t0Var7 = t0.f289348e;
        if (i16 == 6) {
            View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0r, parent, false);
            kotlin.jvm.internal.o.d(viewInflate7);
            return new b1(viewInflate7, jVar, b5Var);
        }
        t0 t0Var8 = t0.f289348e;
        if (i16 == 8) {
            View viewInflate8 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0o, parent, false);
            kotlin.jvm.internal.o.d(viewInflate8);
            return new x0(viewInflate8, jVar, b5Var);
        }
        t0 t0Var9 = t0.f289348e;
        if (i16 == 9) {
            View viewInflate9 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dnn, parent, false);
            kotlin.jvm.internal.o.d(viewInflate9);
            return new s0(viewInflate9, jVar, b5Var);
        }
        t0 t0Var10 = t0.f289348e;
        if (i16 == 99) {
            View viewInflate10 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0h, parent, false);
            kotlin.jvm.internal.o.d(viewInflate10);
            return new e(viewInflate10, jVar, this.f289179g);
        }
        t0 t0Var11 = t0.f289348e;
        if (i16 == 10) {
            View viewInflate11 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dpt, parent, false);
            kotlin.jvm.internal.o.d(viewInflate11);
            return new c1(viewInflate11, jVar, b5Var);
        }
        View viewInflate12 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a0n, parent, false);
        kotlin.jvm.internal.o.d(viewInflate12);
        return new u0(viewInflate12, jVar, b5Var);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 holder) {
        h5 h5Var;
        LinkedList linkedList;
        d5 d5Var;
        LinkedList linkedList2;
        d5 d5Var2;
        LinkedList linkedList3;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition < 0 || adapterPosition >= this.f289177e.size() || (h5Var = ((c) this.f289177e.get(adapterPosition)).f289197c) == null) {
            return;
        }
        e5 e5Var = h5Var.f400534i;
        if (((e5Var == null || (linkedList3 = e5Var.f397930e) == null) ? 0 : linkedList3.size()) > 0) {
            ig3.d dVar = this.f289178f.f269977t;
            if (((HashSet) dVar.f269922a).contains(dVar.a(h5Var.f400534i.f397929d.f395306d, Integer.valueOf(adapterPosition)))) {
                return;
            }
            e5 e5Var2 = h5Var.f400534i;
            Long lValueOf = null;
            lValueOf = null;
            lValueOf = null;
            String str = (e5Var2 == null || (linkedList2 = e5Var2.f397930e) == null || (d5Var2 = (d5) linkedList2.get(0)) == null) ? null : d5Var2.f397105h;
            if (this.f289181i) {
                Long lValueOf2 = Long.valueOf(h5Var.f400529d.f405388d);
                e5 e5Var3 = h5Var.f400534i;
                if (e5Var3 != null && (linkedList = e5Var3.f397930e) != null && (d5Var = (d5) linkedList.get(0)) != null) {
                    lValueOf = Long.valueOf(d5Var.f397104g);
                }
                Long l16 = lValueOf;
                ig3.f fVar = this.f289180h;
                ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, str, fVar == ig3.f.f269928h ? 2L : fVar == ig3.f.f269927g ? 3L : (fVar == ig3.f.f269926f || fVar == ig3.f.f269929i) ? 1L : 0L, lValueOf2, l16, 101L), 100L);
            } else {
                String strH1 = this.f289178f.f269966f.h1();
                ig3.j jVar = this.f289178f;
                long j16 = jVar.f269967g;
                Context context = jVar.f269964d;
                fg3.g.e(strH1, 107, j16, context instanceof Activity ? ((Activity) context).getIntent() : null, 0, str);
            }
            ig3.d dVar2 = this.f289178f.f269977t;
            ((HashSet) dVar2.f269922a).add(dVar2.a(h5Var.f400534i.f397929d.f395306d, Integer.valueOf(adapterPosition)));
        }
    }

    public final int v(int i16) {
        return is4.a.b(this.f289178f.f269964d, i16);
    }
}
