package t85;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class u implements ho4.f {
    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.VoIPMPAudioFocus", "onAudioFocusChange onPause", null);
        ((s95.o) n0.c(s95.o.class)).s6(true);
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.VoIPMPAudioFocus", "onAudioFocusChange onResume", null);
        if (js4.d.h()) {
            ((s95.o) n0.c(s95.o.class)).s6(false);
        } else {
            ((s95.o) n0.c(s95.o.class)).s6(js4.d.g());
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
