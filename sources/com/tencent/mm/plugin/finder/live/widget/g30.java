package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class g30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f111860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f111861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(v30 v30Var, Bundle bundle) {
        super(0);
        this.f111860d = v30Var;
        this.f111861e = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        this.f111860d.f113374p.statusChange(aj0.b.f3801q3, this.f111861e);
        return oh5.f0.f319900a;
    }
}
