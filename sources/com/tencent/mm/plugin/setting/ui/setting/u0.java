package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f152053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        super(0);
        this.f152053d = colorfulChatroomQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f152053d.getIntent().getStringExtra("from_userName");
        return stringExtra == null ? "" : stringExtra;
    }
}
