package ej2;

import sf2.d3;

/* loaded from: classes12.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f221754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16) {
        super(1);
        this.f221754d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d3 mediaCache = (d3) obj;
        kotlin.jvm.internal.o.g(mediaCache, "mediaCache");
        return Boolean.valueOf(mediaCache.G0() >= h.f221758c || (this.f221754d && mediaCache.F0() > 0));
    }
}
