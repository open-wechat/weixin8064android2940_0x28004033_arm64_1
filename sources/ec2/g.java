package ec2;

import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import xh0.v;

/* loaded from: classes3.dex */
public final class g extends v {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMultiStreamViewLayout f220413d;

    /* renamed from: e */
    public final /* synthetic */ LiveVideoView f220414e;

    /* renamed from: f */
    public final /* synthetic */ TXCloudVideoView f220415f;

    public g(FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout, LiveVideoView liveVideoView, TXCloudVideoView tXCloudVideoView) {
        this.f220413d = finderLiveMultiStreamViewLayout;
        this.f220414e = liveVideoView;
        this.f220415f = tXCloudVideoView;
    }

    @Override // xh0.v
    public void b() {
        FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout = this.f220413d;
        m2.j(finderLiveMultiStreamViewLayout.f105863d, "receive frame change, remove origin view(" + this.f220414e.hashCode() + ')', null);
        TXCloudVideoView tXCloudVideoView = this.f220415f;
        tXCloudVideoView.postDelayed(new f(finderLiveMultiStreamViewLayout, tXCloudVideoView), 60L);
    }
}
