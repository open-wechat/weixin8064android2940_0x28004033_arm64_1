package com.tencent.mm.plugin.finder.convert;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class vu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f99119d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu(Bundle bundle) {
        super(0);
        this.f99119d = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        this.f99119d.putBoolean("RequestLoadMore", true);
        return oh5.f0.f319900a;
    }
}
