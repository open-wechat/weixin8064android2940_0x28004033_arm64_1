package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoFooterHeight;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ImproveInputUIC improveInputUIC) {
        super(0);
        this.f159099d = improveInputUIC;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentFooter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentFooter$2");
        SnsCommentFooter snsCommentFooter = (SnsCommentFooter) this.f159099d.findViewById(R.id.c76);
        snsCommentFooter.setEnlargeEmoticonSmileyHeight(qy1.d.g().c(new RCSnsCmtEmoFooterHeight()) == 1);
        SnsMethodCalculate.markStartTimeMs("access$initComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markStartTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        snsCommentFooter.setAfterEditAction(null);
        SnsMethodCalculate.markEndTimeMs("initComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markEndTimeMs("access$initComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentFooter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentFooter$2");
        return snsCommentFooter;
    }
}
