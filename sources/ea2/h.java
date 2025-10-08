package ea2;

import android.content.Context;
import android.graphics.Color;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public class h extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.am6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.c item = (ga2.c) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.nzh);
        if (textView != null) {
            qa2.k kVar = qa2.k.f334070d;
            qa2.k kVar2 = item.f236962d;
            Context context = holder.f20431e;
            if (kVar2 == kVar) {
                textView.setText(context.getResources().getString(R.string.eg8));
                textView.setTextColor(context.getResources().getColor(R.color.f35931px));
            } else {
                textView.setText(context.getResources().getString(R.string.eg7));
                textView.setTextColor(Color.parseColor("#6467F0"));
            }
        }
    }
}
