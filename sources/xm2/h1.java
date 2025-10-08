package xm2;

import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424928d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f424928d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new lo2.g(context);
    }
}
