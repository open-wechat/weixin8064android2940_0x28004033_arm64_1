package ck;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f24400d;

    public y(CancellationSignal cancellationSignal) {
        this.f24400d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CancellationSignal cancellationSignal = this.f24400d;
        if (cancellationSignal.isCanceled()) {
            return;
        }
        m2.j("MicroMsg.DBDataClean.VoiceInfoDataCleanWorkManager", "do cancel query", null);
        cancellationSignal.cancel();
    }
}
