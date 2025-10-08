package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class ClassifyHeader extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f156519d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f156520e;

    public ClassifyHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }

    public final void a(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ClassifyHeader");
        this.f156519d = context;
        View viewInflate = View.inflate(context, R.layout.f44722yk, this);
        this.f156520e = (TextView) viewInflate.findViewById(R.id.gyf);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ClassifyHeader");
    }

    public void setDesc(String str) {
        SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.ui.ClassifyHeader");
        this.f156520e.setText(str + "");
        SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.ui.ClassifyHeader");
    }

    public ClassifyHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}
