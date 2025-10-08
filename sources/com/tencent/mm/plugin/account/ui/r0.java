package com.tencent.mm.plugin.account.ui;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ChooseLanguageUI f69788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(ChooseLanguageUI chooseLanguageUI) {
        super(0);
        this.f69788d = chooseLanguageUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f69788d.getIntent().getIntExtra("INTENT_KEY_INDEX", 2));
    }
}
