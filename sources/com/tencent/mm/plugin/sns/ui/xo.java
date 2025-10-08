package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class xo implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTagDetailUI f161693d;

    public xo(SnsTagDetailUI snsTagDetailUI) {
        this.f161693d = snsTagDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$1");
        this.f161693d.R6();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$1");
    }
}
