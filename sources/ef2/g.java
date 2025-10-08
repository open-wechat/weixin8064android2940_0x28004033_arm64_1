package ef2;

import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniPlayerProxy;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import pp2.k4;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedMiniView f220865d;

    public g(FinderLiveFeedMiniView finderLiveFeedMiniView) {
        this.f220865d = finderLiveFeedMiniView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveFeedMiniPlayerProxy f105484e = this.f220865d.getF105484e();
        if (f105484e != null) {
            k4.o(f105484e, null, 1, null);
        }
    }
}
