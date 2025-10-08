package vh4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import r90.v3;

/* loaded from: classes4.dex */
public final class c0 implements xu0.d {

    /* renamed from: a */
    public final gj4.j f381818a;

    /* renamed from: b */
    public final y2 f381819b;

    /* renamed from: c */
    public final String f381820c;

    /* renamed from: d */
    public final String f381821d;

    /* renamed from: e */
    public final String f381822e;

    public c0(gj4.j env, y2 msg, String filePath, String scanUrl, String uxInfo) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(scanUrl, "scanUrl");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        this.f381818a = env;
        this.f381819b = msg;
        this.f381820c = filePath;
        this.f381821d = scanUrl;
        this.f381822e = uxInfo;
    }

    @Override // xu0.d
    public void a(boolean z16, Object[] objArr) {
        String str = this.f381821d;
        try {
            m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "ImageLoader downloadImage, isSuccess is " + z16 + ", scanUrl is " + str + ", filePath is " + this.f381820c, null);
            if (z16) {
                e0.f381829d.e(this.f381818a, this.f381819b, this.f381820c, this.f381821d, this.f381822e);
            } else {
                ((q90.l) ((v3) n0.c(v3.class))).aa(this.f381822e, 1, str, 0);
                this.f381818a.f247399d.c(this.f381819b.f247558c, "startAdQRScan:failed. Image download failed", null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebSearch.StartAdQRScanJSApi", "onImageDownload, exp is " + th6, null);
        }
    }
}
