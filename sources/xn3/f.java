package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425536d;

    /* renamed from: e */
    public final /* synthetic */ a0 f425537e;

    /* renamed from: f */
    public final /* synthetic */ int f425538f;

    /* renamed from: g */
    public final /* synthetic */ long f425539g;

    /* renamed from: h */
    public final /* synthetic */ int f425540h;

    /* renamed from: i */
    public final /* synthetic */ String f425541i;

    public f(m mVar, a0 a0Var, int i16, long j16, int i17, String str) {
        this.f425536d = mVar;
        this.f425537e = a0Var;
        this.f425538f = i16;
        this.f425539g = j16;
        this.f425540h = i17;
        this.f425541i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425536d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onRetrievalFailed isCancelled and ignore", null);
        } else {
            mVar.f425559a.k(this.f425537e, this.f425538f, this.f425539g, this.f425540h, this.f425541i);
        }
    }
}
