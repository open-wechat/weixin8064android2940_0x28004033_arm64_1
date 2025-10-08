package com.tencent.mm.plugin.fts.ui.widget;

/* loaded from: classes15.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129951d;

    public k0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl) {
        this.f129951d = fTSVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f129951d.f129878r.setVisibility(0);
    }
}
