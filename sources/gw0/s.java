package gw0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s implements ho4.f {
    public s(t tVar) {
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.SceneVoiceInputAddr", "mAudioFocusSession onPause", null);
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.SceneVoiceInputAddr", "mAudioFocusSession onResume", null);
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.SceneVoiceInputAddr", "mAudioFocusSession onStop", null);
    }
}
