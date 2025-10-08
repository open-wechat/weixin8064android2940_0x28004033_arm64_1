package com.tencent.mm.plugin.collect.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMPullDownView;
import is4.a;

/* loaded from: classes7.dex */
public class CollectPullDownView extends MMPullDownView {
    public CollectPullDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.base.MMPullDownView
    public void g() {
        Context context = this.f185946y;
        View viewInflate = View.inflate(context, R.layout.f44745z4, null);
        View viewInflate2 = View.inflate(context, R.layout.f44745z4, null);
        addView(viewInflate, 0, new FrameLayout.LayoutParams(-1, a.b(context, 48)));
        addView(viewInflate2, new FrameLayout.LayoutParams(-1, a.b(context, 48)));
    }

    public void setLoadDataEnd(boolean z16) {
        this.f185939r = z16;
    }

    public CollectPullDownView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
