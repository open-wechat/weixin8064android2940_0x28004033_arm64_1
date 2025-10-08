package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425555d;

    /* renamed from: e */
    public final /* synthetic */ a0 f425556e;

    public k(m mVar, a0 a0Var) {
        this.f425555d = mVar;
        this.f425556e = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425555d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onUploadSuccess isCancelled and ignore", null);
        } else {
            mVar.f425559a.a(this.f425556e);
        }
    }
}
