package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes13.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputLayoutImpl f179618d;

    public b4(VoiceInputLayoutImpl voiceInputLayoutImpl) {
        this.f179618d = voiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f179618d.f179574s;
        k3Var.f180471s = 5;
        k3Var.f180472t.cancel();
        k3Var.invalidateSelf();
    }
}
