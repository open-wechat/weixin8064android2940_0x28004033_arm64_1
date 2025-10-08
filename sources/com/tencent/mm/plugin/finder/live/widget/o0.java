package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class o0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f112654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f112655b;

    public o0(z0 z0Var) {
        this.f112655b = z0Var;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        if (this.f112654a) {
            return;
        }
        this.f112654a = true;
        this.f112655b.X(bool != null ? bool.booleanValue() : false);
    }
}
