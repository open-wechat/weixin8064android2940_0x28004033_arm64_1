package om0;

import android.media.MediaFormat;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f320764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar) {
        super(1);
        this.f320764d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MediaFormat mediaFormat = (MediaFormat) obj;
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        m2.j(this.f320764d.f320814g, "onFormatChanged, format:" + mediaFormat, null);
        v vVar = this.f320764d;
        synchronized (vVar.f320812e) {
            if (!vVar.f320811d) {
                m2.j(vVar.f320814g, "stopDecoder", null);
                im0.g gVar = vVar.f320809b;
                if (gVar != null) {
                    gVar.c();
                }
                HandlerThread handlerThread = vVar.f320815h;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                vVar.f320813f.post(new q(vVar, mediaFormat));
                vVar.f320811d = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
