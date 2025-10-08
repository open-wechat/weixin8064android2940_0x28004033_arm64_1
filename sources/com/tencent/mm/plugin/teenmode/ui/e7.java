package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        super(0);
        this.f163084d = teenModePrivatePwdUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f163084d.getIntent().getBooleanExtra("intent_process_step_one", true));
    }
}
