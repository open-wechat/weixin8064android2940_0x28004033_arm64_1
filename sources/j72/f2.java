package j72;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.o00;

/* loaded from: classes2.dex */
public final class f2 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.br_;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        WeImageView weImageView;
        WeImageView weImageView2;
        int i18;
        int i19;
        d2 item = (d2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.f40389bu0);
        String str = item.f278151h;
        if (textView != null) {
            textView.setText(str);
        }
        View viewN = holder.n(R.id.agx);
        View viewN2 = holder.n(R.id.f42777lc4);
        WeImageView weImageView3 = (WeImageView) holder.n(R.id.mkk);
        WeImageView weImageView4 = (WeImageView) holder.n(R.id.m1w);
        TextView textView2 = (TextView) holder.n(R.id.m1t);
        viewN.setBackgroundResource(R.drawable.cjg);
        ld2.d2.f(viewN, 12, 8);
        if (item.f278149f) {
            weImageView3.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(0);
            if (item.f278148e) {
                weImageView4.setVisibility(0);
                ld2.d2.e(textView2, 13);
                if (textView != null) {
                    ld2.d2.e(textView, 13);
                }
                i18 = 8;
                ld2.d2.f(viewN2, 11, 8);
                i19 = 3;
            } else {
                i18 = 8;
                weImageView4.setVisibility(8);
                i19 = 3;
                ld2.d2.e(textView2, 3);
                if (textView != null) {
                    ld2.d2.e(textView, 3);
                }
                ld2.d2.f(viewN2, 12, 8);
            }
            o00 o00Var = item.f278147d;
            textView2.setText(holder.f20431e.getString(R.string.ds6, String.valueOf(o00Var.getInteger(i19))));
            if (item.f278150g > 0) {
                float integer = o00Var.getInteger(i19) / item.f278150g;
                m2.j("Finder.VoteConvert", "item pos:" + i16 + ' ' + str + ", progress:" + integer + ", count:" + o00Var.getInteger(i19) + ", total:" + item.f278150g, null);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(i18));
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                holder.itemView.post(new e2(holder.f20430d, viewN, integer, viewN2, this, i16, item));
                weImageView2 = weImageView3;
                weImageView = weImageView4;
            } else {
                weImageView2 = weImageView3;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(i18));
                Collections.reverse(arrayList3);
                weImageView = weImageView4;
                ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m2.j("Finder.VoteConvert", "item pos:" + i16 + ' ' + str + ", totalCount invalid: " + item.f278150g, null);
            }
        } else {
            weImageView = weImageView4;
            weImageView2 = weImageView3;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/VoteChoice;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(8);
            textView2.setVisibility(8);
            if (item.f278148e) {
                weImageView2.setVisibility(0);
                ld2.d2.f(viewN, 11, 8);
                if (textView != null) {
                    ld2.d2.e(textView, 13);
                }
            } else {
                weImageView2.setVisibility(8);
                ld2.d2.f(viewN, 12, 8);
                if (textView != null) {
                    ld2.d2.e(textView, 3);
                }
            }
        }
        if (weImageView2 != null) {
            ld2.d2.c(weImageView2, 13);
        }
        if (weImageView != null) {
            ld2.d2.c(weImageView, 13);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.f40389bu0);
        if (textView != null) {
            sj.a(textView);
        }
    }
}
