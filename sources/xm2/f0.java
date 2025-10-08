package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424898d;

    public f0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.f424898d = finderFeedNewSeekBarLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = this.f424898d;
        if (finderFeedNewSeekBarLayout.getSeeker().getTickMarkList().size() > 1) {
            finderFeedNewSeekBarLayout.getSeeker().getTickMarkList().remove(0);
        }
        for (hn2.b bVar : finderFeedNewSeekBarLayout.getSeeker().getTickMarkList()) {
            finderFeedNewSeekBarLayout.getSeeker().b(bVar.f263427b, bVar.f263426a, (int) finderFeedNewSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36462bl), (int) finderFeedNewSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36462bl));
        }
        finderFeedNewSeekBarLayout.getSeeker().setTickMarkVisibility(0);
    }
}
