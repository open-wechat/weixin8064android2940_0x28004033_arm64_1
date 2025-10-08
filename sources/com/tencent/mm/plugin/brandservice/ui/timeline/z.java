package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BizTestUI bizTestUI) {
        super(1);
        this.f89179d = bizTestUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        r4.M("brandService").x("BizTimeLineReSortMsgCheck", 0);
        com.tencent.wechat.mm.biz.c0 c0VarC = cv.a3.f206169a.c();
        if (c0VarC != null) {
            c0VarC.m(1);
        }
        BizTestUI.K6(this.f89179d);
        return oh5.f0.f319900a;
    }
}
