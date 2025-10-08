package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public class q0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f491d;

    public q0(FavVideoView favVideoView) {
        this.f491d = favVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FavVideoView favVideoView = this.f491d;
        favVideoView.f95896v = favVideoView.getPalyPosition();
        favVideoView.f95889o.a(Math.max(0, favVideoView.f95896v / 1000));
        return true;
    }
}
