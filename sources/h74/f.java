package h74;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import rd5.t0;

/* loaded from: classes15.dex */
public final class f implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f259692a;

    public f(o oVar) {
        this.f259692a = oVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.s("MicroMsg.AudioRecorderImpl", "onRecError " + i16 + ' ' + i17, null);
    }

    @Override // wk.c
    public void b(byte[] pcm, int i16) {
        kotlin.jvm.internal.o.g(pcm, "pcm");
        o oVar = this.f259692a;
        oVar.f259710m++;
        c cVar = new c();
        cVar.f13513d = oVar.f259710m;
        cVar.notifyFieldUpdated(0);
        this.f259692a.getClass();
        double d16 = 0.0d;
        for (int i17 = 0; i17 < i16; i17 += 2) {
            double dAbs = Math.abs((short) ((pcm[i17] & 255) | ((pcm[i17 + 1] & 255) << 8)));
            if (dAbs > d16) {
                d16 = dAbs;
            }
        }
        cVar.f13514e = (float) ((d16 / 32767.0d) * 100);
        cVar.notifyFieldUpdated(1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(pcm);
        kotlin.jvm.internal.o.f(byteBufferWrap, "wrap(...)");
        cVar.f259686g = new com.tencent.unit_rc.ByteBuffer(byteBufferWrap);
        ((t0) t0.f344539d).h(new e(this.f259692a, cVar, i16), "MicroMsg.AudioRecorderImpl");
    }
}
