package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f159452a;

    public k(n nVar) {
        this.f159452a = nVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
        n nVar = this.f159452a;
        nVar.f159344h.f160248f.O(n.G(nVar));
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$3");
        return null;
    }
}
