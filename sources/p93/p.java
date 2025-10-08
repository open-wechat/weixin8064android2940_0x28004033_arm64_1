package p93;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes9.dex */
public final class p extends i {
    public p(n93.a aVar) {
        super(R.layout.bxn, aVar);
    }

    @Override // p93.i, c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        ((ImageView) holder.itemView.findViewById(R.id.jvb)).setImageDrawable(null);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.itemView.findViewById(R.id.crp);
        roundCornerImageView.setVisibility(0);
        roundCornerImageView.setImageResource(R.raw.float_ball_icon_topstory_default);
    }

    @Override // p93.i, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }

    @Override // p93.i
    public String n(Context context, m93.a item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        return context.getResources().getString(R.string.gvg);
    }
}
