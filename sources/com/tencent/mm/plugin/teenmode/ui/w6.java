package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        super(0);
        this.f163277d = teenModePrivatePwdUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f163277d.getIntent().getIntExtra("intent_process", -1));
    }
}
