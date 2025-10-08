package com.tencent.mm.plugin.sns.abtest;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;

/* loaded from: classes4.dex */
public class NotInterestMenu extends LinearLayout {

    /* renamed from: f */
    public static final int[] f152807f = {R.string.jaq, R.string.jao, R.string.jap};

    /* renamed from: d */
    public ListView f152808d;

    /* renamed from: e */
    public final Context f152809e;

    public NotInterestMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f152809e = null;
        this.f152809e = context;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        ad.b(context).inflate(R.layout.c83, this);
        ListView listView = (ListView) findViewById(R.id.kdw);
        this.f152808d = listView;
        listView.setAdapter((ListAdapter) new d(this));
        this.f152808d.setOnItemClickListener(new b(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
    }

    public void setOnClickMenuListener(e eVar) {
        SnsMethodCalculate.markStartTimeMs("setOnClickMenuListener", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("setOnClickMenuListener", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
    }

    public void setOnSelectMenuItemListener(f fVar) {
        SnsMethodCalculate.markStartTimeMs("setOnSelectMenuItemListener", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("setOnSelectMenuItemListener", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
    }

    public void setSnsInfo(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
    }
}
