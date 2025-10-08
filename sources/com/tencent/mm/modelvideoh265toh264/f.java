package com.tencent.mm.modelvideoh265toh264;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f67560d;

    public f(g gVar) {
        this.f67560d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f67560d;
        if (gVar.f67566f != null) {
            m2.j("MicroMsg.MediaCodecTranscodeDecoder", "delay to stop decoder", null);
            try {
                gVar.f67566f.y();
                gVar.f67566f.q();
                gVar.f67566f = null;
            } catch (Exception e16) {
                m2.n("MicroMsg.MediaCodecTranscodeDecoder", e16, "delay to stop decoder error: %s", e16.getMessage());
            }
        }
    }
}
