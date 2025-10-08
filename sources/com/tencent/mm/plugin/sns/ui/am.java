package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class am implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ bm f158029d;

    public am(bm bmVar) {
        this.f158029d = bmVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8$2");
        if (!fz3.d.f234378a.r()) {
            bm bmVar = this.f158029d;
            SnsOnlineVideoActivity snsOnlineVideoActivity = bmVar.f158233e;
            int i17 = SnsOnlineVideoActivity.f157536t1;
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            LinearLayout linearLayout = snsOnlineVideoActivity.S;
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            linearLayout.setBackground(is4.a.i(bmVar.f158233e.getContext(), R.drawable.d3r));
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$8$2");
    }
}
