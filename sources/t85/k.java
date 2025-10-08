package t85;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class k implements f {

    /* renamed from: a, reason: collision with root package name */
    public wk.w f362404a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f362405b;

    public k() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        kotlin.jvm.internal.o.f(byteBufferAllocateDirect, "allocateDirect(...)");
        this.f362405b = byteBufferAllocateDirect;
    }

    public void a() {
        m2.j("MicroMsg.VoIPMPAudioCapturer", "release", null);
        wk.w wVar = this.f362404a;
        if (wVar != null) {
            wVar.l();
        }
        this.f362404a = null;
        this.f362405b.clear();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        kotlin.jvm.internal.o.f(byteBufferAllocateDirect, "allocateDirect(...)");
        this.f362405b = byteBufferAllocateDirect;
    }
}
