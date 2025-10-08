package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x0 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f161613d;

    /* renamed from: e, reason: collision with root package name */
    public int f161614e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f161615f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f161616g;

    public x0(Context context) {
        super(context);
        this.f161613d = 0;
        this.f161614e = 6;
        this.f161615f = context;
        setOrientation(1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        SnsMethodCalculate.markStartTimeMs("addView", "com.tencent.mm.plugin.sns.ui.AutoLayout");
        if (this.f161613d % this.f161614e == 0) {
            LinearLayout linearLayout = new LinearLayout(this.f161615f);
            this.f161616g = linearLayout;
            linearLayout.setOrientation(0);
            this.f161616g.addView(view);
            super.addView(this.f161616g);
        } else {
            this.f161616g.addView(view);
        }
        this.f161613d++;
        SnsMethodCalculate.markEndTimeMs("addView", "com.tencent.mm.plugin.sns.ui.AutoLayout");
    }

    public void setLineMaxCounte(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLineMaxCounte", "com.tencent.mm.plugin.sns.ui.AutoLayout");
        if (i16 > 0) {
            this.f161614e = i16;
        }
        SnsMethodCalculate.markEndTimeMs("setLineMaxCounte", "com.tencent.mm.plugin.sns.ui.AutoLayout");
    }
}
