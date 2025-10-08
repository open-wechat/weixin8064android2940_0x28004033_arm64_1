package fl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes.dex */
public final class z5 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.cg7;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        x5 item = (x5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View view = holder.itemView;
        ((TextView) view.findViewById(R.id.hc6)).setText(item.f231519d);
        ((WeImageView) view.findViewById(R.id.icon_tv)).setImageResource(item.f231521f);
        ((TextView) view.findViewById(R.id.odf)).setText(item.f231522g);
    }
}
