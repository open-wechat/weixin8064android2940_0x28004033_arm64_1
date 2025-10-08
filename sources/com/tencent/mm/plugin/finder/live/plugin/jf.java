package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class jf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f107078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(String str) {
        super(1);
        this.f107078d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qb2.fd fdVar = (qb2.fd) obj;
        return Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.D0(fdVar.j(), this.f107078d) && com.tencent.mm.sdk.platformtools.x8.D0(fdVar.a(), nt0.w1.s()));
    }
}
