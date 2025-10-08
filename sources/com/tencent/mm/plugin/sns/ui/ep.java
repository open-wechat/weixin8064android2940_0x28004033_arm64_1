package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class ep implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTagDetailUI f158487d;

    public ep(SnsTagDetailUI snsTagDetailUI) {
        this.f158487d = snsTagDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$7");
        this.f158487d.finish();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$7");
    }
}
