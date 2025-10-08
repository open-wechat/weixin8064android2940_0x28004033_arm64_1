package com.tencent.mm.plugin.fts.ui.widget;

/* loaded from: classes15.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f129973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129974e;

    public q0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl, int i16) {
        this.f129974e = fTSVoiceInputLayoutImpl;
        this.f129973d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f129974e.f129879s;
        int i16 = f0Var.f129928o;
        int i17 = this.f129973d;
        f0Var.f129925l = i17 < 10;
        f0Var.invalidateSelf();
        f0Var.f129928o = i17;
    }
}
