package fa2;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class c extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e4w;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.b item = (ga2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f7623i = true;
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.t0f);
        if (textView != null) {
            textView.setText(textView.getContext().getResources().getString(R.string.nl6, Integer.valueOf(item.f236957h)));
        }
    }
}
