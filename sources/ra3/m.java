package ra3;

import com.tencent.pigeon.mm_foundation.MusicCallbackApi;

/* loaded from: classes9.dex */
public final class m implements com.tencent.mm.plugin.music.player.base.k {

    /* renamed from: a */
    public final /* synthetic */ n f343830a;

    public m(n nVar) {
        this.f343830a = nVar;
    }

    @Override // com.tencent.mm.plugin.music.player.base.k
    public final void a(int i16, int i17) {
        n nVar = this.f343830a;
        MusicCallbackApi musicCallbackApi = nVar.f343831d;
        if (musicCallbackApi != null) {
            musicCallbackApi.onPlayProgressChanged(i16, i17, new j(nVar));
        }
    }
}
