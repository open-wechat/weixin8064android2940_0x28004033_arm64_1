package bz3;

import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import ph5.c1;

/* loaded from: classes4.dex */
public final class o implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18794a;

    public o(ImproveHeaderUIC improveHeaderUIC) {
        this.f18794a = improveHeaderUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$initMsgNotifyReport$1");
        ImproveHeaderUIC improveHeaderUIC = this.f18794a;
        Map mapJ = c1.j(new oh5.l("message_num", Integer.valueOf(ImproveHeaderUIC.access$getMsgNotifyNum$p(improveHeaderUIC))), new oh5.l("show_username", ImproveHeaderUIC.access$getUsrNotifyName$p(improveHeaderUIC)));
        SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$initMsgNotifyReport$1");
        return mapJ;
    }
}
