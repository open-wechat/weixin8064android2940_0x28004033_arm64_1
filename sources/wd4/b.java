package wd4;

import com.tencent.mm.plugin.voip_cs.model.g;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk.v;

/* loaded from: classes13.dex */
public final class b implements v {
    @Override // wk.c
    public void a(int i16, int i17) {
        m2.j("MicroMsg.cs.VoIPCsAudioManager", "OnPcmRecListener onRecError %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // wk.c
    public void b(byte[] pcm, int i16) {
        o.g(pcm, "pcm");
        if (i16 <= 0) {
            m2.e("MicroMsg.cs.VoIPCsAudioManager", "pcm data len <= 0", null);
        } else {
            g.da().f444390a.recordCallback(pcm, i16);
        }
    }
}
