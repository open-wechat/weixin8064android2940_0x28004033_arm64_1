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
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class r0 extends c2 {

    /* renamed from: d */
    public final Context f391716d;

    /* renamed from: e */
    public final List f391717e;

    /* renamed from: f */
    public int f391718f;

    /* renamed from: g */
    public String f391719g;

    /* renamed from: h */
    public String f391720h;

    /* renamed from: i */
    public int f391721i;

    /* renamed from: m */
    public int f391722m;

    /* renamed from: n */
    public int f391723n;

    /* renamed from: o */
    public long f391724o;

    /* renamed from: p */
    public View f391725p;

    /* renamed from: q */
    public l0 f391726q;

    /* renamed from: r */
    public z1 f391727r;

    public r0(Context context, List data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f391716d = context;
        this.f391717e = data;
        this.f391719g = "";
        this.f391720h = "";
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f391717e.size() + 3;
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
        String strR;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (getItemCount() <= i16) {
            m2.e("MicroMsg.WalletLedgerPersonAdapter", "itemCount:" + getItemCount() + " is small than " + i16, null);
            return;
        }
        boolean z16 = holder instanceof n0;
        Context context = this.f391716d;
        if (z16) {
            n0 n0Var = (n0) holder;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(n0Var.f391695e, this.f391720h, 0.1f);
            String strC = com.tencent.mm.wallet_core.ui.r1.C(this.f391720h, this.f391719g);
            if (this.f391721i > 0) {
                strR = com.tencent.mm.wallet_core.ui.r1.t(System.currentTimeMillis()) / 10000 == this.f391721i / 10000 ? com.tencent.mm.wallet_core.ui.r1.s(context.getString(R.string.fc2), this.f391721i) : com.tencent.mm.wallet_core.ui.r1.s(context.getString(R.string.fcl), this.f391721i);
            } else if (this.f391723n % 100 > 31) {
                strR = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.ld_), com.tencent.mm.wallet_core.ui.r1.f(this.f391722m));
            } else {
                String strR2 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(this.f391722m));
                String strR3 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(this.f391723n));
                if (this.f391722m / 10000 == this.f391723n / 10000) {
                    strR3 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fc2), com.tencent.mm.wallet_core.ui.r1.f(this.f391723n));
                }
                strR = strR2 + '-' + strR3;
            }
            long j16 = this.f391724o;
            TextView textView = n0Var.f391696f;
            if (j16 > 0) {
                textView.setText(context.getString(R.string.lh7, strR, strC));
            } else {
                textView.setText(context.getString(R.string.lh8, strR, strC));
            }
            n0Var.f391697g.setText(com.tencent.mm.wallet_core.ui.r1.E(this.f391724o));
            return;
        }
        if (holder instanceof p0) {
            if (this.f391724o > 0) {
                ((p0) holder).f391710e.setText(context.getString(R.string.lhg));
                return;
            } else {
                ((p0) holder).f391710e.setText(context.getString(R.string.lhi));
                return;
            }
        }
        if (holder instanceof m0) {
            TextView textView2 = ((m0) holder).f391689e;
            this.f391725p = textView2;
            com.tencent.mm.wallet_core.ui.r1.d(textView2);
            int i17 = this.f391718f;
            if (i17 == 1) {
                textView2.setText(context.getString(R.string.lh5));
            } else if (i17 != 2) {
                textView2.setText(context.getString(R.string.lo_));
            } else {
                textView2.setText(context.getString(R.string.lo9));
            }
            z1 z1Var = this.f391727r;
            if (z1Var == null) {
                textView2.setVisibility(8);
                return;
            } else {
                textView2.setOnClickListener(z1Var);
                textView2.setVisibility(0);
                return;
            }
        }
        if (holder instanceof o0) {
            int i18 = i16 - 2;
            List list = this.f391717e;
            if (i18 >= list.size() || i18 < 0) {
                m2.e("MicroMsg.WalletLedgerPersonAdapter", "position:" + i16 + "-2 is >=  " + list.size() + " || < 0", null);
                return;
            }
            uf4.u uVar = (uf4.u) list.get(i18);
            String strC2 = com.tencent.mm.wallet_core.ui.r1.C(uVar.f372699b, this.f391719g);
            String string = context.getString(uf4.p.f372672f.c(uVar.f372702e));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (this.f391724o > 0) {
                ((o0) holder).f391704e.setText(context.getString(R.string.lh9, string, strC2));
            } else {
                ((o0) holder).f391704e.setText(context.getString(R.string.lh_, string, strC2));
            }
            o0 o0Var = (o0) holder;
            o0Var.f391705f.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.ley), uVar.f372701d));
            o0Var.f391706g.setText(com.tencent.mm.wallet_core.ui.r1.E(uVar.f372700c));
            if (i16 == getItemCount() - 2) {
                View view = o0Var.f391707h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = o0Var.f391707h;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.f391726q != null) {
                o0Var.f391703d.setOnClickListener(new q0(holder, this));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.de9, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new n0(viewInflate);
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.de_, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new p0(viewInflate2);
        }
        if (i16 == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.deb, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new o0(viewInflate3);
        }
        if (i16 != 4) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.deb, parent, false);
            kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
            return new o0(viewInflate4);
        }
        View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R.layout.de8, parent, false);
        kotlin.jvm.internal.o.f(viewInflate5, "inflate(...)");
        return new m0(viewInflate5);
    }
}
