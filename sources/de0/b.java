package de0;

import ce0.c;
import com.tencent.mm.sdk.platformtools.m2;
import ql3.f;

/* loaded from: classes13.dex */
public enum b {
    INSTANCE;

    public final void a(long j16, a aVar) {
        if (aVar == null) {
            return;
        }
        m2.j("MicroMsg.ImageReporter", "reportImageDecodeInfo sessionId: %d, from: %s, imageType: %d, w: %d, h: %d, fileSize: %d, orientation: %d, decodeResult: %d, decodeTime: %d, fullSampleSzie: %d, onlyDecodeTime: %d", Long.valueOf(j16), aVar.f210298b, Integer.valueOf(aVar.f210299c), Integer.valueOf(aVar.f210300d), Integer.valueOf(aVar.f210301e), Integer.valueOf(aVar.f210302f), Integer.valueOf(aVar.f210303g), Integer.valueOf(aVar.f210304h), Integer.valueOf(aVar.f210305i), Integer.valueOf(aVar.f210306j), Integer.valueOf(aVar.f210307k));
        f.INSTANCE.c(15467, Long.valueOf(j16), aVar.f210298b, Integer.valueOf(aVar.f210299c), Integer.valueOf(aVar.f210300d), Integer.valueOf(aVar.f210301e), Integer.valueOf(aVar.f210302f), Integer.valueOf(aVar.f210303g), Integer.valueOf(aVar.f210304h), Integer.valueOf(aVar.f210305i), Integer.valueOf(aVar.f210306j), Integer.valueOf(aVar.f210307k));
    }

    public void b(ce0.a aVar, c cVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cVar != null) {
            m2.j("MicroMsg.ImageReporter", "reportPerformance sessionId: %d, fps.maxFps: %f, fps.minFps: %f, fps.averageFps: %f, memory.memoryUsedWhenInit: %f, memory.currentMaxUsedMemory: %f, memory.currentMinUsedMemory: %f, memory.averUsed: %f, memory.currentVarianceSum: %f", Long.valueOf(jCurrentTimeMillis), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(cVar.f23149d), Double.valueOf(cVar.f23150e), Double.valueOf(cVar.f23151f), Double.valueOf(cVar.f23153h), Double.valueOf(cVar.f23152g));
            f.INSTANCE.c(15471, Long.valueOf(jCurrentTimeMillis), Integer.valueOf((int) 0.0d), Integer.valueOf((int) 0.0d), Integer.valueOf((int) 0.0d), Integer.valueOf((int) cVar.f23149d), Integer.valueOf((int) cVar.f23150e), Integer.valueOf((int) cVar.f23153h), Integer.valueOf((int) cVar.f23152g), 1);
        }
    }
}
