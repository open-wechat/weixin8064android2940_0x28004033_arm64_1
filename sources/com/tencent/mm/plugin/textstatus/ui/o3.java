package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        super(0);
        this.f164211d = textStatusCardFeedsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusCardFeedsActivity textStatusCardFeedsActivity = this.f164211d;
        super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
        textStatusCardFeedsActivity.overridePendingTransition(0, 0);
        return oh5.f0.f319900a;
    }
}
