package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(BizTestUI bizTestUI) {
        super(0);
        this.f88773d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        r4.M("brandService").x("BizTimeLineReSortMsgCheck", 1);
        com.tencent.wechat.mm.biz.c0 c0VarC = cv.a3.f206169a.c();
        if (c0VarC != null) {
            c0VarC.m(0);
        }
        BizTestUI.K6(this.f88773d);
        return oh5.f0.f319900a;
    }
}
