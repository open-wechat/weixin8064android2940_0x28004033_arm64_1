package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StatusIndicator f163992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(StatusIndicator statusIndicator) {
        super(0);
        this.f163992d = statusIndicator;
    }

    @Override // di5.a
    public Object invoke() {
        StatusIndicator statusIndicator = this.f163992d;
        statusIndicator.removeView(statusIndicator.f163536f);
        statusIndicator.f163538h = -1.0f;
        statusIndicator.requestLayout();
        return oh5.f0.f319900a;
    }
}
