package lh4;

import oh5.f0;

/* loaded from: classes5.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f298223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.l lVar, String str) {
        super(1);
        this.f298223d = lVar;
        this.f298224e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.jsruntime.r it = (com.tencent.mm.plugin.appbrand.jsruntime.r) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f298223d.invoke(this.f298224e);
        return f0.f319900a;
    }
}
