package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x0 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ SnsInfo f159519a;

    public x0(b1 b1Var, SnsInfo snsInfo) {
        this.f159519a = snsInfo;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$3");
        long j16 = this.f159519a.localid;
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$3");
        return j16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$3");
        if (z16) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).vb(false, this.f159519a.field_snsId, "", r13.localid, false, false);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$3");
    }
}
