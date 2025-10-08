package t85;

import com.tencent.mm.plugin.voipmp.platform.f0;
import java.nio.ByteBuffer;
import rd5.t0;

/* loaded from: classes13.dex */
public final class j implements wk.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f362401a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f362402b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f362403c;

    public j(k kVar, d dVar, e eVar) {
        this.f362401a = kVar;
        this.f362402b = dVar;
        this.f362403c = eVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        if (i17 == 15) {
            if (eo.h.c(31)) {
                ((t0) t0.f344539d).B(new g(this.f362403c));
            } else {
                ((t0) t0.f344539d).B(new i(this.f362403c));
            }
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        if (bArr != null) {
            k kVar = this.f362401a;
            if (kVar.f362405b.capacity() < bArr.length) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                kotlin.jvm.internal.o.f(byteBufferAllocateDirect, "allocateDirect(...)");
                kVar.f362405b = byteBufferAllocateDirect;
            }
            kVar.f362405b.clear();
            kVar.f362405b.put(bArr);
            kVar.f362405b.limit(bArr.length);
            ByteBuffer buf = kVar.f362405b;
            ((q) this.f362402b).getClass();
            kotlin.jvm.internal.o.g(buf, "buf");
            buf.clear();
            f0.f167272b.y(buf, buf.capacity());
        }
    }
}
