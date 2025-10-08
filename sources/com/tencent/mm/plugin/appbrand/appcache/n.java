package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f71285d;

    /* renamed from: e */
    public final /* synthetic */ String f71286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, String str) {
        super(1);
        this.f71285d = mVar;
        this.f71286e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m it = (m) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f71285d.field_versionMd5 = this.f71286e;
        return oh5.f0.f319900a;
    }
}
