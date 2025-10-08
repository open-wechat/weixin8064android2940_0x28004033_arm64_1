package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes2.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        super(0);
        this.f425268d = finderLiveCardMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveOnliveWidget) this.f425268d.findViewById(R.id.f98);
    }
}
