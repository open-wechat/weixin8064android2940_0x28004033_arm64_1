package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.x2c.X2CLinearLayout;

/* loaded from: classes4.dex */
public class SnsTranslateResultView extends X2CLinearLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final int f157746n = Color.parseColor("#19000000");

    /* renamed from: d, reason: collision with root package name */
    public TextView f157747d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f157748e;

    /* renamed from: f, reason: collision with root package name */
    public View f157749f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f157750g;

    /* renamed from: h, reason: collision with root package name */
    public int f157751h;

    /* renamed from: i, reason: collision with root package name */
    public float f157752i;

    /* renamed from: m, reason: collision with root package name */
    public int f157753m;

    public SnsTranslateResultView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157751h = -1;
        this.f157752i = -1.0f;
        this.f157753m = -1;
        e();
    }

    public void d(com.tencent.mm.plugin.sns.model.r6 r6Var, int i16, String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        this.f157751h = i16;
        SnsMethodCalculate.markStartTimeMs("updateTranslateReusltSizeAndColor", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        float f16 = this.f157752i;
        if (f16 == -1.0f && this.f157753m == -1) {
            int i17 = this.f157751h;
            if (i17 == 2) {
                this.f157748e.setTextSize(1, is4.a.q(getContext()) * 14.0f);
            } else if (i17 == 1) {
                this.f157748e.setTextSize(1, is4.a.q(getContext()) * 15.0f);
            }
        } else {
            this.f157748e.setTextSize(this.f157753m, f16);
        }
        int i18 = this.f157751h;
        if (i18 == 2) {
            this.f157748e.setTextColor(getContext().getResources().getColor(R.color.a6k));
        } else if (i18 == 1) {
            this.f157748e.setTextColor(getContext().getResources().getColor(R.color.a6m));
        }
        SnsMethodCalculate.markEndTimeMs("updateTranslateReusltSizeAndColor", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f157748e.setText(R.string.jgm);
        } else {
            this.f157748e.setText(str);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(this.f157748e, 2);
        }
        this.f157748e.setCompoundDrawables(null, null, null, null);
        if (z16 && eo.h.c(11)) {
            com.tencent.mm.ui.tools.f4.b(this.f157748e, new at(this, r6Var));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            this.f157747d.setText(R.string.b6e);
        } else {
            this.f157747d.setText(str2);
        }
        this.f157747d.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        LayoutInflater.from(getContext()).inflate(R.layout.d2c, this);
        this.f157747d = (TextView) findViewById(R.id.nc6);
        this.f157748e = (TextView) findViewById(R.id.nc7);
        this.f157749f = findViewById(R.id.ojf);
        Drawable drawable = getResources().getDrawable(R.drawable.bng);
        this.f157750g = drawable;
        drawable.setBounds(0, 0, (int) (this.f157748e.getTextSize() * 0.8f), (int) (this.f157748e.getTextSize() * 0.8f));
        this.f157750g.setColorFilter(f157746n, PorterDuff.Mode.SRC_IN);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
    }

    public TextView getResultTextView() {
        SnsMethodCalculate.markStartTimeMs("getResultTextView", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        TextView textView = this.f157748e;
        SnsMethodCalculate.markEndTimeMs("getResultTextView", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        return textView;
    }

    public View getSplitlineView() {
        SnsMethodCalculate.markStartTimeMs("getSplitlineView", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        View view = this.f157749f;
        SnsMethodCalculate.markEndTimeMs("getSplitlineView", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        return view;
    }

    public void i(int i16, float f16) {
        SnsMethodCalculate.markStartTimeMs("setResultTextSize", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        this.f157748e.setTextSize(i16, f16);
        this.f157752i = f16;
        this.f157753m = i16;
        SnsMethodCalculate.markEndTimeMs("setResultTextSize", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
    }

    public void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        this.f157748e.setCompoundDrawables(this.f157750g, null, null, null);
        this.f157748e.setCompoundDrawablePadding(is4.a.b(getContext(), 3));
        this.f157748e.setText(R.string.jgo);
        com.tencent.mm.ui.tools.f4.b(this.f157748e, null);
        this.f157747d.setVisibility(4);
        this.f157751h = i16;
        this.f157748e.setTextSize(0, this.f157747d.getTextSize());
        this.f157748e.setTextColor(getContext().getResources().getColor(R.color.a6l));
        SnsMethodCalculate.markEndTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
    }

    public void setResultTextSize(float f16) {
        SnsMethodCalculate.markStartTimeMs("setResultTextSize", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
        this.f157748e.setTextSize(0, f16);
        this.f157752i = f16;
        this.f157753m = 0;
        SnsMethodCalculate.markEndTimeMs("setResultTextSize", "com.tencent.mm.plugin.sns.ui.SnsTranslateResultView");
    }

    public SnsTranslateResultView(Context context) {
        super(context);
        this.f157751h = -1;
        this.f157752i = -1.0f;
        this.f157753m = -1;
        e();
    }

    public SnsTranslateResultView(Context context, boolean z16) {
        super(context);
        this.f157751h = -1;
        this.f157752i = -1.0f;
        this.f157753m = -1;
        if (z16) {
            return;
        }
        e();
    }
}
