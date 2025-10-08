package com.tencent.mm.modelvideoh265toh264;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f67599d;

    public o(r rVar) {
        this.f67599d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f67599d;
        m2.j("MicroMsg.VideoTranscoder", "waitEncoderFinish: %s %s %s ", rVar.f67618l, Boolean.valueOf(rVar.f67617k), rVar.f67620n);
        if (!rVar.f67617k) {
            p pVar = rVar.f67620n;
            if (pVar != null) {
                try {
                    pVar.quit();
                    rVar.f67620n.join();
                    rVar.f67620n = null;
                    return;
                } catch (Exception e16) {
                    m2.n("MicroMsg.VideoTranscoder", e16, "waitEncoderFinish, join error: %s", e16.getMessage());
                    return;
                }
            }
            return;
        }
        q qVar = rVar.f67618l;
        if (qVar != null) {
            qVar.f67604g = true;
            try {
                Future future = qVar.f210798d;
                if (future == null || future.isCancelled()) {
                    return;
                }
                qVar.f210798d.get();
            } catch (Exception e17) {
                m2.n("MicroMsg.VideoTranscoder", e17, "waitEncoderFinish, join error: %s", e17.getMessage());
            }
        }
    }
}
