package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k0 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ SnsInfo f159453a;

    public k0(o0 o0Var, SnsInfo snsInfo) {
        this.f159453a = snsInfo;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$1");
        long j16 = this.f159453a.localid;
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$1");
        return j16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$1");
        if (z16) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).vb(false, this.f159453a.field_snsId, "", r13.localid, true, false);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$1");
    }
}
