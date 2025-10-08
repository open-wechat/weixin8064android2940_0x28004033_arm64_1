package xm2;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.Map;

/* loaded from: classes2.dex */
public final class h2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424929a;

    public h2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f424929a = finderFullSeekBarLayout;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return ph5.b1.d(new oh5.l("playpercent", Integer.valueOf(fi5.d.b(this.f424929a.getPlayerPercent() * 100))));
    }
}
