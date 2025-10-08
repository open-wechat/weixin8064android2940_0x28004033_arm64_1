package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f158971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldInputUIC f158972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(AppCompatActivity appCompatActivity, SnsWsFoldInputUIC snsWsFoldInputUIC) {
        super(0);
        this.f158971d = appCompatActivity;
        this.f158972e = snsWsFoldInputUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentKeyBoardStateDelegate$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentKeyBoardStateDelegate$2");
        AppCompatActivity appCompatActivity = this.f158971d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        uy3.b bVar = new uy3.b((MMActivity) appCompatActivity, SnsWsFoldInputUIC.C3(this.f158972e));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentKeyBoardStateDelegate$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$commentKeyBoardStateDelegate$2");
        return bVar;
    }
}
