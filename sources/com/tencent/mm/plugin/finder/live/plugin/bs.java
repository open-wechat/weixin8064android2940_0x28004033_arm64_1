package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class bs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y62.xd f106144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(y62.xd xdVar) {
        super(0);
        this.f106144d = xdVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
        this.f106144d.L3(aj0.b.X, bundle);
        return oh5.f0.f319900a;
    }
}
