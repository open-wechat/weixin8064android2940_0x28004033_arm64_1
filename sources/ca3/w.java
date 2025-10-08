package ca3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class w implements ho4.f {
    public w(z zVar) {
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "audio focus lossTransient", null);
        if (t.g().a().g()) {
            t.g().a().b();
        }
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "audio focus gain", null);
        if (t.g().a().g()) {
            t.g().a().j(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "audio focus loss, passive pause", null);
        if (t.g().a().g()) {
            t.g().a().b();
            t.g().c();
            t.g().p(600000);
        }
    }
}
