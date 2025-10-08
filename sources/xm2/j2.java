package xm2;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(1);
        this.f424981d = finderFullSeekBarLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).floatValue();
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f424981d;
        finderFullSeekBarLayout.f122772p1 = -1;
        finderFullSeekBarLayout.getOnResumePlayListener().invoke();
        finderFullSeekBarLayout.setPendingExitMode(true);
        return oh5.f0.f319900a;
    }
}
