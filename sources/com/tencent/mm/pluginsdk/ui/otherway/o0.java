package com.tencent.mm.pluginsdk.ui.otherway;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes6.dex */
public final class o0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f44863e21;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Integer num;
        u data = (u) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        super.h(holder, data, i16, i17, z16, list);
        com.tencent.mm.pluginsdk.model.m0 m0Var = data.f180581g;
        if (m0Var != null && (num = m0Var.f179078d) != null) {
            int iIntValue = num.intValue();
            WeImageView weImageView = (WeImageView) holder.n(R.id.h6y);
            if (weImageView != null) {
                weImageView.setImageResource(iIntValue);
            }
        }
        TextView textView = (TextView) holder.n(R.id.odf);
        if (textView == null) {
            return;
        }
        textView.setText(data.a());
    }
}
