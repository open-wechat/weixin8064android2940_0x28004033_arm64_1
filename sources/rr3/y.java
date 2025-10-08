package rr3;

import com.tencent.mm.autogen.events.SnsAdEggCanvasEvent;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wu;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f348848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdEggCanvasEvent f348849e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, SnsAdEggCanvasEvent snsAdEggCanvasEvent) {
        super(0);
        this.f348848d = zVar;
        this.f348849e = snsAdEggCanvasEvent;
    }

    @Override // di5.a
    public Object invoke() {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("access$handleEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        z zVar = this.f348848d;
        zVar.getClass();
        SnsMethodCalculate.markStartTimeMs("handleEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        SnsAdEggCanvasEvent snsAdEggCanvasEvent = this.f348849e;
        int i16 = snsAdEggCanvasEvent.f52130g.f214500a;
        SnsInfo snsInfo = zVar.f348854e;
        String str = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.eggCanvasPageId;
        StringBuilder sb6 = new StringBuilder("onEvent, eventType=");
        sb6.append(i16);
        sb6.append(", event.pageId=");
        wu wuVar = snsAdEggCanvasEvent.f52130g;
        sb6.append(wuVar.f214501b);
        sb6.append(", adPageId=");
        sb6.append(str);
        m2.j("TimelineRandomPickLayoutCtrl", sb6.toString(), null);
        if (zVar.f348856g == null) {
            m2.e("TimelineRandomPickLayoutCtrl", "onEvent RandomPickCardAdInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("handleEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        } else {
            if (kotlin.jvm.internal.o.b(str, wuVar.f214501b)) {
                o0 o0Var = zVar.f348861l;
                if (i16 == 1) {
                    o0Var.l();
                    o0Var.m();
                    zVar.f348857h = true;
                } else if (i16 == 2) {
                    o0Var.i();
                    o0Var.d();
                    o0Var.l();
                    zVar.f348857h = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("handleEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        }
        SnsMethodCalculate.markEndTimeMs("access$handleEvent", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1$callback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$startListenEggCanvasEvent$1$1$callback$1");
        return f0Var;
    }
}
