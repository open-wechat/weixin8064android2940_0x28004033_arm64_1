package x75;

import com.tencent.mm.plugin.voipmp.platform.f0;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes13.dex */
public final class g implements wk.c {

    /* renamed from: a */
    public final /* synthetic */ h f421351a;

    /* renamed from: b */
    public final /* synthetic */ k85.d f421352b;

    /* renamed from: c */
    public final /* synthetic */ k85.e f421353c;

    public g(h hVar, k85.d dVar, k85.e eVar) {
        this.f421351a = hVar;
        this.f421352b = dVar;
        this.f421353c = eVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        if (i17 == 15) {
            if (eo.h.c(31)) {
                ((t0) t0.f344539d).B(new d(this.f421353c));
            } else {
                ((t0) t0.f344539d).B(new f(this.f421353c));
            }
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        if (bArr != null) {
            h hVar = this.f421351a;
            if (hVar.f421355b.capacity() < bArr.length) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                o.f(byteBufferAllocateDirect, "allocateDirect(...)");
                hVar.f421355b = byteBufferAllocateDirect;
            }
            hVar.f421355b.clear();
            hVar.f421355b.put(bArr);
            hVar.f421355b.limit(bArr.length);
            ByteBuffer buf = hVar.f421355b;
            ((w75.c) this.f421352b).getClass();
            o.g(buf, "buf");
            buf.clear();
            f0.f167272b.y(buf, buf.capacity());
        }
    }
}
