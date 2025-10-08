package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(BindGuardianMsgUI bindGuardianMsgUI) {
        super(0);
        this.f163226d = bindGuardianMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f163226d.getIntent().getLongExtra("intent_extra_request_time", 0L));
    }
}
