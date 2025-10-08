package ok;

import com.tencent.mm.audio.mix.jni.AudioFFmpegDecodeJni;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f extends d {
    @Override // ok.p
    public void b() {
        nk.k kVar = this.f320290e;
        if (kVar != null) {
            kVar.release();
            this.f320290e = null;
        }
    }

    @Override // ok.d
    public void l() {
        kk.d dVarF = f();
        dVarF.h();
        this.f320290e = new nk.f(dVarF, 44100, 2, 2, this.f320291f);
        if (AudioFFmpegDecodeJni.decode(44100, 2, 2, this.f320291f, new e(this)) != 0) {
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderFFmpeg", "decode fail", null);
            return;
        }
        this.f320290e.b();
        dVarF.a();
        if (i()) {
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderFFmpeg", "flushCache", null);
            this.f320290e.b();
        } else if (!h()) {
            int i18 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderFFmpeg", "writeCacheAndPlay", null);
            A(dVarF);
        } else {
            int i19 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderFFmpeg", "flushCache and readCacheAndPlay", null);
            this.f320290e.b();
            u();
        }
    }
}
