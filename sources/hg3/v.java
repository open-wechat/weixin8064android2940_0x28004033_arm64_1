package hg3;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes9.dex */
public final class v extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.a18;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        w item = (w) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ang);
        if (textView != null) {
            textView.setText(item.f261514d.f415286f);
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.anh);
        if (weImageView == null) {
            return;
        }
        weImageView.setVisibility(i17 == 0 ? 0 : 8);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }
}
