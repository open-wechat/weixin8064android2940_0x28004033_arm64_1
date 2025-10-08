package ec2;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMultiStreamViewLayout f220411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TXCloudVideoView f220412e;

    public f(FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout, TXCloudVideoView tXCloudVideoView) {
        this.f220411d = finderLiveMultiStreamViewLayout;
        this.f220412e = tXCloudVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f220411d.f105863d, "receive frame change, real remove origin view", null);
        TXCloudVideoView tXCloudVideoView = this.f220412e;
        ViewParent parent = tXCloudVideoView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(tXCloudVideoView);
        }
    }
}
