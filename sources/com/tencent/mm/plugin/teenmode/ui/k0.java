package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(BindGuardianMsgUI bindGuardianMsgUI) {
        super(0);
        this.f163142d = bindGuardianMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f163142d.getIntent().getStringExtra("intent_extra_bind_ward_username");
    }
}
