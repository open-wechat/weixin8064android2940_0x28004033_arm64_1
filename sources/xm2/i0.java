package xm2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424944d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        super(0);
        this.f424944d = finderFeedNewSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f424944d.findViewById(R.id.f43053qp4);
    }
}
