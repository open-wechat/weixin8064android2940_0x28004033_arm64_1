package u75;

import android.content.Context;
import com.tencent.pigeon.voipmp.TalkState;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public final class f6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f370953d;

    public f6(o6 o6Var) {
        this.f370953d = o6Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        if (this.f370953d.f371106v == TalkState.TALKING) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int iL = dh.m.l(context);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocateDirect.order(byteOrder).clear();
            byteBufferAllocateDirect.putShort((short) iL);
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            f0Var.C(this.f370953d.f371108x, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "batTemp = " + iL, null);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            int i16 = dh.m.i(context2);
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect2.order(byteOrder).clear();
            byteBufferAllocateDirect2.putShort((short) i16);
            f0Var.C(this.f370953d.f371109y, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "batQuan = " + i16, null);
            boolean zA = nd4.d.a();
            ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect3.order(byteOrder).clear();
            byteBufferAllocateDirect3.putShort(zA ? (short) 1 : (short) 0);
            f0Var.C(this.f370953d.f371110z, byteBufferAllocateDirect3, byteBufferAllocateDirect3.capacity());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "lowBat = " + (zA ? 1 : 0), null);
            if (wg.t.f391875k == null) {
                synchronized ("Matrix.battery.LifeCycle") {
                    if (wg.t.f391875k == null) {
                        throw new IllegalStateException("Call #init() first!".toString());
                    }
                }
            }
            wg.t tVar = wg.t.f391875k;
            kotlin.jvm.internal.o.d(tVar);
            boolean zD = tVar.c().d();
            ByteBuffer byteBufferAllocateDirect4 = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect4.order(byteOrder).clear();
            byteBufferAllocateDirect4.putShort(zD ? (short) 1 : (short) 0);
            f0Var.C(this.f370953d.B, byteBufferAllocateDirect4, byteBufferAllocateDirect4.capacity());
            o6 o6Var = this.f370953d;
            int[] iArrP = dh.m.p();
            int[] iArrC = vn.r.c();
            float fD = 1.0f / vn.t.d();
            int i17 = 0;
            if (iArrP.length > 0 && iArrC.length > 0) {
                float f16 = 0.0f;
                while (i17 < iArrP.length) {
                    try {
                        f16 += ((100 * fD) * iArrP[i17]) / iArrC[i17];
                    } catch (Exception unused) {
                    }
                    i17++;
                }
                i17 = (int) f16;
            }
            ByteBuffer byteBufferAllocateDirect5 = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect5.order(ByteOrder.LITTLE_ENDIAN).clear();
            byteBufferAllocateDirect5.putShort((short) i17);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(o6Var.A, byteBufferAllocateDirect5, byteBufferAllocateDirect5.capacity());
        }
    }
}
