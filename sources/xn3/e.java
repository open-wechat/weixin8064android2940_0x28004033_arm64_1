package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425530d;

    /* renamed from: e */
    public final /* synthetic */ d0 f425531e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f425532f;

    public e(m mVar, d0 d0Var, di5.l lVar) {
        this.f425530d = mVar;
        this.f425531e = d0Var;
        this.f425532f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425530d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onAddScanProductResultForFullImage isCancelled and ignore", null);
        } else {
            mVar.f425559a.i(this.f425531e, this.f425532f);
        }
    }
}
