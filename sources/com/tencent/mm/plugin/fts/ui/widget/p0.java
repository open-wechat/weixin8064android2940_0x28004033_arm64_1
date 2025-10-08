package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes15.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129969d;

    public p0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl) {
        this.f129969d = fTSVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = FTSVoiceInputLayoutImpl.f129876x;
        FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl = this.f129969d;
        fTSVoiceInputLayoutImpl.getClass();
        x3.i(new k0(fTSVoiceInputLayoutImpl), 100L);
        f0 f0Var = fTSVoiceInputLayoutImpl.f129879s;
        f0Var.f129927n = 2;
        f0Var.f129928o = 0;
        f0Var.invalidateSelf();
    }
}
