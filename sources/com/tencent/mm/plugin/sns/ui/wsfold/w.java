package com.tencent.mm.plugin.sns.ui.wsfold;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUIV3 f161592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3) {
        super(0);
        this.f161592d = snsWsFoldDetailUIV3;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$dataUIC$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$dataUIC$2");
        AppCompatActivity context = this.f161592d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        v vVar = (v) d05.z.f207384a.a(context).a(v.class);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$dataUIC$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$dataUIC$2");
        return vVar;
    }
}
