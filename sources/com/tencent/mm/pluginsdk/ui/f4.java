package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes13.dex */
public class f4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f180407d;

    /* renamed from: e */
    public final /* synthetic */ VoiceInputLayoutImpl f180408e;

    public f4(VoiceInputLayoutImpl voiceInputLayoutImpl, int i16) {
        this.f180408e = voiceInputLayoutImpl;
        this.f180407d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f180408e.f179574s;
        k3Var.getClass();
        k3Var.f180469q = this.f180407d < 28;
        k3Var.invalidateSelf();
    }
}
