package ml3;

import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.cfv;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        h item = (h) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ((TextView) holder.itemView.findViewById(R.id.io6)).setText(item.f305798f);
    }
}
