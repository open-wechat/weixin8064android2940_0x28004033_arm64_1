package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425145d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f425145d.getSeekLayout().findViewById(R.id.ozn);
    }
}
