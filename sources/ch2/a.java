package ch2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.FinderFixedRefreshLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFixedRefreshLayout f23802d;

    /* renamed from: e */
    public final /* synthetic */ long f23803e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderFixedRefreshLayout finderFixedRefreshLayout, long j16) {
        super(0);
        this.f23802d = finderFixedRefreshLayout;
        this.f23803e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("timePassed: ");
        int i16 = FinderFixedRefreshLayout.K;
        FinderFixedRefreshLayout finderFixedRefreshLayout = this.f23802d;
        sb6.append(finderFixedRefreshLayout.getScroller().timePassed());
        sb6.append(" animTime: ");
        sb6.append(this.f23803e);
        sb6.append(" duration: ");
        sb6.append(finderFixedRefreshLayout.getScroller().getDuration());
        return sb6.toString();
    }
}
