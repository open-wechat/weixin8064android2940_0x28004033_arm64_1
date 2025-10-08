package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class i30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f112052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f112053e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i30(v30 v30Var, Bundle bundle) {
        super(0);
        this.f112052d = v30Var;
        this.f112053e = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        this.f112052d.f113374p.statusChange(aj0.b.M, this.f112053e);
        return oh5.f0.f319900a;
    }
}
