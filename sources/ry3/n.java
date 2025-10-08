package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n implements av3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f350742a;

    public n(p pVar) {
        this.f350742a = pVar;
    }

    @Override // av3.a
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$videoCallbackHelper$1");
        SnsMethodCalculate.markStartTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        p pVar = this.f350742a;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        boolean z16 = pVar.C;
        SnsMethodCalculate.markEndTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        boolean z17 = !z16;
        SnsMethodCalculate.markEndTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$videoCallbackHelper$1");
        return z17;
    }
}
