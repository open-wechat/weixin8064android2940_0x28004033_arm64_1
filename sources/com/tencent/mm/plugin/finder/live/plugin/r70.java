package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class r70 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y70 f108066d;

    /* renamed from: e */
    public final /* synthetic */ Object f108067e;

    /* renamed from: f */
    public final /* synthetic */ long f108068f;

    public r70(y70 y70Var, Object obj, long j16) {
        this.f108066d = y70Var;
        this.f108067e = obj;
        this.f108068f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y70 y70Var = this.f108066d;
        if (!y70Var.Z0()) {
            Object obj = this.f108067e;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            y70Var.z1(bool != null ? bool.booleanValue() : false, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "onShoppingBubbleClickImpl delayMs:" + this.f108068f + ",isFinished!", null);
        }
    }
}
