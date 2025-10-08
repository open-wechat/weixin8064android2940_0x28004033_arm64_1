package c85;

import a85.q;
import android.media.MediaCodec;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements q {

    /* renamed from: a, reason: collision with root package name */
    public final y75.c f20910a;

    /* renamed from: b, reason: collision with root package name */
    public final int f20911b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f20912c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20913d;

    /* renamed from: e, reason: collision with root package name */
    public int f20914e;

    public c(y75.c engineOp, boolean z16, int i16) {
        o.g(engineOp, "engineOp");
        this.f20910a = engineOp;
        this.f20911b = i16;
        this.f20912c = ByteBuffer.allocateDirect(0);
        this.f20913d = z16 ? 19 : 18;
    }

    @Override // a85.q
    public void a(ByteBuffer buffer, MediaCodec.BufferInfo info) {
        o.g(buffer, "buffer");
        o.g(info, "info");
        int i16 = info.flags;
        if (i16 == 2) {
            if (info.size != this.f20912c.capacity()) {
                this.f20912c = ByteBuffer.allocateDirect(info.size);
            }
            this.f20912c.clear();
            buffer.clear();
            buffer.position(info.offset);
            buffer.limit(info.offset + info.size);
            this.f20912c.put(buffer);
            return;
        }
        int i17 = this.f20913d;
        int i18 = this.f20911b;
        y75.c cVar = this.f20910a;
        if (i16 == 1) {
            this.f20912c.clear();
            ByteBuffer spsArray = this.f20912c;
            o.f(spsArray, "spsArray");
            cVar.getClass();
            cVar.f432804c.A(spsArray, spsArray.remaining(), i18, 2, i17);
        }
        buffer.clear();
        buffer.position(info.offset);
        buffer.limit(info.offset + info.size);
        int i19 = info.flags;
        cVar.getClass();
        cVar.f432804c.A(buffer, buffer.remaining(), i18, i19, i17);
        int i26 = this.f20914e + 1;
        this.f20914e = i26;
        if (i26 % 60 == 0) {
            n85.c.f309425a.i("MicroMsg.HW.ILinkVoIPEncodeDataCallbackProxy", "onOutputBufferAvailable: send data " + this.f20914e + " for " + i18, new Object[0]);
        }
    }

    @Override // a85.q
    public void b(ByteBuffer buffer, l callback) {
        o.g(buffer, "buffer");
        o.g(callback, "callback");
        throw new RuntimeException("encoder not call this func");
    }
}
