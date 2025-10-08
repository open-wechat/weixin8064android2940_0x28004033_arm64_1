package q82;

import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class i implements TXAudioEffectManager.TXMusicPlayObserver {

    /* renamed from: a */
    public final /* synthetic */ l f333640a;

    /* renamed from: b */
    public final /* synthetic */ j f333641b;

    public i(l lVar, j jVar) {
        this.f333640a = lVar;
        this.f333641b = jVar;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onComplete(int i16, int i17) {
        m2.j(this.f333640a.f333654e, "playBgMusic onComplete " + i16 + ", " + i17, null);
        j jVar = this.f333641b;
        b bVar = jVar.f333644c;
        if (bVar != null) {
            bVar.f1(jVar.f333642a, i17);
        }
        jVar.f333647f = false;
        jVar.f333646e = true;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onPlayProgress(int i16, long j16, long j17) {
        j jVar = this.f333641b;
        b bVar = jVar.f333644c;
        if (bVar != null) {
            bVar.B1(jVar.f333642a, j16, j17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onStart(int i16, int i17) {
        j jVar = this.f333641b;
        b bVar = jVar.f333644c;
        if (bVar != null) {
            bVar.H(jVar.f333642a, i17);
        }
        jVar.f333647f = true;
        jVar.f333646e = false;
        m2.j(this.f333640a.f333654e, "onBGMStart " + i16 + ", " + i17, null);
    }
}
