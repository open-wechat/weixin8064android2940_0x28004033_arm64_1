package gc5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f237406d;

    public p0(r0 r0Var) {
        this.f237406d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f237406d.f237430e) {
            n0 n0Var = n0.f237399a;
            boolean zD = n0Var.d();
            m2.j("MicroMsg.WxFileDecodeQueue", "releaseWxFileQRCodeDecoder releaseQBar hasInit: %s", Boolean.valueOf(zD));
            if (zD) {
                n0Var.release();
            }
        }
    }
}
