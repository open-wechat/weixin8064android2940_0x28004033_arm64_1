package ei0;

import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class j implements TXAudioEffectManager.TXMusicPlayObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TXAudioEffectManager.TXMusicPlayObserver f221440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f221441b;

    public j(TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver, v0 v0Var) {
        this.f221440a = tXMusicPlayObserver;
        this.f221441b = v0Var;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onComplete(int i16, int i17) {
        m2.j("MicroMsg.LiveCore", "playLocalBgmAudio onComplete " + i16 + ", " + i17, null);
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221440a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onComplete(i16, i17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onPlayProgress(int i16, long j16, long j17) {
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221440a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onPlayProgress(i16, j16, j17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onStart(int i16, int i17) {
        m2.j("MicroMsg.LiveCore", "playLocalBgmAudio onStart " + i16 + ", " + i17, null);
        this.f221441b.N = i17 == 0;
        TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver = this.f221440a;
        if (tXMusicPlayObserver != null) {
            tXMusicPlayObserver.onStart(i16, i17);
        }
    }
}
