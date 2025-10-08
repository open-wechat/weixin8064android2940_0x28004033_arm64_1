package com.tencent.mm.ui.applet;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.VerticalScrollBar;

/* loaded from: classes12.dex */
public class StrokeScrollBar extends VerticalScrollBar {
    public StrokeScrollBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.base.VerticalScrollBar
    public void c() {
        this.f186110f = new String[18];
        int i16 = 0;
        while (true) {
            String[] strArr = this.f186110f;
            if (i16 >= strArr.length) {
                this.f186108d = 2.0f;
                this.f186109e = 79;
                return;
            } else {
                strArr[i16] = Integer.toString(i16 + 3) + "\u5283";
                i16++;
            }
        }
    }

    @Override // com.tencent.mm.ui.base.VerticalScrollBar
    public int getToastLayoutId() {
        return R.layout.cnb;
    }
}
