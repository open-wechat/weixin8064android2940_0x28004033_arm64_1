package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class da extends TextView {
    public da(fa faVar, Context context) {
        super(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iB = is4.a.b(getContext(), 5);
        layoutParams.setMargins(0, iB, 0, iB);
        setLayoutParams(layoutParams);
        setTextSize(1, 12.0f);
        setTextColor(getContext().getResources().getColor(R.color.jj));
    }
}
