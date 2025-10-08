package ob4;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.nio.ByteBuffer;
import wk5.n0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f317683a = new a();

    public final boolean a(String src, String dest) {
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(dest, "dest");
        try {
            if (!w6.k(src)) {
                m2.j("MicroMsg.SimpleAudioExtractor", "src empty :".concat(src), null);
                return false;
            }
            w6.h(dest);
            w6.e(dest);
            long jL = w6.l(src);
            fo.c cVar = new fo.c();
            cVar.k(src);
            int iD = cVar.d();
            int i16 = 0;
            while (true) {
                if (i16 >= iD) {
                    i16 = -1;
                    break;
                }
                MediaFormat mediaFormatE = cVar.e(i16);
                kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
                String string = mediaFormatE.getString("mime");
                kotlin.jvm.internal.o.d(string);
                if (n0.y(string, "audio", false)) {
                    break;
                }
                i16++;
            }
            if (i16 == -1) {
                return false;
            }
            MediaFormat mediaFormatE2 = cVar.e(i16);
            kotlin.jvm.internal.o.f(mediaFormatE2, "getTrackFormat(...)");
            String strI = w6.i(dest, true);
            kotlin.jvm.internal.o.d(strI);
            MediaMuxer mediaMuxer = new MediaMuxer(strI, 0);
            mediaMuxer.addTrack(mediaFormatE2);
            mediaMuxer.start();
            m2.j("MicroMsg.SimpleAudioExtractor", "[extract] src = " + src + ",length:" + jL, null);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
            cVar.i(i16);
            System.currentTimeMillis();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                int iF = cVar.f(byteBufferAllocate, 0);
                if (iF < 0) {
                    mediaMuxer.stop();
                    mediaMuxer.release();
                    cVar.g();
                    System.currentTimeMillis();
                    w6.l(dest);
                    return true;
                }
                bufferInfo.offset = 0;
                bufferInfo.size = iF;
                bufferInfo.presentationTimeUs = cVar.b();
                bufferInfo.flags = cVar.f232252a.getSampleFlags();
                mediaMuxer.writeSampleData(0, byteBufferAllocate, bufferInfo);
                cVar.a();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SimpleAudioExtractor", "extract aac error:" + e16.getMessage(), null);
            return false;
        }
    }
}
