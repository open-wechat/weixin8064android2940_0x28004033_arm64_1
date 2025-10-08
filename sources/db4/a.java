package db4;

import android.media.MediaFormat;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sight.base.AudioSoftEncoder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.core.ExportRuntimeException;
import com.tencent.tav.decoder.AssetWriterAudioEncoder;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements AssetWriterAudioEncoder {

    /* renamed from: a, reason: collision with root package name */
    public MediaFormat f209825a;

    /* renamed from: b, reason: collision with root package name */
    public int f209826b;

    /* renamed from: c, reason: collision with root package name */
    public long f209827c;

    /* renamed from: d, reason: collision with root package name */
    public ExportConfig f209828d;

    /* renamed from: e, reason: collision with root package name */
    public int f209829e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f209830f;

    /* renamed from: g, reason: collision with root package name */
    public IMediaMuxer f209831g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f209832h;

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public boolean endWriteAudioSample() {
        m2.j("MicroMsg.CompositionAudioSoftEncoder", "endWriteAudioSample: ", null);
        ByteBuffer byteBuffer = this.f209830f;
        if (byteBuffer == null) {
            o.o("dataBuffer");
            throw null;
        }
        int iPosition = byteBuffer.position();
        if (iPosition > 0) {
            ByteBuffer byteBuffer2 = this.f209830f;
            if (byteBuffer2 == null) {
                o.o("dataBuffer");
                throw null;
            }
            byteBuffer2.position(0);
            int i16 = this.f209826b;
            ByteBuffer byteBuffer3 = this.f209830f;
            if (byteBuffer3 == null) {
                o.o("dataBuffer");
                throw null;
            }
            AudioSoftEncoder.nWriteAudioSample(i16, byteBuffer3, iPosition, this.f209827c);
        }
        AudioSoftEncoder.nEndWriteAudioSample(this.f209826b);
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public MediaFormat getEncodeFormat() {
        MediaFormat mediaFormat = this.f209825a;
        o.d(mediaFormat);
        return mediaFormat;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public long getEncodePresentationTimeUs() {
        return this.f209827c;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public boolean isEncodeToEndOfStream() {
        return this.f209832h;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public boolean prepare(ExportConfig outputConfig, MediaFormat mediaFormat) {
        o.g(outputConfig, "outputConfig");
        o.g(mediaFormat, "mediaFormat");
        this.f209828d = outputConfig;
        this.f209825a = mediaFormat;
        int iNInit = AudioSoftEncoder.nInit(mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE), outputConfig.getAudioSampleRateHz(), outputConfig.getAudioChannelCount(), mediaFormat.getInteger("aac-profile"));
        this.f209826b = iNInit;
        int iNGetErrCode = AudioSoftEncoder.nGetErrCode(iNInit);
        int iNGetBufferSize = AudioSoftEncoder.nGetBufferSize(this.f209826b);
        this.f209829e = iNGetBufferSize;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iNGetBufferSize).order(ByteOrder.nativeOrder());
        o.f(byteBufferOrder, "order(...)");
        this.f209830f = byteBufferOrder;
        m2.j("MicroMsg.CompositionAudioSoftEncoder", "prepare: " + this.f209826b + ' ' + this.f209829e + ", " + iNGetErrCode, null);
        if (iNGetErrCode == 0) {
            return true;
        }
        throw new ExportRuntimeException(new ExportErrorStatus(-104, null, mediaFormat.toString()));
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public void release() {
        m2.j("MicroMsg.CompositionAudioSoftEncoder", "release: " + this.f209826b, null);
        AudioSoftEncoder.nDestroy(this.f209826b);
        this.f209826b = 0;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public void setMediaMuxer(IMediaMuxer iMediaMuxer) {
        this.f209831g = iMediaMuxer;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public boolean start() {
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public void stop() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean writeAudioFrame(boolean r9) {
        /*
            r8 = this;
            com.tencent.tav.decoder.muxer.IMediaMuxer r0 = r8.f209831g
            r1 = -1
            if (r0 == 0) goto La
            int r0 = r0.getAudioId()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 1
            if (r0 != r1) goto Lf
            return r2
        Lf:
            long[] r1 = new long[r2]
            r3 = 0
            r5 = 0
            r1[r5] = r3
            int r3 = r8.f209826b
            byte[] r3 = com.tencent.mm.plugin.sight.base.AudioSoftEncoder.nGetOutputBuffer(r3, r1)
            if (r3 == 0) goto L4e
            int r4 = r3.length
            if (r4 != 0) goto L23
            r4 = r2
            goto L24
        L23:
            r4 = r5
        L24:
            r4 = r4 ^ r2
            if (r4 == 0) goto L4e
            android.media.MediaCodec$BufferInfo r4 = new android.media.MediaCodec$BufferInfo
            r4.<init>()
            r6 = r1[r5]
            r4.presentationTimeUs = r6
            int r1 = r3.length
            r4.size = r1
            int r1 = r3.length
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r1)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r1 = r1.order(r6)
            r1.put(r3)
            r1.position(r5)
            com.tencent.tav.decoder.muxer.IMediaMuxer r3 = r8.f209831g
            if (r3 == 0) goto L4f
            r3.writeSampleData(r0, r1, r4)
            goto L4f
        L4e:
            r5 = r2
        L4f:
            if (r9 == 0) goto L53
            r8.f209832h = r2
        L53:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: db4.a.writeAudioFrame(boolean):boolean");
    }

    @Override // com.tencent.tav.decoder.AssetWriterAudioEncoder
    public long writeAudioSample(long j16, ByteBuffer audioBuffer) {
        o.g(audioBuffer, "audioBuffer");
        int iPosition = audioBuffer.position();
        int iLimit = audioBuffer.limit();
        ByteBuffer byteBuffer = this.f209830f;
        if (byteBuffer == null) {
            o.o("dataBuffer");
            throw null;
        }
        int iPosition2 = byteBuffer.position();
        ByteBuffer byteBuffer2 = this.f209830f;
        if (byteBuffer2 == null) {
            o.o("dataBuffer");
            throw null;
        }
        int iMin = Math.min(byteBuffer2.capacity() - iPosition2, iLimit - iPosition);
        int i16 = iPosition + iMin;
        audioBuffer.limit(i16);
        ByteBuffer byteBuffer3 = this.f209830f;
        if (byteBuffer3 == null) {
            o.o("dataBuffer");
            throw null;
        }
        byteBuffer3.put(audioBuffer);
        int i17 = iPosition2 + iMin;
        ByteBuffer byteBuffer4 = this.f209830f;
        if (byteBuffer4 == null) {
            o.o("dataBuffer");
            throw null;
        }
        if (i17 >= byteBuffer4.capacity()) {
            ByteBuffer byteBuffer5 = this.f209830f;
            if (byteBuffer5 == null) {
                o.o("dataBuffer");
                throw null;
            }
            byteBuffer5.position(0);
            int i18 = this.f209826b;
            ByteBuffer byteBuffer6 = this.f209830f;
            if (byteBuffer6 == null) {
                o.o("dataBuffer");
                throw null;
            }
            AudioSoftEncoder.nWriteAudioSample(i18, byteBuffer6, this.f209829e, j16);
            this.f209827c = j16;
        } else {
            ByteBuffer byteBuffer7 = this.f209830f;
            if (byteBuffer7 == null) {
                o.o("dataBuffer");
                throw null;
            }
            byteBuffer7.position(iMin);
        }
        StringBuilder sb6 = new StringBuilder("writeAudioSample: write size is ");
        sb6.append(iPosition);
        sb6.append(", ");
        ByteBuffer byteBuffer8 = this.f209830f;
        if (byteBuffer8 == null) {
            o.o("dataBuffer");
            throw null;
        }
        sb6.append(byteBuffer8.position());
        sb6.append(", ");
        sb6.append(iMin);
        sb6.append('}');
        m2.j("MicroMsg.CompositionAudioSoftEncoder", sb6.toString(), null);
        if (iMin <= 0) {
            m2.s("MicroMsg.CompositionAudioSoftEncoder", "writeAudioSample: error", null);
            return 0L;
        }
        audioBuffer.position(i16);
        ExportConfig exportConfig = this.f209828d;
        o.d(exportConfig);
        int audioChannelCount = exportConfig.getAudioChannelCount();
        ExportConfig exportConfig2 = this.f209828d;
        o.d(exportConfig2);
        return DecoderUtils.getAudioDuration(iMin, audioChannelCount, exportConfig2.getAudioSampleRateHz());
    }
}
