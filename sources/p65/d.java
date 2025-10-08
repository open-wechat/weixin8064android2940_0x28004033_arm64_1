package p65;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.player.IPlayer;

/* loaded from: classes13.dex */
public final class d implements IPlayer.PlayerListener {

    /* renamed from: a */
    public final /* synthetic */ g f325522a;

    public d(g gVar) {
        this.f325522a = gVar;
    }

    @Override // com.tencent.tav.player.IPlayer.PlayerListener
    public void onPositionChanged(CMTime cMTime) {
        a aVar;
        g gVar = this.f325522a;
        a aVar2 = gVar.f325536e;
        if (aVar2 != null) {
            aVar2.a((cMTime != null ? cMTime.getTimeUs() : 0L) / 1000);
        }
        boolean z16 = false;
        if (cMTime != null && cMTime.getTimeUs() == gVar.f325532a.i().getStartUs()) {
            z16 = true;
        }
        if (!z16 || (aVar = gVar.f325536e) == null) {
            return;
        }
        aVar.r();
    }

    @Override // com.tencent.tav.player.IPlayer.PlayerListener
    public void onStatusChanged(IPlayer.PlayerStatus playerStatus) {
        a aVar;
        r65.b.c("VideoCompositionPlayer", "onStatusChanged:" + playerStatus, new Object[0]);
        IPlayer.PlayerStatus playerStatus2 = IPlayer.PlayerStatus.PLAYING;
        g gVar = this.f325522a;
        if (playerStatus == playerStatus2) {
            a aVar2 = gVar.f325536e;
            if (aVar2 != null) {
                aVar2.r();
                return;
            }
            return;
        }
        if (playerStatus == IPlayer.PlayerStatus.STOPPED) {
            a aVar3 = gVar.f325536e;
            if (aVar3 != null) {
                aVar3.j();
                return;
            }
            return;
        }
        if (playerStatus == IPlayer.PlayerStatus.FINISHED) {
            a aVar4 = gVar.f325536e;
            if (aVar4 != null) {
                aVar4.g();
                return;
            }
            return;
        }
        if (playerStatus != IPlayer.PlayerStatus.ERROR || (aVar = gVar.f325536e) == null) {
            return;
        }
        aVar.f();
    }
}
