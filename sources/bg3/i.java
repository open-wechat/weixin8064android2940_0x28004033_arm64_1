package bg3;

import android.content.res.Resources;
import android.widget.LinearLayout;
import android.widget.TextView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes.dex */
public final class i extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44795e14;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        a item = (a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.ta_);
        linearLayout.setVisibility(8);
        int dimensionPixelSize = linearLayout.getResources().getDimensionPixelSize(item.f15676e);
        SnsMethodCalculate.markStartTimeMs("setPadding_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        linearLayout.setPadding(linearLayout.getPaddingLeft(), dimensionPixelSize, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        SnsMethodCalculate.markEndTimeMs("setPadding_top", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        ((TextView) linearLayout.findViewById(R.id.cd6)).setVisibility(8);
        linearLayout.setVisibility(0);
    }
}
