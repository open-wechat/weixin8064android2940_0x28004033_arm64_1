package com.tencent.mm.plugin.sns.ui.improve.component;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends j {

    /* renamed from: d, reason: collision with root package name */
    public final HandlerThread f159059d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f159060e;

    /* renamed from: f, reason: collision with root package name */
    public final yk5.d f159061f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("Sns-Dispatch", 5);
        this.f159059d = handlerThreadA;
        handlerThreadA.start();
        Handler handler = new Handler(handlerThreadA.getLooper());
        this.f159060e = handler;
        this.f159061f = yk5.e.b(handler, null, 1, null);
        af0.c.b("MicroMsg.Improve.ImproveDispatchUIC", "create ImproveDispatchUIC", new Object[0]);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveDispatchUIC");
        this.f159060e.removeCallbacksAndMessages(null);
        this.f159059d.quitSafely();
        af0.c.b("MicroMsg.Improve.ImproveDispatchUIC", "onDestroy ImproveDispatchUIC", new Object[0]);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveDispatchUIC");
    }
}
