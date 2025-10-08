package com.tencent.mm.plugin.lite;

/* loaded from: classes12.dex */
public class i0 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f134976d;

    public i0(w wVar) {
        this.f134976d = wVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        w.l("app.networkInfoChange", this.f134976d.g());
    }
}
