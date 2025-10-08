package com.tencent.mm.plugin.finder.view;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class mk extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qk f124647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f124648b;

    public mk(qk qkVar, di5.l lVar) {
        this.f124647a = qkVar;
        this.f124648b = lVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec decoder, int i16) {
        kotlin.jvm.internal.o.g(decoder, "decoder");
        com.tencent.mm.sdk.platformtools.m2.j(this.f124647a.f124847c, "lxl onInputBufferAvailable", null);
        qk qkVar = this.f124647a;
        synchronized (qkVar.f124848d) {
            if (i16 >= 0) {
                try {
                    ByteBuffer inputBuffer = decoder.getInputBuffer(i16);
                    fo.c cVarA = qkVar.a();
                    kotlin.jvm.internal.o.d(inputBuffer);
                    int iF = cVarA.f(inputBuffer, 0);
                    if (iF < 0) {
                        com.tencent.mm.sdk.platformtools.m2.j(qkVar.f124847c, "lxl queueInputBuffer BUFFER_FLAG_END_OF_STREAM", null);
                        decoder.queueInputBuffer(i16, 0, 0, 0L, 4);
                    } else {
                        decoder.queueInputBuffer(i16, 0, iF, qkVar.a().b(), 0);
                        qkVar.a().a();
                        com.tencent.mm.sdk.platformtools.m2.j(qkVar.f124847c, "lxl queueInputBuffer " + (qkVar.a().b() / 1000), null);
                    }
                    if (qkVar.f124859o) {
                        qkVar.f124848d.wait();
                        qkVar.f124859o = false;
                    }
                } finally {
                }
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec decoder, int i16, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(decoder, "decoder");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        com.tencent.mm.sdk.platformtools.m2.j(this.f124647a.f124847c, "lxl onOutputBufferAvailable", null);
        try {
            if (i16 == -3 || i16 == -2 || i16 == -1) {
                decoder.releaseOutputBuffer(i16, false);
                return;
            }
            if (i16 >= 0 && (bufferInfo.flags & 4) == 0) {
                long j16 = bufferInfo.presentationTimeUs;
                qk qkVar = this.f124647a;
                long j17 = 1000;
                if (j16 >= qkVar.f124856l * j17) {
                    decoder.releaseOutputBuffer(i16, true);
                    this.f124648b.invoke(Long.valueOf(bufferInfo.presentationTimeUs));
                    com.tencent.mm.sdk.platformtools.m2.j(this.f124647a.f124847c, "lxl releaseOutputBuffer " + (bufferInfo.presentationTimeUs / j17) + ", render!", null);
                    qk qkVar2 = this.f124647a;
                    synchronized (qkVar2.f124848d) {
                        qkVar2.f124859o = true;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(qkVar.f124847c, "lxl releaseOutputBuffer " + (bufferInfo.presentationTimeUs / j17) + ", no", null);
                    decoder.releaseOutputBuffer(i16, false);
                }
                this.f124647a.f124858n = bufferInfo.presentationTimeUs;
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f124647a.f124847c, "lxl releaseOutputBuffer BUFFER_FLAG_END_OF_STREAM", null);
            decoder.releaseOutputBuffer(i16, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f124647a.f124847c, th6, "lxl onOutputBufferAvailable exception", new Object[0]);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
    }
}
