package x75;

import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import wk.w;

/* loaded from: classes13.dex */
public final class h implements k85.f {

    /* renamed from: a */
    public w f421354a;

    /* renamed from: b */
    public ByteBuffer f421355b;

    public h() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        o.f(byteBufferAllocateDirect, "allocateDirect(...)");
        this.f421355b = byteBufferAllocateDirect;
    }

    public void a() {
        m2.j("MicroMsg.AudioRecorderImpl", "muteMicrophone", null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect.put((byte) 0);
        byteBufferAllocateDirect.position(0);
        f0.f167272b.C(412, byteBufferAllocateDirect, 1);
        w wVar = this.f421354a;
        if (wVar != null) {
            wVar.n(true);
        }
    }
}
