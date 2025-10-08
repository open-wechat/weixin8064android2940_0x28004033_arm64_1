package ej2;

import sf2.d3;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f221752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16) {
        super(1);
        this.f221752d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d3 mediaCache = (d3) obj;
        kotlin.jvm.internal.o.g(mediaCache, "mediaCache");
        return Boolean.valueOf(mediaCache.L0() || (this.f221752d && mediaCache.F0() > 0));
    }
}
