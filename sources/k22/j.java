package k22;

import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e6h;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.e item = (l22.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        layoutParams.width = qg.a(holder.f20431e).f196354a;
        holder.itemView.setLayoutParams(layoutParams);
    }
}
