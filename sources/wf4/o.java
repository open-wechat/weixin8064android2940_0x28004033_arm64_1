package wf4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class o extends c2 {

    /* renamed from: d */
    public final Context f391699d;

    /* renamed from: e */
    public final List f391700e;

    /* renamed from: f */
    public String f391701f;

    /* renamed from: g */
    public l f391702g;

    public o(Context context, List data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f391699d = context;
        this.f391700e = data;
        this.f391701f = "";
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f391700e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (getItemCount() <= i16) {
            m2.e("MicroMsg.WalletLedgerDayCellAdapter", "itemCount:" + getItemCount() + " is small than " + i16, null);
            return;
        }
        uf4.u uVar = (uf4.u) this.f391700e.get(i16);
        if (holder instanceof m) {
            m mVar = (m) holder;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(mVar.f391684f, uVar.f372699b, 0.1f);
            mVar.f391685g.setText(com.tencent.mm.wallet_core.ui.r1.C(uVar.f372699b, this.f391701f));
            mVar.f391686h.setText(com.tencent.mm.wallet_core.ui.r1.E(uVar.f372700c));
            if (i16 == r3.size() - 1) {
                View view = mVar.f391687i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerDayCellAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerDayCellAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = mVar.f391687i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerDayCellAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerDayCellAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            mVar.f391682d.setOnClickListener(new n(this, holder, i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddy, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new m(viewInflate);
    }
}
