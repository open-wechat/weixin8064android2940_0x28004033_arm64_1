package t85;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import jt.r0;

/* loaded from: classes13.dex */
public final class z implements com.tencent.mm.plugin.voipmp.platform.w {

    /* renamed from: a */
    public final /* synthetic */ c0 f362431a;

    /* renamed from: b */
    public final /* synthetic */ r0 f362432b;

    public z(c0 c0Var, r0 r0Var) {
        this.f362431a = c0Var;
        this.f362432b = r0Var;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.w
    public final void complete() {
        this.f362431a.getClass();
        StringBuilder sb6 = new StringBuilder("notifyAudioDeviceChangeToEngine deviceType:");
        r0 r0Var = this.f362432b;
        sb6.append(r0Var.f284104a);
        sb6.append(", deviceName:");
        sb6.append(r0Var.f284105b);
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioRouter", sb6.toString(), null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect.put((byte) 0);
        byteBufferAllocateDirect.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect2.put((byte) 1);
        byteBufferAllocateDirect2.position(0);
        int i16 = r0Var.f284104a;
        if (i16 == 1) {
            f0.f167272b.C(401, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        } else {
            f0.f167272b.C(402, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
        }
        if (i16 != 3 && i16 != 4) {
            f0 f0Var = f0.f167272b;
            f0Var.C(425, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            f0Var.C(l1.CTRL_INDEX, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            f0Var.C(m0.CTRL_INDEX, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            return;
        }
        f0 f0Var2 = f0.f167272b;
        f0Var2.C(425, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        if (i16 == 3) {
            f0Var2.C(l1.CTRL_INDEX, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        } else {
            f0Var2.C(m0.CTRL_INDEX, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        }
    }
}
