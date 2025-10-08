package lz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class p implements x90.s {

    /* renamed from: a */
    public final /* synthetic */ ImproveItemFooter f301564a;

    /* renamed from: b */
    public final /* synthetic */ nz3.p f301565b;

    public p(ImproveItemFooter improveItemFooter, nz3.p pVar) {
        this.f301564a = improveItemFooter;
        this.f301565b = pVar;
    }

    @Override // x90.s
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadItemErrorTipView$4");
        nz3.p pVar = this.f301565b;
        String strConcat = "click urlLinks ".concat(pVar.c1());
        int i16 = ImproveItemFooter.f159172v;
        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        this.f301564a.g("MicroMsg.Improve.ItemFooter", strConcat);
        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        if (pVar.isSecurityNeedVerifyDieItem()) {
            SnsInfo currentInfo = pVar.g1();
            SnsMethodCalculate.markStartTimeMs("setCurrentSecuritySnsInfo", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
            kotlin.jvm.internal.o.g(currentInfo, "currentInfo");
            m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "setCurrentSecuritySnsInfo >> " + currentInfo.getLocalid(), null);
            az3.c.f10472b = currentInfo;
            az3.c.f10474d = false;
            SnsMethodCalculate.markEndTimeMs("setCurrentSecuritySnsInfo", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadItemErrorTipView$4");
    }
}
