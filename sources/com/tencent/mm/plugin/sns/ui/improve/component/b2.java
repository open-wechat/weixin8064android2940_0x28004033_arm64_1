package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoFooterHeight;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsWsFoldInputUIC f158966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        super(0);
        this.f158966d = snsWsFoldInputUIC;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentFooter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentFooter$2");
        SnsCommentFooter snsCommentFooter = (SnsCommentFooter) this.f158966d.findViewById(R.id.c76);
        snsCommentFooter.setEnlargeEmoticonSmileyHeight(qy1.d.g().c(new RCSnsCmtEmoFooterHeight()) == 1);
        SnsMethodCalculate.markStartTimeMs("access$initComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markStartTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        snsCommentFooter.setAfterEditAction(null);
        SnsMethodCalculate.markEndTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("access$initComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentFooter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentFooter$2");
        return snsCommentFooter;
    }
}
