package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import java.lang.ref.WeakReference;
import wq4.dy3;

/* loaded from: classes9.dex */
public final class d3 implements l62.d {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f424861a;

    public d3(WeakReference rFinderLivePlayView) {
        kotlin.jvm.internal.o.g(rFinderLivePlayView, "rFinderLivePlayView");
        this.f424861a = rFinderLivePlayView;
    }

    @Override // l62.d
    public void a(dy3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (info.getInteger(1) <= 0) {
            FinderLivePlayView finderLivePlayView = (FinderLivePlayView) this.f424861a.get();
            if (finderLivePlayView == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePlayView", "timer finish bug reference is null!", null);
            } else {
                int i16 = FinderLivePlayView.f122822p1;
                finderLivePlayView.l(true);
            }
        }
    }
}
