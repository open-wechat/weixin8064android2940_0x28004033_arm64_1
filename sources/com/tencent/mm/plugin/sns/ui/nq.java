package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI.AnonymousClass3 f160041a;

    public nq(SnsTimeLineUI.AnonymousClass3 anonymousClass3) {
        this.f160041a = anonymousClass3;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3$1");
        Void r56 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3$1");
        fy3.z zVarM6 = SnsTimeLineUI.M6(SnsTimeLineUI.this);
        if (zVarM6 != null) {
            zVarM6.k().v();
            zVarM6.a2("");
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3$1");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3$1");
        return r56;
    }
}
