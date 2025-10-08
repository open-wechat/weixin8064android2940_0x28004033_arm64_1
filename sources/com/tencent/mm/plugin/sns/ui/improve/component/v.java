package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f159127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity appCompatActivity, ImproveInputUIC improveInputUIC) {
        super(0);
        this.f159127d = appCompatActivity;
        this.f159128e = improveInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentKeyBoardStateDelegate$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentKeyBoardStateDelegate$2");
        AppCompatActivity appCompatActivity = this.f159127d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        uy3.b bVar = new uy3.b((MMActivity) appCompatActivity, ImproveInputUIC.B3(this.f159128e));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentKeyBoardStateDelegate$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$commentKeyBoardStateDelegate$2");
        return bVar;
    }
}
