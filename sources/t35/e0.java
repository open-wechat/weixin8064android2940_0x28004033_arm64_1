package t35;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.storage.aa;
import com.tencent.mm.ui.anim.content.AnimTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.s1;
import wk5.i0;
import x35.f0;

/* loaded from: classes7.dex */
public final class e0 extends c {

    /* renamed from: h */
    public static WeakReference f360666h;

    /* renamed from: e */
    public final nx4.c f360667e;

    /* renamed from: f */
    public final com.tencent.mm.ui.tipsbar.d f360668f;

    /* renamed from: g */
    public final v35.c0 f360669g;

    public e0(nx4.c ui6, com.tencent.mm.ui.tipsbar.d shareData, v35.c0 processor) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(shareData, "shareData");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360667e = ui6;
        this.f360668f = shareData;
        this.f360669g = processor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.s4;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        u35.n item = (u35.n) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.omd);
        View viewN = holder.n(R.id.b03);
        AnimTextView animTextView = (AnimTextView) holder.n(R.id.ole);
        f0 f0Var = (f0) n0.c(f0.class);
        aa aaVar = item.f369731u;
        String strGa = f0Var.ga(aaVar.y0(), aaVar.F0().f409744i);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strGa);
        sb6.append(": ");
        String MsgSummary = aaVar.F0().f409743h;
        kotlin.jvm.internal.o.f(MsgSummary, "MsgSummary");
        sb6.append(i0.s(MsgSummary, '\n', ' ', false, 4, null));
        textView.setText(sb6.toString());
        boolean zC = s1.C(this.f360667e.v(), tf1.a.a());
        if (zC) {
            animTextView.setVisibility(0);
        } else {
            animTextView.setVisibility(8);
        }
        com.tencent.mm.ui.tipsbar.d dVar = this.f360668f;
        if (dVar.a()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/TopMsgTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/TopMsgTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            animTextView.setVisibility(8);
        }
        kotlin.jvm.internal.o.d(animTextView);
        p(animTextView, false);
        animTextView.setOnClickListener(new b0(this, animTextView, holder, item));
        holder.itemView.setOnClickListener(new c0(this, animTextView, item, holder));
        if (zC) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            itemView.setOnLongClickListener(null);
        } else {
            View itemView2 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            n(itemView2, i16, dVar, new d0(item));
        }
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void p(AnimTextView animTextView, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animTextView, "<this>");
        if (q(animTextView)) {
            String string = animTextView.getContext().getResources().getString(R.string.jz_);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int color = animTextView.getContext().getResources().getColor(R.color.a5);
            animTextView.tText = string;
            animTextView.tTextColor = color;
            animTextView.tPaddingLeft = 0;
            animTextView.tPaddingRight = 0;
            animTextView.tBackgroundRes = R.drawable.afm;
            animTextView.tBackgroundShow = false;
            animTextView.tDuration = 200L;
            animTextView.f(z16);
            animTextView.setTag(Boolean.FALSE);
        }
        r(animTextView);
    }

    public final boolean q(AnimTextView animTextView) {
        kotlin.jvm.internal.o.g(animTextView, "<this>");
        Object tag = animTextView.getTag();
        return kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE);
    }

    public final void r(AnimTextView animTextView) {
        kotlin.jvm.internal.o.g(animTextView, "<this>");
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(animTextView, q(animTextView) ? "group_msg_set_top_bar_remove_confirm" : "group_msg_set_top_bar_remove");
        aVar.ae(animTextView, 8, 26356);
    }
}
