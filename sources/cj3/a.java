package cj3;

import com.tencent.mm.plugin.recordvideo.ui.FakeVideoViewLayer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes13.dex */
public final class a implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FakeVideoViewLayer f24203d;

    public a(FakeVideoViewLayer fakeVideoViewLayer) {
        this.f24203d = fakeVideoViewLayer;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        FakeVideoViewLayer fakeVideoViewLayer = this.f24203d;
        m2.j(fakeVideoViewLayer.f146648d, "tpplayer prepared finished", null);
        ITPPlayer iTPPlayer2 = fakeVideoViewLayer.f146650f;
        if (iTPPlayer2 != null) {
            iTPPlayer2.start();
        }
    }
}
