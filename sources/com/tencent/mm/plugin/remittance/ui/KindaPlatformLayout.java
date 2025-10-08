package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class KindaPlatformLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final u8 f147780d;

    public KindaPlatformLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f147780d = new u8();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z16, i16, i17, i18, i19);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8 u8Var = this.f147780d;
        u8Var.f148671b += jCurrentTimeMillis2;
        com.tencent.mm.sdk.platformtools.m2.j("KindaPlatformLayout", "testandroid root layout out %s %s", Long.valueOf(jCurrentTimeMillis2), u8Var.a());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onMeasure(i16, i17);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8 u8Var = this.f147780d;
        u8Var.f148670a += jCurrentTimeMillis2;
        com.tencent.mm.sdk.platformtools.m2.j("KindaPlatformLayout", "testandroid root measure out %s %s", Long.valueOf(jCurrentTimeMillis2), u8Var.a());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public KindaPlatformLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f147780d = new u8();
    }
}
