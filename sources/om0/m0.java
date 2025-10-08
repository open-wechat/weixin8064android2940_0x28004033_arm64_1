package om0;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r0 f320753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var) {
        super(2);
        this.f320753d = r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oh5.f0 f0Var;
        di5.p pVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        kotlin.jvm.internal.o.g(byteBuffer, "byteBuffer");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        m2.j(this.f320753d.f320795t, "onEncode: " + this.f320753d.Y + ", isDecodeEnd:" + this.f320753d.f320775e0 + ", drawFrameCount:" + this.f320753d.Z + ", decodeFrameCount:" + this.f320753d.X + ", " + bufferInfo.presentationTimeUs, null);
        r0 r0Var = this.f320753d;
        r0Var.Y = r0Var.Y + 1;
        w0 w0Var = r0Var.Q;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (w0Var == null || (pVar = w0Var.f320831l) == null) {
            f0Var = null;
        } else {
            ((v0) pVar).invoke(byteBuffer, bufferInfo);
            f0Var = f0Var2;
        }
        kotlin.jvm.internal.o.d(f0Var);
        r0.e(this.f320753d);
        if (this.f320753d.f320767a0 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f320753d.f320767a0;
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markFrameHandlingTime time:" + jCurrentTimeMillis, null);
            if (jCurrentTimeMillis < 1000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 130L, 1L);
            } else if (jCurrentTimeMillis < 2000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 131L, 1L);
            } else if (jCurrentTimeMillis < 3000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 132L, 1L);
            } else if (jCurrentTimeMillis < 4000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 133L, 1L);
            } else if (jCurrentTimeMillis < 5000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 134L, 1L);
            } else if (jCurrentTimeMillis < 6000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 135L, 1L);
            } else if (jCurrentTimeMillis < 7000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 136L, 1L);
            } else if (jCurrentTimeMillis < 8000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 137L, 1L);
            } else if (jCurrentTimeMillis < 9000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 138L, 1L);
            } else if (jCurrentTimeMillis < 10000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 139L, 1L);
            } else if (jCurrentTimeMillis < 15000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 140L, 1L);
            } else if (jCurrentTimeMillis < 20000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 141L, 1L);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 142L, 1L);
            }
        }
        this.f320753d.f320767a0 = System.currentTimeMillis();
        this.f320753d.f320783i0.b();
        ((rd5.t0) rd5.t0.f344539d).j(this.f320753d.f320783i0, r2.f320773d0);
        return f0Var2;
    }
}
