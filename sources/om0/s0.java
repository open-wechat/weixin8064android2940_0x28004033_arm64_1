package om0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ w0 f320803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(w0 w0Var) {
        super(3);
        this.f320803d = w0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ByteBuffer data = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        MediaFormat format = (MediaFormat) obj3;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        kotlin.jvm.internal.o.g(format, "format");
        b1 b1Var = this.f320803d.f320822c;
        if (b1Var != null) {
            b1Var.c(data, bufferInfo, format);
        }
        return oh5.f0.f319900a;
    }
}
