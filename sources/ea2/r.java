package ea2;

import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public class r extends i {
    @Override // ea2.i, c75.r
    public int e() {
        return R.layout.f44935am5;
    }

    @Override // ea2.i, c75.r
    /* renamed from: n */
    public void h(s0 holder, ga2.f item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.f39084bx);
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) holder.itemView.findViewById(R.id.a3k);
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }
}
