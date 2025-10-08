package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194308d;

    public y4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194308d = mMBaseSelectContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194308d.f193540z = ((kz2.b) lz2.a.a()).d();
        this.f194308d.f193539y = true;
        ((rd5.t0) rd5.t0.f344539d).B(new x4(this));
    }

    public String toString() {
        return super.toString() + "|updateLabelList";
    }
}
