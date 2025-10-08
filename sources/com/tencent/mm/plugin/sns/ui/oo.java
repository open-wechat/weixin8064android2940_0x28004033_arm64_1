package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class oo implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ SnsStrangerCommentDetailUI f160146d;

    public oo(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f160146d = snsStrangerCommentDetailUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$5");
        com.tencent.mm.plugin.sns.model.l4.sd().post(new no(this));
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$5");
    }
}
