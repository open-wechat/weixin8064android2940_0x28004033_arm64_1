package fl3;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class h extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45406cf0;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        g item = (g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ((TextView) holder.itemView.findViewById(R.id.odf)).setText(item.f231365e);
    }
}
