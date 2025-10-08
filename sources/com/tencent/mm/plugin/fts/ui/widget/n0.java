package com.tencent.mm.plugin.fts.ui.widget;

/* loaded from: classes15.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f129964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129965e;

    public n0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl, boolean z16) {
        this.f129965e = fTSVoiceInputLayoutImpl;
        this.f129964d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f129965e.f129879s;
        if (!this.f129964d) {
            f0Var.f129927n = 3;
        }
        int i16 = f0Var.f129928o;
        f0Var.f129925l = true;
        f0Var.invalidateSelf();
        f0Var.f129928o = 0;
    }
}
