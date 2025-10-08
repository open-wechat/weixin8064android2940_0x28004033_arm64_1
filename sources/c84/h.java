package c84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes9.dex */
public final class h implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d */
    public final /* synthetic */ r f20869d;

    public h(r rVar) {
        this.f20869d = rVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public final void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        if (i16 == 1006 || i16 == 503) {
            return;
        }
        m2.j(this.f20869d.f20904l, "TingFinderPlayerCore-Trace on OnInfo, what:" + i16 + ", arg1:" + j16 + ", arg2:" + j17, null);
    }
}
