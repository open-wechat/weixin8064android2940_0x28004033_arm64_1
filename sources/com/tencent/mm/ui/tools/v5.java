package com.tencent.mm.ui.tools;

/* loaded from: classes4.dex */
public class v5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MaskImageButton f197461d;

    public v5(MaskImageButton maskImageButton) {
        this.f197461d = maskImageButton;
    }

    @Override // java.lang.Runnable
    public void run() {
        MaskImageButton maskImageButton = this.f197461d;
        maskImageButton.setPressed(false);
        maskImageButton.invalidate();
    }
}
