package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f85909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppBrandInitConfigWC appBrandInitConfigWC) {
        super(0);
        this.f85909d = appBrandInitConfigWC;
    }

    @Override // di5.a
    public Object invoke() {
        HalfScreenConfig halfScreenConfig = this.f85909d.D1;
        halfScreenConfig.R = "";
        halfScreenConfig.S = null;
        return oh5.f0.f319900a;
    }
}
