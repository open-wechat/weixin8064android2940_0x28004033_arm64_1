package p93;

import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes9.dex */
public final class c extends i {
    public c(n93.a aVar) {
        super(R.layout.bxn, aVar);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        String string = item.f303648d.E0().getString(5);
        if (string != null) {
            vu0.a.b().g(string, (ImageView) holder.n(R.id.jvb));
        }
    }
}
