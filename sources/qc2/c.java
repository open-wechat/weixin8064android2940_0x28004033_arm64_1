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
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;
import java.util.List;

/* loaded from: classes3.dex */
public final class c extends c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCustomGiftTagView f335447d;

    public c(FinderLiveCustomGiftTagView finderLiveCustomGiftTagView) {
        this.f335447d = finderLiveCustomGiftTagView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f335447d.f108722h;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f3e);
        FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = this.f335447d;
        List list = finderLiveCustomGiftTagView.f108722h;
        textView.setText(list != null ? (String) list.get(i16) : null);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        lq1.a.h(itemView, "live_gift_tab");
        if (i16 == finderLiveCustomGiftTagView.selectedTabIndex) {
            View view = holder.itemView;
            Context context = finderLiveCustomGiftTagView.f108719e;
            if (context == null) {
                kotlin.jvm.internal.o.o("mContext");
                throw null;
            }
            view.setBackground(context.getDrawable(R.drawable.a41));
            textView.setTextColor(Color.parseColor("#CCFFFFFF"));
        } else {
            holder.itemView.setBackground(null);
            textView.setTextColor(Color.parseColor("#80FFFFFF"));
        }
        holder.itemView.setOnClickListener(new b(finderLiveCustomGiftTagView, i16, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = this.f335447d;
        View viewInflate = LayoutInflater.from(finderLiveCustomGiftTagView.getContext()).inflate(R.layout.as_, parent, false);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
        return new a(finderLiveCustomGiftTagView, viewInflate);
    }
}
