package com.tencent.mm.plugin.appbrand.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f84501d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(WeakReference weakReference) {
        super(1);
        this.f84501d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ac1.f0 it = (ac1.f0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI = (AppBrandCheckWxaShortLinkUI) this.f84501d.get();
        if (appBrandCheckWxaShortLinkUI != null) {
            appBrandCheckWxaShortLinkUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
