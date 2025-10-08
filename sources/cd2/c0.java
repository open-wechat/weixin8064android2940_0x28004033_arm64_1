package cd2;

import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class c0 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f22967d;

    public c0(d0 d0Var) {
        this.f22967d = d0Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        TXLivePlayer tXLivePlayer = this.f22967d.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        TXLivePlayer tXLivePlayer = this.f22967d.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
        TXLivePlayer tXLivePlayer = this.f22967d.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(true);
        }
    }
}
