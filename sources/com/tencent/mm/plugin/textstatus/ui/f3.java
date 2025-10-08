package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StatusIndicator f163976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(StatusIndicator statusIndicator) {
        super(1);
        this.f163976d = statusIndicator;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        StatusIndicator statusIndicator = this.f163976d;
        statusIndicator.f163538h = fFloatValue;
        statusIndicator.requestLayout();
        return oh5.f0.f319900a;
    }
}
