package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes8.dex */
public class AppBrandCloseTaskView extends AppBrandBaseTaskView {
    public AppBrandCloseTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public void a() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.dv8, (ViewGroup) null);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        ((FrameLayout) viewInflate.findViewById(R.id.sd9)).setOnClickListener(new e(this));
        ((LinearLayout) viewInflate.findViewById(R.id.sda)).setOnClickListener(new f(this));
    }

    public AppBrandCloseTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
