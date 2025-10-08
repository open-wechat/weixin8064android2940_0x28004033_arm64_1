package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class bq implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final w4 f158237a;

    /* renamed from: b, reason: collision with root package name */
    public final int f158238b;

    public bq(w4 w4Var, int i16) {
        this.f158237a = null;
        this.f158237a = w4Var;
        this.f158238b = i16;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
        if (z16) {
            rg0.j1.i();
            if (rg0.j1.b().m()) {
                com.tencent.mm.plugin.sns.model.l4.sd().post(new aq(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
    }
}
