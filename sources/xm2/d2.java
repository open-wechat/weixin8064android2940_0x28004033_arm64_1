package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424860d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424860d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f424860d.getSeekLayout().findViewById(R.id.f42655kx4);
    }
}
