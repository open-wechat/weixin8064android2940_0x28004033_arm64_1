package w75;

import com.tencent.mm.plugin.voipmp.platform.f0;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements k85.b {
    @Override // k85.b
    public boolean a(ByteBuffer buffer, int i16) {
        o.g(buffer, "buffer");
        buffer.clear();
        return f0.f167272b.i(buffer, i16) >= 0;
    }
}
