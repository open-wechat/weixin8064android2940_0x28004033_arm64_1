package m83;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.r3;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ByteBuffer f303496d;

    /* renamed from: e */
    public final /* synthetic */ int f303497e;

    /* renamed from: f */
    public final /* synthetic */ int f303498f;

    public r0(q83.g gVar, ByteBuffer byteBuffer, int i16, int i17) {
        this.f303496d = byteBuffer;
        this.f303497e = i16;
        this.f303498f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ByteBuffer byteBuffer = this.f303496d;
        int i16 = this.f303497e;
        int i17 = this.f303498f;
        boolean z16 = false;
        byteBuffer.position(0);
        byte[] bArr = new byte[byteBuffer.capacity()];
        byteBuffer.get(bArr);
        ((r3) e3.sa().r()).a(false);
        r3 r3Var = (r3) e3.sa().r();
        synchronized (r3Var) {
            if (r3Var.f141307b) {
                m2.j("VideoTransOutDataMuxer", "ilink onCameraFrame screen video soft", null);
                i4.INSTANCE.B(bArr, i16, i17, 132);
            } else {
                com.tencent.mm.plugin.multitalk.model.g0 g0Var = r3Var.f141306a;
                if (g0Var != null) {
                    g0Var.c();
                    StringBuilder sb6 = new StringBuilder("anlingao[multi_hw] cRsvd1: ");
                    com.tencent.mm.plugin.multitalk.model.f0 f0Var = g0Var.f141180w;
                    sb6.append((int) f0Var.f141146c);
                    m2.j("MultiAvcEncoder[HWEnc]", sb6.toString(), null);
                    if (!((f0Var.f141146c & 1) == 1)) {
                        g0Var = null;
                    }
                    if (g0Var != null) {
                        boolean z17 = g0Var.b(bArr, i16, i17, 4) >= 0;
                        m2.j("VideoTransOutDataMuxer", "ilink onCameraFrame screen video hw, success: " + z17, null);
                        if (!z17) {
                            g0Var.a(8, true, false, true);
                            r3Var.f141306a = null;
                        }
                        if (z17) {
                            z16 = true;
                        }
                    }
                }
                if (!z16) {
                    m2.j("VideoTransOutDataMuxer", "ilink onCameraFrame screen video soft", null);
                    i4.INSTANCE.B(bArr, i16, i17, 132);
                }
            }
            if (!e3.sa().B() && e3.sa().f141358m) {
                e3.sa().Z(3, true);
            }
        }
    }
}
