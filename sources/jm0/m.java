package jm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class m extends MediaCodec.Callback {

    /* renamed from: a */
    public final /* synthetic */ p f280986a;

    public m(p pVar) {
        this.f280986a = pVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        p pVar = this.f280986a;
        m2.e(pVar.f280989j, "codec Error, e:" + e16, null);
        if (pVar.f280960f) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEncodeFrameFailedAsyncOnError", null);
            g0.INSTANCE.B(986L, 81L, 1L);
        }
        pVar.e();
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        m2.j(this.f280986a.f280989j, "onInputBufferAvailable, index:" + i16, null);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec codec, int i16, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        p pVar = this.f280986a;
        String str = pVar.f280989j;
        try {
            if (i16 < 0) {
                pVar.f280990k.s(i16, false);
                return;
            }
            ByteBuffer byteBufferM = pVar.f280990k.m(i16);
            if ((bufferInfo.flags & 2) != 0) {
                m2.j(pVar.f280989j, "codec config!", null);
            }
            if ((bufferInfo.flags & 4) != 0) {
                m2.j(pVar.f280989j, "encode end of stream", null);
                pVar.e();
            } else if (bufferInfo.size != 0) {
                byteBufferM.position(bufferInfo.offset);
                byteBufferM.limit(bufferInfo.offset + bufferInfo.size);
                pVar.d(byteBufferM, bufferInfo);
                pVar.f280990k.r(i16, bufferInfo.presentationTimeUs);
            }
        } catch (Exception e16) {
            m2.n(pVar.f280989j, e16, "onOutputBufferAvailable error", new Object[0]);
            if (pVar.f280960f) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEncodeFrameFailed", null);
                g0.INSTANCE.B(986L, 77L, 1L);
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        p pVar = this.f280986a;
        m2.j(pVar.f280989j, "encoder output format changed " + pVar.f280990k.o(), null);
    }
}
