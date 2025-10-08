package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(BindGuardianMsgUI bindGuardianMsgUI) {
        super(0);
        this.f163132d = bindGuardianMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f163132d.getIntent().getStringExtra("intent_extra_bind_guardian_username");
    }
}
