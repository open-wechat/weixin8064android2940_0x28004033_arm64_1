package uy3;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class f implements ViewStub.OnInflateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f376919a;

    public f(h hVar) {
        this.f376919a = hVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        SnsMethodCalculate.markStartTimeMs("onInflate", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback$initSnsMsgUIStopRemindTips$1");
        SnsMethodCalculate.markStartTimeMs("access$setInflatedTipsUI$p", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback");
        h hVar = this.f376919a;
        hVar.f376923c = true;
        SnsMethodCalculate.markEndTimeMs("access$setInflatedTipsUI$p", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback");
        String str = hVar.f376922b;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback");
        m2.j(str, "initSnsMsgUIStopRemindTips onInflate callback", null);
        SnsMethodCalculate.markEndTimeMs("onInflate", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindPreCheckCallback$initSnsMsgUIStopRemindTips$1");
    }
}
