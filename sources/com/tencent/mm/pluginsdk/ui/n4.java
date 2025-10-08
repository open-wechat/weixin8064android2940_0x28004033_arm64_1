package com.tencent.mm.pluginsdk.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes13.dex */
public class n4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputUI f180486d;

    public n4(VoiceInputUI voiceInputUI) {
        this.f180486d = voiceInputUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        VoiceInputUI voiceInputUI = this.f180486d;
        voiceInputUI.f179580e.post(new m4(this));
        voiceInputUI.f179580e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
