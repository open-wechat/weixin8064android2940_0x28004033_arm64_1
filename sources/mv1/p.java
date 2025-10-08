package mv1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f307310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f307311e;

    public p(s sVar, long j16) {
        this.f307311e = sVar;
        this.f307310d = -1L;
        nh5.a.g(null, j16 >= 0);
        this.f307310d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f307310d;
        m2.s("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "Time Out Sequnence(%d)", Long.valueOf(j16));
        this.f307311e.f307318e.obtainMessage(0, Long.valueOf(j16)).sendToTarget();
    }
}
