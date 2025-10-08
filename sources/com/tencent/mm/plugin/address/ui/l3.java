package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public class l3 extends m3 {
    @Override // com.tencent.mm.plugin.address.ui.m3, android.view.View.OnClickListener
    public void onClick(View view) {
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.sb9);
        WeImageView weImageView2 = (WeImageView) view.findViewById(R.id.ptv);
        if (weImageView.getVisibility() == 0) {
            weImageView.performClick();
        }
        if (weImageView2.getVisibility() == 0) {
            weImageView2.performClick();
        }
    }
}
