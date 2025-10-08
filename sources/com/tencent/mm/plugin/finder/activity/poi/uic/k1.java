package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class k1 extends a22.a {
    public k1(boolean z16, String str) {
        super(-1, str, z16, 0, 1);
    }

    @Override // po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        View viewFindViewById;
        super.c(viewGroup);
        TextView textView = this.f329215j;
        if (textView != null) {
            textView.setTextSize(1, 14.0f);
        }
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.nv5)) == null) {
            return;
        }
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
    }
}
