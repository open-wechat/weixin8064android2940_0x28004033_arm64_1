package gm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import oh5.f0;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ d0 f254349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(d0 d0Var) {
        super(3);
        this.f254349d = d0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ByteBuffer pcmData = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        MediaFormat desMediaFormat = (MediaFormat) obj3;
        kotlin.jvm.internal.o.g(pcmData, "pcmData");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        kotlin.jvm.internal.o.g(desMediaFormat, "desMediaFormat");
        d0.a(this.f254349d, pcmData, bufferInfo, desMediaFormat);
        return f0.f319900a;
    }
}
