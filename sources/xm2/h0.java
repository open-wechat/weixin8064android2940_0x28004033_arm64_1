package xm2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        super(0);
        this.f424927d = finderFeedNewSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f424927d.findViewById(R.id.ttr);
    }
}
