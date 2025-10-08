package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class yj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f109150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj(rk rkVar) {
        super(0);
        this.f109150d = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            ((kk2.x) ((yb5.f) bv4.n0.c(yb5.f.class))).da();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f109150d.f108129r, th6, "preloadCustomGiftService failed.", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
