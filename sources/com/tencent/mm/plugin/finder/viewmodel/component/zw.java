package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class zw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f128523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw(qy qyVar) {
        super(0);
        this.f128523d = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new com.tencent.mm.sdk.platformtools.e4("finder_device_search", (com.tencent.mm.sdk.platformtools.d4) new yw(this.f128523d), true);
    }
}
