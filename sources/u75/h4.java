package u75;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class h4 implements com.tencent.mm.plugin.voipmp.platform.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m4 f370991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jt.r0 f370992b;

    public h4(m4 m4Var, jt.r0 r0Var) {
        this.f370991a = m4Var;
        this.f370992b = r0Var;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.w
    public final void complete() {
        jt.r0 it = this.f370992b;
        kotlin.jvm.internal.o.f(it, "$it");
        this.f370991a.getClass();
        StringBuilder sb6 = new StringBuilder("notifyAudioDeviceChangeToEngine deviceType:");
        int i16 = it.f284104a;
        sb6.append(i16);
        sb6.append(", deviceName:");
        sb6.append(it.f284105b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", sb6.toString(), null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect.put((byte) 0);
        byteBufferAllocateDirect.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect2.put((byte) 1);
        byteBufferAllocateDirect2.position(0);
        if (i16 == 1) {
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(401, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        } else {
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(402, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
        }
        if (i16 != 3 && i16 != 4) {
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            f0Var.C(425, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            f0Var.C(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            f0Var.C(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
            return;
        }
        com.tencent.mm.plugin.voipmp.platform.f0 f0Var2 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
        f0Var2.C(425, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        if (i16 == 3) {
            f0Var2.C(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        } else {
            f0Var2.C(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
        }
    }
}
