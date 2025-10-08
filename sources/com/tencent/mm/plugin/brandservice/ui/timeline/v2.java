package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.autogen.events.BizRecommandMockCardEvent;

/* loaded from: classes12.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f89155d = new v2();

    public v2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        BizRecommandMockCardEvent bizRecommandMockCardEvent = new BizRecommandMockCardEvent();
        String str = "ecs_tl_rec_card_" + System.currentTimeMillis();
        dl.b1 b1Var = bizRecommandMockCardEvent.f51357g;
        b1Var.f212358a = str;
        b1Var.f212359b = "{}";
        bizRecommandMockCardEvent.e();
        return oh5.f0.f319900a;
    }
}
