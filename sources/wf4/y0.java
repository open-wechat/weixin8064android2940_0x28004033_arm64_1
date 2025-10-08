package wf4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class y0 extends c2 {

    /* renamed from: d */
    public final Context f391766d;

    /* renamed from: e */
    public List f391767e;

    /* renamed from: f */
    public String f391768f;

    /* renamed from: g */
    public String f391769g;

    /* renamed from: h */
    public int f391770h;

    /* renamed from: i */
    public int f391771i;

    /* renamed from: m */
    public int f391772m;

    /* renamed from: n */
    public long f391773n;

    /* renamed from: o */
    public long f391774o;

    /* renamed from: p */
    public int f391775p;

    /* renamed from: q */
    public z1 f391776q;

    /* renamed from: r */
    public z1 f391777r;

    /* renamed from: s */
    public s0 f391778s;

    public y0(Context context, List data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f391766d = context;
        this.f391767e = data;
        this.f391768f = "";
        this.f391769g = "";
        this.f391770h = 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f391767e.size() + 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 1;
        }
        if (i16 == 1) {
            return 2;
        }
        return i16 == getItemCount() - 1 ? 4 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (getItemCount() <= i16) {
            m2.e("MicroMsg.WalletLedgerPersonDetailAdapter", "itemCount:" + getItemCount() + " is small than " + i16, null);
            return;
        }
        boolean z16 = holder instanceof u0;
        Context context = this.f391766d;
        if (z16) {
            u0 u0Var = (u0) holder;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(u0Var.f391749e, this.f391769g, 0.1f);
            u0Var.f391750f.setText(context.getString(R.string.lh6, com.tencent.mm.wallet_core.ui.r1.C(this.f391769g, this.f391768f)));
            TextView textView = u0Var.f391751g;
            textView.setVisibility(8);
            if (d3.E4(this.f391768f)) {
                textView.setVisibility(0);
                textView.setText(context.getString(R.string.lgz, com.tencent.mm.wallet_core.ui.r1.C(this.f391768f, "")));
                return;
            }
            return;
        }
        if (holder instanceof w0) {
            z1 z1Var = this.f391776q;
            if (z1Var != null) {
                ((w0) holder).f391760f.setOnClickListener(z1Var);
            }
            w0 w0Var = (w0) holder;
            w0Var.f391759e.setText(context.getString(uf4.p.f372672f.c(this.f391775p)));
            w0Var.f391761g.a(this.f391777r);
            u uVar = w0Var.f391761g;
            uVar.f391736c = this.f391770h;
            uVar.b(this.f391771i, this.f391772m, this.f391773n, this.f391774o);
            return;
        }
        if (holder instanceof t0) {
            ((t0) holder).f391733e.setVisibility(8);
            return;
        }
        if (holder instanceof v0) {
            int i17 = i16 - 2;
            if (i17 >= this.f391767e.size() || i17 < 0) {
                m2.e("MicroMsg.WalletLedgerPersonDetailAdapter", "position:" + i16 + "-2 is >=  " + this.f391767e.size() + " || < 0", null);
                return;
            }
            uf4.u uVar2 = (uf4.u) this.f391767e.get(i17);
            String strC = com.tencent.mm.wallet_core.ui.r1.C(uVar2.f372699b, this.f391768f);
            String string = context.getString(uf4.p.f372672f.c(uVar2.f372702e));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (uVar2.f372700c > 0) {
                ((v0) holder).f391753e.setText(context.getString(R.string.lh9, string, strC));
            } else {
                ((v0) holder).f391753e.setText(context.getString(R.string.lh_, string, strC));
            }
            v0 v0Var = (v0) holder;
            v0Var.f391754f.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.ley), uVar2.f372701d));
            String strE = com.tencent.mm.wallet_core.ui.r1.E(uVar2.f372700c);
            TextView textView2 = v0Var.f391755g;
            textView2.setText(strE);
            if (uVar2.f372700c > 0) {
                textView2.setTextColor(context.getResources().getColor(R.color.ao));
            } else {
                textView2.setTextColor(context.getResources().getColor(R.color.FG_0));
            }
            if (i16 == getItemCount() - 2) {
                View view = v0Var.f391756h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = v0Var.f391756h;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.f391778s != null) {
                v0Var.f391752d.setOnClickListener(new x0(holder, this));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.de5, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new u0(viewInflate);
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.de6, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new w0(viewInflate2);
        }
        if (i16 == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.deb, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new v0(viewInflate3);
        }
        if (i16 != 4) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.deb, parent, false);
            kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
            return new v0(viewInflate4);
        }
        View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R.layout.de8, parent, false);
        kotlin.jvm.internal.o.f(viewInflate5, "inflate(...)");
        return new t0(viewInflate5);
    }
}
