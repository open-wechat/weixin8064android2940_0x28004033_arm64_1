package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425544d;

    /* renamed from: e */
    public final /* synthetic */ ao3.l f425545e;

    public h(m mVar, ao3.l lVar) {
        this.f425544d = mVar;
        this.f425545e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425544d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onTaskFinish isCancelled and ignore", null);
        } else {
            mVar.f425559a.g(this.f425545e);
        }
    }
}
