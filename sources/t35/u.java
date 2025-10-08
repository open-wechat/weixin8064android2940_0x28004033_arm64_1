package t35;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.anim.content.AnimTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class u extends c {

    /* renamed from: e, reason: collision with root package name */
    public final nx4.c f360715e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.tipsbar.d f360716f;

    /* renamed from: g, reason: collision with root package name */
    public final v35.s f360717g;

    public u(nx4.c ui6, com.tencent.mm.ui.tipsbar.d shareData, v35.s processor) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(shareData, "shareData");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360715e = ui6;
        this.f360716f = shareData;
        this.f360717g = processor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44496s4;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        u35.h item = (u35.h) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.omd);
        View viewN = holder.n(R.id.f40189b03);
        AnimTextView animTextView = (AnimTextView) holder.n(R.id.ole);
        textView.setText(item.f369721u.f399373e);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/convert/PayPluginTopMsgTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/PayPluginTopMsgTipBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/ui/tipsbar/convert/PayPluginTopMsgTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/PayPluginTopMsgTipBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        animTextView.setVisibility(8);
        holder.itemView.setOnClickListener(new s(item, this, holder));
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        n(itemView, i16, this.f360716f, new t(this, item));
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
