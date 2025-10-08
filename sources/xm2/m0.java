package xm2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class m0 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f425050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f425051f;

    public m0(BaseFinderFeed baseFinderFeed, FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.f425050e = baseFinderFeed;
        this.f425051f = finderFeedNewSeekBarLayout;
    }

    @Override // de5.g
    public String getKey() {
        return "seeker@" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f425050e.n1(false);
        FinderFeedNewSeekBarLayout.F(this.f425051f, true, 0L, false, 6, null);
    }
}
