package com.tencent.mm.plugin.appbrand.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f84443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(WeakReference weakReference) {
        super(1);
        this.f84443d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ac1.f0 it = (ac1.f0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI = (AppBrandCheckWxaShortLinkUI) this.f84443d.get();
        if (appBrandCheckWxaShortLinkUI != null) {
            appBrandCheckWxaShortLinkUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
