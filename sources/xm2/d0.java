package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        super(0);
        this.f424858d = finderFeedNewSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f424858d.findViewById(R.id.imn);
    }
}
