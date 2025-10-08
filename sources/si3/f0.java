package si3;

import android.os.SystemClock;
import com.tencent.maas.camerafun.MJAudioFrame;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final /* synthetic */ class f0 extends kotlin.jvm.internal.m implements di5.p {
    public f0(Object obj) {
        super(2, obj, n0.class, "onReceiveAudioFrame", "onReceiveAudioFrame([BI)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        byte[] p06 = (byte[]) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(p06, "p0");
        n0 n0Var = (n0) this.receiver;
        s0 s0Var = n0Var.f356609w;
        if (s0Var != null) {
            b bVar = n0Var.f356610x;
            bVar.a(iIntValue);
            ArrayList arrayList = bVar.f356521a;
            int i16 = bVar.f356522b;
            bVar.f356522b = i16 + 1;
            Object obj3 = arrayList.get(i16 % arrayList.size());
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            ByteBuffer byteBuffer = (ByteBuffer) obj3;
            byteBuffer.clear();
            byteBuffer.put(p06, 0, iIntValue);
            byteBuffer.position(0);
            a aVar = s0Var.f356627a;
            int i17 = aVar.f356516b;
            int i18 = (iIntValue / i17) / 2;
            int i19 = aVar.f356517c;
            int i26 = aVar.f356515a;
            int i27 = ((i19 * i26) * i17) / 1000;
            long j16 = 1411200000 / i26;
            MJTime mJTime = n0Var.f356611y;
            n0Var.f356611y = mJTime == null ? MJTime.fromNanoseconds(SystemClock.elapsedRealtimeNanos()) : mJTime.add(new MJTime(i18 * j16));
            MJAudioFrame mJAudioFrame = new MJAudioFrame(qf.b.I16, aVar.f356515a, aVar.f356516b == 1 ? qf.a.Mono : qf.a.Stereo, i18, new MJTimeRange(n0Var.f356611y, MJTime.fromNanoseconds(aVar.f356517c * 1000000)), byteBuffer);
            zj0.p0 p0Var = n0Var.f356595f;
            if (p0Var != null) {
                p0Var.C0(mJAudioFrame);
            }
        }
        return oh5.f0.f319900a;
    }
}
