package fq4;

import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b extends xm.c {
    @Override // c75.r
    public int e() {
        return R.layout.ebk;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        xm.d item = (xm.d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.odf);
        if (textView != null) {
            z60.i.f442042a.a(textView, ((yn4.a) item.f424775d).getScene(), true);
        }
    }
}
