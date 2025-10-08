package com.tencent.mm.ui.tools;

/* loaded from: classes10.dex */
public class m6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PressImageView f197261d;

    public m6(PressImageView pressImageView) {
        this.f197261d = pressImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        PressImageView pressImageView = this.f197261d;
        pressImageView.setPressed(false);
        pressImageView.invalidate();
    }
}
