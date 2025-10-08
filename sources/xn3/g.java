package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425542d;

    /* renamed from: e */
    public final /* synthetic */ a0 f425543e;

    public g(m mVar, a0 a0Var) {
        this.f425542d = mVar;
        this.f425543e = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425542d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onRetrievalSuccess isCancelled and ignore", null);
        } else {
            mVar.f425559a.d(this.f425543e);
        }
    }
}
