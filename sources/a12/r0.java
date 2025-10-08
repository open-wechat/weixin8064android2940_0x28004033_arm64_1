package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public class r0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f493d;

    public r0(FavVideoView favVideoView) {
        this.f493d = favVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FavVideoView favVideoView = this.f493d;
        if (!favVideoView.f95898x) {
            return false;
        }
        favVideoView.c();
        return false;
    }
}
