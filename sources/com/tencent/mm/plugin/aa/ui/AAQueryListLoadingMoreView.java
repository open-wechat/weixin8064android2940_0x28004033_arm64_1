package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes.dex */
public class AAQueryListLoadingMoreView extends LinearLayout {
    public AAQueryListLoadingMoreView(Context context) {
        super(context);
        ad.b(context).inflate(R.layout.a_, (ViewGroup) this, true);
    }

    public AAQueryListLoadingMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ad.b(context).inflate(R.layout.a_, (ViewGroup) this, true);
    }

    public AAQueryListLoadingMoreView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        ad.b(context).inflate(R.layout.a_, (ViewGroup) this, true);
    }
}
