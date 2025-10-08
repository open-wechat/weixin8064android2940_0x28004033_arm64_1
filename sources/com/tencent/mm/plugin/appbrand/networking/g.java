package com.tencent.mm.plugin.appbrand.networking;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f81107d;

    /* renamed from: e */
    public final /* synthetic */ int f81108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z16, int i16) {
        super(1);
        this.f81107d = z16;
        this.f81108e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s it = (com.tencent.luggage.sdk.processes.s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new AppBrandWeakNetReceiver$WeakNetNotifyMessage(it.f29200a, this.f81107d, this.f81108e);
    }
}
