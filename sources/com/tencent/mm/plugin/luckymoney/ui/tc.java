package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes7.dex */
public final class tc implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vc f138835a;

    public tc(vc vcVar) {
        this.f138835a = vcVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] callback actionName: " + str, null);
        if (!kotlin.jvm.internal.o.b("returntomakeredenvelopspage", str)) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new sc(this.f138835a));
        this.f138835a.B3(true);
        return false;
    }
}
