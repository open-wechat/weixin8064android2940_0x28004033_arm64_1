package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class vl implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xl f160828d;

    public vl(xl xlVar) {
        this.f160828d = xlVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$6$1");
        xl xlVar = this.f160828d;
        SnsOnlineVideoActivity snsOnlineVideoActivity = xlVar.f161691d;
        int i17 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$2102", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        snsOnlineVideoActivity.H = true;
        SnsMethodCalculate.markEndTimeMs("access$2102", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        xlVar.f161691d.c7();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$6$1");
    }
}
