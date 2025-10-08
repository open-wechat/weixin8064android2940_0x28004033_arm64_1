package gq;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class y extends c2 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final dq.h f255291d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f255292e;

    /* renamed from: f, reason: collision with root package name */
    public j0 f255293f;

    public y(dq.h hVar) {
        this.f255291d = hVar;
        this.f255292e = new ArrayList();
    }

    public void A(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        ArrayList arrayList = this.f255292e;
        arrayList.clear();
        arrayList.addAll(items);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f255292e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        dq.u0 u0VarW = w(i16);
        if (u0VarW != null) {
            return u0VarW.f215402a;
        }
        return 0;
    }

    public final void v(int i16, dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f255292e.add(i16, item);
    }

    public dq.u0 w(int i16) {
        return (dq.u0) ph5.n0.Y(this.f255292e, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(r0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f255292e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.h((dq.u0) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public r0 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        SparseArray sparseArray = dq.c0.f215315a;
        dq.b0 b0Var = (dq.b0) dq.c0.f215315a.get(i16);
        if (b0Var != null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bmg, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new lb4.c(viewInflate, ((lb4.d) b0Var).f297389a);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        dq.h hVar = this.f255291d;
        switch (i16) {
            case 1:
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.f44832a73, parent, false);
                kotlin.jvm.internal.o.d(viewInflate2);
                return new a1(viewInflate2, this.f255293f);
            case 2:
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.f44834a75, parent, false);
                kotlin.jvm.internal.o.d(viewInflate3);
                return new i1(viewInflate3, this.f255293f, hVar);
            case 3:
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.co8, parent, false);
                kotlin.jvm.internal.o.d(viewInflate4);
                return new c0(viewInflate4, this.f255293f);
            case 4:
                View viewInflate5 = layoutInflaterFrom.inflate(R.layout.f44829a70, parent, false);
                kotlin.jvm.internal.o.d(viewInflate5);
                return new d0(viewInflate5, this.f255293f);
            case 5:
                View viewInflate6 = layoutInflaterFrom.inflate(R.layout.co9, parent, false);
                kotlin.jvm.internal.o.d(viewInflate6);
                return new r0(viewInflate6, this.f255293f);
            case 6:
                View viewInflate7 = layoutInflaterFrom.inflate(R.layout.a6z, parent, false);
                kotlin.jvm.internal.o.d(viewInflate7);
                return new d(viewInflate7, this.f255293f);
            case 7:
                View viewInflate8 = layoutInflaterFrom.inflate(R.layout.a6x, parent, false);
                kotlin.jvm.internal.o.d(viewInflate8);
                return new b(viewInflate8, this.f255293f);
            case 8:
                View viewInflate9 = layoutInflaterFrom.inflate(R.layout.f44831a72, parent, false);
                kotlin.jvm.internal.o.d(viewInflate9);
                return new g(viewInflate9, this.f255293f);
            case 9:
                View viewInflate10 = layoutInflaterFrom.inflate(R.layout.f44833a74, parent, false);
                kotlin.jvm.internal.o.d(viewInflate10);
                return new i0(viewInflate10, this.f255293f);
            case 10:
                return new dq.y(parent, this.f255293f, hVar);
            default:
                View viewInflate11 = layoutInflaterFrom.inflate(R.layout.a6y, parent, false);
                kotlin.jvm.internal.o.d(viewInflate11);
                return new b0(viewInflate11, this.f255293f);
        }
    }

    public /* synthetic */ y(dq.h hVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : hVar);
    }
}
