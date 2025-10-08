package w64;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes4.dex */
public final class e implements ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f389403d;

    public e(g gVar) {
        this.f389403d = gVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public final void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        g gVar = this.f389403d;
        for (ITPPlayerListener.IOnVideoSizeChangedListener iOnVideoSizeChangedListener : gVar.f389413v) {
            gVar.f389416y = j16;
            gVar.f389417z = j17;
            iOnVideoSizeChangedListener.onVideoSizeChanged(iTPPlayer, j16, j17);
        }
    }
}
