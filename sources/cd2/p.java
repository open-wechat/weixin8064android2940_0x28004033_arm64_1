package cd2;

import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class p implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f23003d;

    public p(r rVar) {
        this.f23003d = rVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        TXLivePlayer tXLivePlayer = this.f23003d.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        TXLivePlayer tXLivePlayer = this.f23003d.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
        TXLivePlayer tXLivePlayer = this.f23003d.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(true);
        }
    }
}
