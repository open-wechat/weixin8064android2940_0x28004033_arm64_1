package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy) {
        super(0);
        this.f424265d = finderLiveThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424265d;
        y64.c cVar = finderLiveThumbPlayerProxy.f117995f;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        ((y64.f0) cVar).release();
        finderLiveThumbPlayerProxy.f(11);
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveThumbPlayerProxy.getFTPPTag(), "releaseInternal FinderThumbPlayerProxy " + finderLiveThumbPlayerProxy.hashCode() + ' ' + FinderLiveThumbPlayerProxy.d(finderLiveThumbPlayerProxy), null);
        return oh5.f0.f319900a;
    }
}
