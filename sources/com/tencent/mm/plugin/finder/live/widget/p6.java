package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f112788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(v6 v6Var) {
        super(0);
        this.f112788d = v6Var;
    }

    @Override // di5.a
    public Object invoke() {
        v6 v6Var = this.f112788d;
        MMSwitchBtn mMSwitchBtn = v6Var.P;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(false);
        }
        v6Var.I.Q3(false);
        tw4.u7.g(v6Var.f111497e, "\u8bbe\u7f6e\u5931\u8d25\uff0c\u8bf7\u7a0d\u540e\u518d\u8bd5");
        return oh5.f0.f319900a;
    }
}
