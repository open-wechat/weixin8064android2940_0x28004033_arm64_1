package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425094d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f425094d.getSeekLayout().findViewById(R.id.t57);
    }
}
