package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes13.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f179625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayoutImpl f179626e;

    public c4(VoiceInputLayoutImpl voiceInputLayoutImpl, boolean z16) {
        this.f179626e = voiceInputLayoutImpl;
        this.f179625d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f179626e.f179574s;
        k3Var.getClass();
        if (!this.f179625d) {
            k3Var.f180471s = 3;
        }
        k3Var.f180469q = true;
        k3Var.invalidateSelf();
    }
}
