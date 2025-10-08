package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.VideoBackgroundRemuxResultEventEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.k00;

/* loaded from: classes4.dex */
public final class l9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoBackgroundRemuxResultEventEvent f159720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m9 f159721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(VideoBackgroundRemuxResultEventEvent videoBackgroundRemuxResultEventEvent, m9 m9Var) {
        super(0);
        this.f159720d = videoBackgroundRemuxResultEventEvent;
        this.f159721e = m9Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1");
        VideoBackgroundRemuxResultEventEvent videoBackgroundRemuxResultEventEvent = this.f159720d;
        k00 k00Var = videoBackgroundRemuxResultEventEvent.f52273g;
        int i16 = k00Var.f213368a;
        String str = k00Var.f213369b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "remux event return >> code: " + i16 + ", workTagId: " + str, null);
        k00 k00Var2 = videoBackgroundRemuxResultEventEvent.f52273g;
        m9 m9Var = this.f159721e;
        if (i16 == 4001) {
            n9 n9VarA = m9.a(m9Var);
            if (n9VarA != null) {
                kotlin.jvm.internal.o.d(str);
                n9VarA.c(str, k00Var2.f213371d);
            }
        } else if (i16 != 4007) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidgetBackgroundVideoHandler", "background remux is error, " + i16 + ", " + str, null);
            n9 n9VarA2 = m9.a(m9Var);
            if (n9VarA2 != null) {
                kotlin.jvm.internal.o.d(str);
                n9VarA2.d(3, null, str);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "background remux done, " + str, null);
            rr4.f fVar = (rr4.f) bv4.n0.c(rr4.f.class);
            kotlin.jvm.internal.o.d(str);
            ((oc4.x) fVar).aa(str, new k9(str, m9Var));
        }
        com.tencent.mm.plugin.sns.statistics.p0.f155223a.e(k00Var2.f213370c);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1");
        return f0Var;
    }
}
