package com.tencent.mm.ui;

/* loaded from: classes6.dex */
public class td implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMWizardActivity f196677d;

    public td(MMWizardActivity mMWizardActivity) {
        this.f196677d = mMWizardActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f196677d.finish();
    }
}
