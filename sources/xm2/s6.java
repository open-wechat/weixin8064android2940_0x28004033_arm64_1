package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class s6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425174d;

    public s6(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        this.f425174d = finderThumbPlayerProxy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425174d;
        aq2.a aVar = finderThumbPlayerProxy.L;
        if (aVar != null) {
            aVar.c("prepareAsync");
        }
        ((y64.f0) finderThumbPlayerProxy.getPlayer()).prepareAsync();
        finderThumbPlayerProxy.l(3);
    }
}
