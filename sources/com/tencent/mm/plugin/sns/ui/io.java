package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class io implements yf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f159332a;

    public io(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f159332a = snsStrangerCommentDetailUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yf
    public void a(ny3.a aVar) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$11");
        int i16 = SnsStrangerCommentDetailUI.f157636z;
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f159332a;
        snsStrangerCommentDetailUI.f157651v = true;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsInfo snsInfo = snsStrangerCommentDetailUI.f157645p;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("sendTextComment", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        if (aVar.f()) {
            com.tencent.mm.plugin.sns.model.d6.p(snsStrangerCommentDetailUI.f157648s, 3, aVar, snsInfo, snsStrangerCommentDetailUI.f157652w);
            SnsMethodCalculate.markEndTimeMs("sendTextComment", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsStrangerCommentDetailUI", "sendTextComment contentData is not valid", null);
            SnsMethodCalculate.markEndTimeMs("sendTextComment", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$11");
    }
}
