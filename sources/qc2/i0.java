package qc2;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveGiftTagView;
import com.tencent.mm.ui.sj;
import java.util.List;
import ph5.c1;

/* loaded from: classes3.dex */
public final class i0 extends c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveGiftTagView f335485d;

    public i0(FinderLiveGiftTagView finderLiveGiftTagView) {
        this.f335485d = finderLiveGiftTagView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f335485d.f108729g;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        String str;
        g0 holder = (g0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f3e);
        FinderLiveGiftTagView finderLiveGiftTagView = this.f335485d;
        List list = finderLiveGiftTagView.f108729g;
        textView.setText(list != null ? (String) list.get(i16) : null);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        lq1.a.h(itemView, "live_gift_tab");
        if (i16 == finderLiveGiftTagView.selectedTabIndex) {
            View view = holder.itemView;
            Context context = finderLiveGiftTagView.f108726d;
            if (context == null) {
                kotlin.jvm.internal.o.o("mContext");
                throw null;
            }
            view.setBackground(context.getDrawable(R.drawable.a41));
            textView.setTextColor(Color.parseColor("#CCFFFFFF"));
            sj.a(textView);
            if (i16 != finderLiveGiftTagView.f108731i) {
                lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
                View view2 = holder.itemView;
                oh5.l[] lVarArr = new oh5.l[2];
                lVarArr[0] = new oh5.l("tab_type_page", Integer.valueOf(i16 + 1));
                List list2 = finderLiveGiftTagView.f108729g;
                if (list2 == null || (str = (String) list2.get(i16)) == null) {
                    str = "";
                }
                lVarArr[1] = new oh5.l("tab_type_name", str);
                ((kq1.a) vVar).hc("view_exp", view2, c1.j(lVarArr), 25561);
                finderLiveGiftTagView.f108731i = i16;
            }
        } else {
            holder.itemView.setBackground(null);
            textView.setTextColor(Color.parseColor("#55FFFFFF"));
            sj.c(textView);
        }
        if (finderLiveGiftTagView.f108734o) {
            holder.itemView.setBackground(null);
            textView.setPadding(textView.getPaddingLeft(), 0, textView.getPaddingRight(), 0);
        }
        holder.itemView.setOnClickListener(new h0(finderLiveGiftTagView, i16, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderLiveGiftTagView finderLiveGiftTagView = this.f335485d;
        View viewInflate = LayoutInflater.from(finderLiveGiftTagView.getContext()).inflate(R.layout.as_, parent, false);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
        return new g0(finderLiveGiftTagView, viewInflate);
    }
}
