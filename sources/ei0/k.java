package ei0;

import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k implements TXAudioEffectManager.TXMusicPlayObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TXAudioEffectManager.TXMusicPlayObserver f221443a;

    public k(TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        this.f221443a = tXMusicPlayObserver;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onComplete(int i16, int i17) {
        m2.j("MicroMsg.LiveCore", "playBgMusic onComplete " + i16 + ", " + i17, null);
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221443a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onComplete(i16, i17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onPlayProgress(int i16, long j16, long j17) {
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221443a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onPlayProgress(i16, j16, j17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onStart(int i16, int i17) {
        m2.j("MicroMsg.LiveCore", "playBgMusic onStart " + i16 + ", " + i17, null);
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221443a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onStart(i16, i17);
        }
    }
}
