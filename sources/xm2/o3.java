package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePlayView f425095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(FinderLivePlayView finderLivePlayView) {
        super(0);
        this.f425095d = finderLivePlayView;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        FinderLivePlayView finderLivePlayView = this.f425095d;
        ha haVar = finderLivePlayView.f122832n;
        l62.k kVar = new l62.k(1, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), 0, 0, 12, null);
        finderLivePlayView.setLiveFreeTimerInit(true);
        kVar.f296155d = new d3(new WeakReference(finderLivePlayView));
        return kVar;
    }
}
