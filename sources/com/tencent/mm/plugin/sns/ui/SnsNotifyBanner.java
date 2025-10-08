package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class SnsNotifyBanner extends RelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f157533f = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f157534d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f157535e;

    public SnsNotifyBanner(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsNotifyBanner");
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.csw, (ViewGroup) this, true);
        this.f157534d = viewInflate;
        this.f157535e = (TextView) viewInflate.findViewById(R.id.n6p);
        ((ImageView) this.f157534d.findViewById(R.id.n6o)).setOnClickListener(new dl(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsNotifyBanner");
    }

    public void setOnClickNotify(fl flVar) {
        SnsMethodCalculate.markStartTimeMs("setOnClickNotify", "com.tencent.mm.plugin.sns.ui.SnsNotifyBanner");
        this.f157535e.setOnClickListener(new el(this));
        SnsMethodCalculate.markEndTimeMs("setOnClickNotify", "com.tencent.mm.plugin.sns.ui.SnsNotifyBanner");
    }

    public SnsNotifyBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
