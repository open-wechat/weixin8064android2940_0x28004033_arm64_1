package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.seek.FinderSeekBar;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        super(0);
        this.f424915d = finderFeedNewSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderSeekBar) this.f424915d.findViewById(R.id.qm_);
    }
}
