package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class sj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f122078d;

    public sj(MMFinderUI mMFinderUI) {
        this.f122078d = mMFinderUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = MMFinderUI.f121153p;
        MMFinderUI mMFinderUI = this.f122078d;
        if (mMFinderUI.f121157h) {
            return;
        }
        mMFinderUI.f121157h = true;
    }
}
