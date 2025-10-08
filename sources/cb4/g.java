package cb4;

import android.media.MediaCodec;
import com.tencent.mm.mediaplus.VideoSoftDecoderJni;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f21835d;

    /* renamed from: e */
    public final /* synthetic */ int f21836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, int i16) {
        super(0);
        this.f21835d = lVar;
        this.f21836e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f21835d;
        int iA = lVar.f21850i.a(0L);
        if (iA >= 0) {
            b bVarC = lVar.f21850i.c(iA);
            int iB = lVar.f21851j.b(0L);
            if (iB >= 0) {
                if (VideoSoftDecoderJni.nDecodeSample(lVar.f21853l, bVarC.f21800b, this.f21836e) > 0) {
                    int iNGetLineSize = VideoSoftDecoderJni.nGetLineSize(lVar.f21853l);
                    d dVar = lVar.f21852k;
                    if (dVar != null) {
                        int i16 = lVar.f21846e;
                        dVar.f21811a = iNGetLineSize;
                        dVar.f21812b = i16;
                    }
                    lVar.f21851j.f21802b = VideoSoftDecoderJni.nGetOutputBufferSize(lVar.f21853l);
                    b bVarC2 = lVar.f21851j.c(iB);
                    ByteBuffer byteBuffer = bVarC2.f21800b;
                    byteBuffer.position(0);
                    int iNGetOutputBuffer = VideoSoftDecoderJni.nGetOutputBuffer(lVar.f21853l, byteBuffer);
                    long j16 = bVarC.f21799a.presentationTimeUs;
                    MediaCodec.BufferInfo bufferInfo = bVarC2.f21799a;
                    bufferInfo.presentationTimeUs = j16;
                    bufferInfo.size = iNGetOutputBuffer;
                    byteBuffer.position(0);
                    byteBuffer.limit(iNGetOutputBuffer);
                    c cVar = lVar.f21851j;
                    ReentrantLock reentrantLock = cVar.f21804d;
                    reentrantLock.lock();
                    try {
                        cVar.f21808h++;
                        cVar.f21805e.signalAll();
                        reentrantLock.unlock();
                    } finally {
                    }
                } else {
                    c cVar2 = lVar.f21851j;
                    cVar2.f21804d.lock();
                    try {
                        cVar2.f21807g--;
                        cVar2.f21806f.signalAll();
                    } finally {
                    }
                }
                lVar.f21850i.d();
            }
        }
        return f0.f319900a;
    }
}
