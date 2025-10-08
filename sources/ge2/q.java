package ge2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes3.dex */
public final class q extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.auc;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        r item = (r) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.agj);
        weImageView.setImageResource(item.f237773f);
        weImageView.setIconColor(item.f237775h ? 0 : holder.f20431e.getResources().getColor(R.color.FG_0));
        weImageView.setAlpha(item.f237774g ? 0.3f : 1.0f);
        ((TextView) holder.itemView.findViewById(R.id.jfc)).setText(item.f237772e);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
