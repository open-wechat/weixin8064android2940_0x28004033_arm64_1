package com.tencent.mm.plugin.sns.ad.improve.base.item;

import android.content.Context;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import nr3.d0;
import vr3.p;
import vr3.r;
import vr3.s;

/* loaded from: classes4.dex */
public abstract class c extends b {
    public d0 A;
    public ViewStub B;

    /* renamed from: y */
    public LinearLayout f152992y;

    /* renamed from: z */
    public ViewStub f152993z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, r baseDataProvider, p baseActionProvider, s baseLayoutProvider) {
        super(context, baseDataProvider, baseActionProvider, baseLayoutProvider);
        o.g(context, "context");
        o.g(baseDataProvider, "baseDataProvider");
        o.g(baseActionProvider, "baseActionProvider");
        o.g(baseLayoutProvider, "baseLayoutProvider");
        a();
    }

    public final ViewStub getMComplianceManagementViewStub() {
        SnsMethodCalculate.markStartTimeMs("getMComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        ViewStub viewStub = this.f152993z;
        SnsMethodCalculate.markEndTimeMs("getMComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        return viewStub;
    }

    public final LinearLayout getMSubContentContainer() {
        SnsMethodCalculate.markStartTimeMs("getMSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        LinearLayout linearLayout = this.f152992y;
        SnsMethodCalculate.markEndTimeMs("getMSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        return linearLayout;
    }

    public final void setMComplianceManagementViewStub(ViewStub viewStub) {
        SnsMethodCalculate.markStartTimeMs("setMComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        this.f152993z = viewStub;
        SnsMethodCalculate.markEndTimeMs("setMComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
    }

    public final void setMSubContentContainer(LinearLayout linearLayout) {
        SnsMethodCalculate.markStartTimeMs("setMSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
        this.f152992y = linearLayout;
        SnsMethodCalculate.markEndTimeMs("setMSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
    }
}
