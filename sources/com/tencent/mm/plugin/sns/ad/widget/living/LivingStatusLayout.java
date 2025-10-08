package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import pw3.l0;

/* loaded from: classes.dex */
public class LivingStatusLayout extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f153880d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f153881e;

    public LivingStatusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        super.onFinishInflate();
        try {
            this.f153880d = (TextView) findViewById(R.id.f39394kd);
            this.f153880d.setTextSize(0, l0.D(R.dimen.a_f));
            this.f153881e = (ImageView) findViewById(R.id.f39393kc);
            this.f153881e.setImageDrawable(gk.e(getContext(), R.raw.sns_ad_finder_live_logo, -1));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
    }

    public void setLiveStatus(int i16) {
        String string;
        int i17;
        SnsMethodCalculate.markStartTimeMs("setLiveStatus", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        SnsMethodCalculate.markStartTimeMs("getStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        int i18 = i16 & 127;
        if (i18 == 3) {
            string = getContext().getString(R.string.j7r);
            SnsMethodCalculate.markEndTimeMs("getStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        } else if (i18 == 1) {
            string = getContext().getString(R.string.j7s);
            SnsMethodCalculate.markEndTimeMs("getStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        } else if (i18 == 2) {
            string = getContext().getString(R.string.j7q);
            SnsMethodCalculate.markEndTimeMs("getStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        } else {
            SnsMethodCalculate.markEndTimeMs("getStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
            string = "";
        }
        this.f153880d.setText(string);
        m2.j("LivingStatusLayout", "setLiveStatus, status=" + i16 + ", text=" + string, null);
        SnsMethodCalculate.markStartTimeMs("getStatusBackgroundResourceId", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
        if (i18 == 2 || i18 == 1) {
            SnsMethodCalculate.markEndTimeMs("getStatusBackgroundResourceId", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
            i17 = R.drawable.f37547bf;
        } else {
            SnsMethodCalculate.markEndTimeMs("getStatusBackgroundResourceId", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
            i17 = R.drawable.f37548bg;
        }
        setBackgroundResource(i17);
        SnsMethodCalculate.markEndTimeMs("setLiveStatus", "com.tencent.mm.plugin.sns.ad.widget.living.LivingStatusLayout");
    }

    public LivingStatusLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
