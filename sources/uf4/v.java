package uf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f372704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f372705e;

    public v(w wVar, CancellationSignal cancellationSignal, String str) {
        this.f372704d = cancellationSignal;
        this.f372705e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CancellationSignal cancellationSignal = this.f372704d;
        if (cancellationSignal == null || cancellationSignal.isCanceled()) {
            return;
        }
        m2.j("MicroMsg.WalletLuckyMoneyStg", "do cancel query: %s", this.f372705e);
        cancellationSignal.cancel();
    }
}
