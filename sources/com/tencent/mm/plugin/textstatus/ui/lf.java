package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class lf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusTransparentActivity f164143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(TextStatusTransparentActivity textStatusTransparentActivity) {
        super(0);
        this.f164143d = textStatusTransparentActivity;
    }

    @Override // di5.a
    public Object invoke() {
        s44.d1 d1Var = new s44.d1();
        byte[] byteArrayExtra = this.f164143d.getIntent().getByteArrayExtra("SET_TEXT_PARAMS");
        if (byteArrayExtra != null) {
            d1Var.parseFrom(byteArrayExtra);
        }
        return d1Var;
    }
}
