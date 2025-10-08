package t85;

import com.tencent.mm.plugin.voipmp.platform.f0;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class w implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f362420a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f362421b;

    public w(y yVar, b bVar) {
        this.f362420a = yVar;
        this.f362421b = bVar;
    }

    @Override // com.tencent.mm.plugin.voip.model.b
    public final int a(byte[] bArr, int i16) {
        y yVar = this.f362420a;
        if (yVar.f362429b.capacity() < i16) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            kotlin.jvm.internal.o.f(byteBufferAllocateDirect, "allocateDirect(...)");
            yVar.f362429b = byteBufferAllocateDirect;
        }
        yVar.f362429b.clear();
        ByteBuffer buffer = yVar.f362429b;
        ((p) this.f362421b).getClass();
        kotlin.jvm.internal.o.g(buffer, "buffer");
        buffer.clear();
        if (!(f0.f167272b.i(buffer, i16) >= 0)) {
            return -1;
        }
        yVar.f362429b.get(bArr);
        return 0;
    }
}
