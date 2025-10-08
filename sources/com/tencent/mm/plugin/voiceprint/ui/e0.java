package com.tencent.mm.plugin.voiceprint.ui;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintCreateFinishUI f166187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(VoicePrintCreateFinishUI voicePrintCreateFinishUI) {
        super(0);
        this.f166187d = voicePrintCreateFinishUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f166187d.getIntent().getIntExtra("kscene_type", 0));
    }
}
