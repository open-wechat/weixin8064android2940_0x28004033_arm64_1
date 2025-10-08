package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.l5;

/* loaded from: classes8.dex */
public final class m0 implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f72302a;

    public m0(o0 o0Var) {
        this.f72302a = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        o0 o0Var = this.f72302a;
        if (o0Var.f72317c.getAndSet(true)) {
            o0Var.f72316b.invoke(Integer.valueOf(i16));
        }
    }
}
