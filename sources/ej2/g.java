package ej2;

import sf2.d3;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f221755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z16) {
        super(1);
        this.f221755d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d3 mediaCache = (d3) obj;
        kotlin.jvm.internal.o.g(mediaCache, "mediaCache");
        return Boolean.valueOf(mediaCache.G0() >= h.f221758c || (this.f221755d && mediaCache.F0() > 0));
    }
}
