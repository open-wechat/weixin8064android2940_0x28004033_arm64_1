package kn0;

import android.media.MediaCodec;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import i31.i$$e;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class h implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ j f291634d;

    public h(j jVar) {
        this.f291634d = jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v40.z zVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        byteBuffer.position(0);
        if (byteBuffer.remaining() >= bufferInfo.size) {
            s sVar = this.f291634d.f291638d;
            if (sVar.f291698i != null) {
                long j16 = bufferInfo.presentationTimeUs;
                if ((bufferInfo.flags & 1) > 0 && (zVar = sVar.H) != null) {
                    p31.c cVar = (p31.c) zVar;
                    synchronized (cVar) {
                        p31.l0 l0Var = cVar.f323987a.f323996d;
                        if (l0Var != null) {
                            ((i$$e) l0Var).a(j16 / 1000);
                        }
                    }
                }
                s sVar2 = this.f291634d.f291638d;
                if (sVar2.f291704o.f389237a == w63.l.Stop) {
                    m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] writeH264Data, already stop", null);
                } else {
                    com.tencent.mm.plugin.sight.base.h hVar = sVar2.f291706q;
                    int i16 = bufferInfo.size;
                    long j17 = bufferInfo.presentationTimeUs;
                    hVar.getClass();
                    synchronized (com.tencent.mm.plugin.sight.base.h.f152662c) {
                        SightVideoJNI.writeH264Data(hVar.f152663a, byteBuffer, i16, j17);
                    }
                    this.f291634d.f291638d.U++;
                }
            }
        }
        return null;
    }
}
