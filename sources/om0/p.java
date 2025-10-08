package om0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ v f320758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar) {
        super(4);
        this.f320758d = vVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj2).longValue();
        ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g((MediaCodec.BufferInfo) obj3, "<anonymous parameter 2>");
        String str = this.f320758d.f320814g;
        StringBuilder sb6 = new StringBuilder("onDecode, format:");
        im0.g gVar = this.f320758d.f320809b;
        sb6.append(gVar != null ? gVar.f270880g : null);
        sb6.append(", pts:");
        sb6.append(jLongValue);
        m2.j(str, sb6.toString(), null);
        v vVar = this.f320758d;
        synchronized (vVar.f320812e) {
            im0.g gVar2 = vVar.f320809b;
            MediaFormat mediaFormat = gVar2 != null ? gVar2.f270880g : null;
            if (!vVar.f320811d) {
                m2.j(vVar.f320814g, "stopDecoder", null);
                im0.g gVar3 = vVar.f320809b;
                if (gVar3 != null) {
                    gVar3.c();
                }
                HandlerThread handlerThread = vVar.f320815h;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                vVar.f320813f.post(new o(vVar, mediaFormat));
                vVar.f320811d = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
