package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.cedit.api.MMCustomEditText;

/* loaded from: classes12.dex */
public class SnsCustomEditText extends MMCustomEditText {
    public static final /* synthetic */ int O2 = 0;
    public final Context K2;
    public int L2;
    public boolean M2;
    public int N2;

    public SnsCustomEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L2 = 0;
        this.M2 = false;
        this.N2 = 0;
        this.K2 = context;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        addTextChangedListener(new hg(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.MMCustomEditText, com.tencent.mm.ui.widget.cedit.api.PasterEditTextCompact, com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public boolean b0(int i16) {
        SnsMethodCalculate.markStartTimeMs("onTextContextMenuItem", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        if (i16 == 16908322) {
            this.M2 = true;
        }
        boolean zB0 = super.b0(i16);
        SnsMethodCalculate.markEndTimeMs("onTextContextMenuItem", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        return zB0;
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.PasterEditTextCompact, d55.g
    public int getPasterLen() {
        SnsMethodCalculate.markStartTimeMs("getPasterLen", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        int i16 = this.L2;
        SnsMethodCalculate.markEndTimeMs("getPasterLen", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        return i16;
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.MMCustomEditText, d55.g
    public d55.g getRealEditText() {
        return this;
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.MMCustomEditText, d55.g
    public void setPasterLen(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPasterLen", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
        this.L2 = i16;
        SnsMethodCalculate.markEndTimeMs("setPasterLen", "com.tencent.mm.plugin.sns.ui.SnsCustomEditText");
    }
}
