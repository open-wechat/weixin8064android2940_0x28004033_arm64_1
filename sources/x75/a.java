package x75;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f421336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k85.b f421337b;

    public a(c cVar, k85.b bVar) {
        this.f421336a = cVar;
        this.f421337b = bVar;
    }

    @Override // com.tencent.mm.plugin.voip.model.b
    public final int a(byte[] bArr, int i16) {
        c cVar = this.f421336a;
        if (cVar.f421346c.capacity() < i16) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            o.f(byteBufferAllocateDirect, "allocateDirect(...)");
            cVar.f421346c = byteBufferAllocateDirect;
        }
        cVar.f421346c.clear();
        if (!this.f421337b.a(cVar.f421346c, i16)) {
            return -1;
        }
        cVar.f421346c.get(bArr);
        return 0;
    }
}
