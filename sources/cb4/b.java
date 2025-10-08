package cb4;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec.BufferInfo f21799a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f21800b;

    public b(MediaCodec.BufferInfo bufferInfo, ByteBuffer buffer) {
        o.g(bufferInfo, "bufferInfo");
        o.g(buffer, "buffer");
        this.f21799a = bufferInfo;
        this.f21800b = buffer;
    }
}
