package xn3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425548d;

    /* renamed from: e */
    public final /* synthetic */ a0 f425549e;

    /* renamed from: f */
    public final /* synthetic */ int f425550f;

    /* renamed from: g */
    public final /* synthetic */ long f425551g;

    /* renamed from: h */
    public final /* synthetic */ int f425552h;

    /* renamed from: i */
    public final /* synthetic */ int f425553i;

    /* renamed from: m */
    public final /* synthetic */ String f425554m;

    public j(m mVar, a0 a0Var, int i16, long j16, int i17, int i18, String str) {
        this.f425548d = mVar;
        this.f425549e = a0Var;
        this.f425550f = i16;
        this.f425551g = j16;
        this.f425552h = i17;
        this.f425553i = i18;
        this.f425554m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425548d;
        if (mVar.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onUploadFailed isCancelled and ignore", null);
        } else {
            mVar.f425559a.b(this.f425549e, this.f425550f, this.f425551g, this.f425552h, this.f425553i, this.f425554m);
        }
    }
}
