package an1;

import android.media.MediaCodec;
import java.io.IOException;
import java.nio.ByteBuffer;
import oh5.f0;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(2);
        this.f4629d = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        ByteBuffer data = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        t.b(this.f4629d, bufferInfo, data);
        return f0.f319900a;
    }
}
