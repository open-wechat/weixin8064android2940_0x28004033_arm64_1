package com.tencent.mm.ui.brandservice;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186433d;

    public i(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186433d = brandServiceNotifyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar;
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186433d;
        if (brandServiceNotifyUI.activityHasDestroyed() || brandServiceNotifyUI.isFinishing() || (lVar = brandServiceNotifyUI.f186408g) == null || brandServiceNotifyUI.f186407f == null || lVar.getCount() <= 0) {
            return;
        }
        brandServiceNotifyUI.f186407f.setSelection(0);
    }
}
