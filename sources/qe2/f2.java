package qe2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.qr1;
import wq4.tr1;
import wq4.x24;
import wq4.xr1;
import wq4.zr1;

/* loaded from: classes.dex */
public final class f2 extends c75.r {

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.lottery.history.n f336153e;

    /* renamed from: f */
    public int f336154f;

    public f2(com.tencent.mm.plugin.finder.lottery.history.n presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f336153e = presenter;
    }

    @Override // c75.r
    public int e() {
        return R.layout.atu;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        xr1 xr1Var;
        x24 x24Var;
        sf2.y2 item = (sf2.y2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.f20435i = item;
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarL = p1Var.l();
        qr1 qr1Var = item.f355685d;
        oe2.w wVar = new oe2.w(qr1Var.getString(2), null, 2, null);
        View viewN = holder.n(R.id.isp);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarL.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        TextView textView = (TextView) holder.n(R.id.iss);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        boolean z17 = true;
        String string = qr1Var.getString(1);
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        String string2 = qr1Var.getString(6);
        if (string2 == null || string2.length() == 0) {
            ((TextView) holder.n(R.id.isq)).setVisibility(8);
        } else {
            ((TextView) holder.n(R.id.isq)).setText(qr1Var.getString(6));
            ((TextView) holder.n(R.id.isq)).setVisibility(0);
        }
        View viewN2 = holder.n(R.id.mld);
        com.tencent.mm.plugin.finder.lottery.history.n nVar = this.f336153e;
        int i18 = (!nVar.f113933h || nVar.f113934i) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setOnClickListener(new d2(item, holder, this));
        if (viewN2.getVisibility() == 0 && this.f336154f == 0) {
            TextView textView2 = (TextView) holder.n(R.id.g03);
            this.f336154f = Math.max(context.getResources().getDimensionPixelOffset(R.dimen.d7), ((int) textView2.getPaint().measureText(textView2.getText().toString())) + context.getResources().getDimensionPixelOffset(R.dimen.cz));
        }
        ((TextView) holder.n(R.id.iss)).setPadding(0, 0, this.f336154f, 0);
        ((TextView) holder.n(R.id.isq)).setPadding(0, 0, this.f336154f, 0);
        View viewN3 = holder.n(R.id.q39);
        zr1 zr1Var = (zr1) qr1Var.getCustom(7);
        int i19 = zr1Var != null && zr1Var.getBoolean(1) ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i19));
        Collections.reverse(arrayList2);
        ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = (RecyclerView) holder.n(R.id.q6y);
        zr1 zr1Var2 = (zr1) qr1Var.getCustom(7);
        LinkedList list2 = zr1Var2 != null ? zr1Var2.getList(0) : null;
        BaseFeedLoader baseFeedLoader = nVar.f115637d;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader");
        tr1 tr1Var = ((FinderLiveLotteryListLoader) baseFeedLoader).f101631m;
        List list3 = (tr1Var == null || (xr1Var = (xr1) tr1Var.getCustom(14)) == null || (x24Var = (x24) xr1Var.getCustom(2)) == null) ? null : x24Var.getList(1);
        if (list3 == null) {
            list3 = ph5.p0.f327427d;
        }
        if (list2 != null && !list2.isEmpty()) {
            z17 = false;
        }
        if (z17) {
            recyclerView.setVisibility(8);
            return;
        }
        recyclerView.setVisibility(0);
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        c2 c2Var = adapter instanceof c2 ? (c2) adapter : null;
        if (c2Var != null) {
            List listA = te2.t2.f364068e.a(list2, list3);
            ArrayList arrayList3 = (ArrayList) c2Var.f336105d;
            arrayList3.clear();
            arrayList3.addAll(listA);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        oj.o0(((TextView) holder.n(R.id.g03)).getPaint(), 0.8f);
        View viewN = holder.n(R.id.mld);
        viewN.post(new e2(viewN));
        RecyclerView recyclerView2 = (RecyclerView) holder.n(R.id.q6y);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView2.setAdapter(new c2());
    }
}
