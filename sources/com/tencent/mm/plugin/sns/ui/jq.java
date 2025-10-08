package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class jq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f159602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159603b;

    public jq(SnsTimeLineUI snsTimeLineUI, String str) {
        this.f159603b = snsTimeLineUI;
        this.f159602a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$26");
        Void r66 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$26");
        fy3.z zVarM6 = SnsTimeLineUI.M6(this.f159603b);
        if (zVarM6 != null) {
            zVarM6.k().x(this.f159602a);
            zVarM6.k().p();
            zVarM6.a2("");
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$26");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$26");
        return r66;
    }
}
