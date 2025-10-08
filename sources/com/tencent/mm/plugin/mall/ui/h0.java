package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.mall.ui.MallIndexOSUI;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MallIndexOSUI.AnonymousClass2 f139609d;

    public h0(MallIndexOSUI.AnonymousClass2 anonymousClass2) {
        this.f139609d = anonymousClass2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallIndexOSUI mallIndexOSUI = MallIndexOSUI.this;
        if (mallIndexOSUI.E) {
            return;
        }
        mallIndexOSUI.finish();
    }
}
