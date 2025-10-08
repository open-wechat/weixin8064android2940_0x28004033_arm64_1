package com.tencent.mm.plugin.profile.half_screen;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRemarkUI f144660d;

    public c(BaseRemarkUI baseRemarkUI) {
        this.f144660d = baseRemarkUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseRemarkUI baseRemarkUI = this.f144660d;
        if (baseRemarkUI.P6()) {
            baseRemarkUI.finish();
        }
    }
}
