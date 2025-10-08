package om0;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w0 f320818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var) {
        super(2);
        this.f320818d = w0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ByteBuffer data = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        w0 w0Var = this.f320818d;
        b1 b1Var = w0Var.f320822c;
        if (b1Var != null) {
            b1Var.e(data, bufferInfo);
        }
        m2.j("MicroMsg.TimeCost", "onFrameDraw : " + w0Var.f320824e, null);
        return oh5.f0.f319900a;
    }
}
