package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class qs extends us {
    @Override // com.tencent.mm.plugin.finder.convert.us, c75.r
    public int e() {
        return R.layout.b7i;
    }

    @Override // com.tencent.mm.plugin.finder.convert.us, c75.r
    /* renamed from: p */
    public void h(c75.s0 holder, nj2.c item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        View viewN = holder.n(R.id.l_n);
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            if (item.f311861f == item.f311862g - 1) {
                marginLayoutParams2.leftMargin = 0;
            } else {
                marginLayoutParams2.leftMargin = holder.f20431e.getResources().getDimensionPixelOffset(R.dimen.f36479bz);
            }
            marginLayoutParams = marginLayoutParams2;
        }
        viewN.setLayoutParams(marginLayoutParams);
    }
}
