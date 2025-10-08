package f95;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import d95.p;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements p {

    /* renamed from: a, reason: collision with root package name */
    public final c95.c f227562a;

    /* renamed from: b, reason: collision with root package name */
    public final int f227563b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f227564c;

    /* renamed from: d, reason: collision with root package name */
    public final int f227565d;

    /* renamed from: e, reason: collision with root package name */
    public int f227566e;

    public e(c95.c engineOp, boolean z16, int i16) {
        o.g(engineOp, "engineOp");
        this.f227562a = engineOp;
        this.f227563b = i16;
        this.f227564c = ByteBuffer.allocateDirect(0);
        this.f227565d = z16 ? 19 : 18;
    }

    @Override // d95.p
    public void a(ByteBuffer buffer, MediaCodec.BufferInfo info) {
        o.g(buffer, "buffer");
        o.g(info, "info");
        int i16 = info.flags;
        if (i16 == 2) {
            if (info.size != this.f227564c.capacity()) {
                this.f227564c = ByteBuffer.allocateDirect(info.size);
            }
            this.f227564c.clear();
            buffer.clear();
            buffer.position(info.offset);
            buffer.limit(info.offset + info.size);
            this.f227564c.put(buffer);
            return;
        }
        if (i16 == 1) {
            this.f227564c.clear();
            c95.c cVar = this.f227562a;
            ByteBuffer spsArray = this.f227564c;
            o.f(spsArray, "spsArray");
            cVar.a(spsArray, this.f227563b, 2, this.f227565d, c.f227560d);
        }
        buffer.clear();
        buffer.position(info.offset);
        buffer.limit(info.offset + info.size);
        this.f227562a.a(buffer, this.f227563b, info.flags, this.f227565d, d.f227561d);
        int i17 = this.f227566e + 1;
        this.f227566e = i17;
        if (i17 % 60 == 0) {
            m2.j("MicroMsg.HW.ILinkVoIPEncodeDataCallbackProxy", "onOutputBufferAvailable: send data " + this.f227566e + " for " + this.f227563b, null);
        }
    }

    @Override // d95.p
    public void b(ByteBuffer buffer, l callback) {
        o.g(buffer, "buffer");
        o.g(callback, "callback");
        throw new RuntimeException("encoder not call this func");
    }
}
