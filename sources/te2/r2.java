package te2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class r2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f364053d;

    /* renamed from: e, reason: collision with root package name */
    public di5.p f364054e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f364053d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        List list;
        p2 holder = (p2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$LotteryViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$LotteryViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.f0 f0Var = null;
        b bVar = (!(i16 >= 0 && i16 < getItemCount()) || (list = this.f364053d) == null) ? null : (b) list.get(i16);
        WeImageView weImageView = holder.f364037f;
        TextView textView = holder.f364035d;
        TextView textView2 = holder.f364036e;
        if (bVar != null) {
            textView.setText(bVar.f363865a);
            weImageView.setVisibility(bVar.f363869e ? 0 : 8);
            if (bVar.f363868d) {
                holder.itemView.setEnabled(true);
                String str = bVar.f363866b;
                if (str != null && str.length() != 0) {
                    z = false;
                }
                if (z) {
                    textView2.setVisibility(8);
                    textView2.setText("");
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(str);
                }
                textView.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.f35552f5));
            } else {
                holder.itemView.setEnabled(false);
                textView2.setVisibility(0);
                textView.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_5));
                String string = bVar.f363872h;
                if (string.length() == 0) {
                    string = holder.itemView.getContext().getResources().getString(R.string.f47521dp3, bVar.f363865a);
                }
                textView2.setText(string);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            holder.itemView.setEnabled(false);
            textView.setText("");
            textView2.setText("");
            weImageView.setVisibility(8);
            View view2 = holder.itemView;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$LotteryViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$LotteryViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        holder.itemView.setOnClickListener(new q2(this, bVar, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.f44995au0, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new p2(viewInflate);
    }
}
