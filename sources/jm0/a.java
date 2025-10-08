package jm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final di5.q f280947a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f280948b;

    /* renamed from: c, reason: collision with root package name */
    public final i1 f280949c;

    /* renamed from: d, reason: collision with root package name */
    public MediaFormat f280950d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f280951e;

    /* renamed from: f, reason: collision with root package name */
    public long f280952f;

    /* renamed from: g, reason: collision with root package name */
    public long f280953g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f280954h;

    public a(MediaFormat mediaFormat, di5.q frameEncodeCallback, di5.a frameEncodeEndCallback) {
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        kotlin.jvm.internal.o.g(frameEncodeCallback, "frameEncodeCallback");
        kotlin.jvm.internal.o.g(frameEncodeEndCallback, "frameEncodeEndCallback");
        this.f280947a = frameEncodeCallback;
        this.f280948b = frameEncodeEndCallback;
        this.f280954h = new Object();
        m2.j("MicroMsg.IAudioEncoder", "init audio encoder", null);
        mediaFormat.getString("mime");
        try {
            MediaFormat mediaFormat2 = new MediaFormat();
            this.f280950d = mediaFormat2;
            mediaFormat2.setString("mime", "audio/mp4a-latm");
            this.f280950d.setInteger("aac-profile", 2);
            this.f280950d.setInteger("sample-rate", 44100);
            int integer = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 0;
            integer = integer <= 0 ? 1 : integer;
            this.f280950d.setInteger("channel-count", integer);
            this.f280950d.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE));
            this.f280950d.setInteger("max-input-size", integer * 2048);
            i1 i1VarD = i1.d("audio/mp4a-latm", false);
            this.f280949c = i1VarD;
            i1VarD.a(this.f280950d, null, null, 1);
            m2.j("MicroMsg.IAudioEncoder", "finish init audio encoder, dstMediaFormat:" + this.f280950d, null);
        } catch (Exception unused) {
            throw new IllegalStateException("init encoder error");
        }
    }

    public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        if (byteBuffer == null) {
            m2.e("MicroMsg.IAudioEncoder", "ERROR, retrieve encoderOutputBuffer is null!!", null);
            return;
        }
        if (bufferInfo.size > 0) {
            m2.j("MicroMsg.IAudioEncoder", "encoder output buffer:" + bufferInfo.size + ", pts:" + bufferInfo.presentationTimeUs, null);
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            long j16 = this.f280952f;
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            this.f280953g += jElapsedRealtime;
            m2.j("MicroMsg.IAudioEncoder", hashCode() + " encode frame used " + jElapsedRealtime, null);
            this.f280947a.invoke(byteBuffer, bufferInfo, this.f280950d);
        }
    }

    public final synchronized void b() {
        try {
            synchronized (this.f280954h) {
                try {
                    if (!this.f280951e) {
                        this.f280951e = true;
                        m2.j("MicroMsg.IAudioEncoder", "releaseEncoder", null);
                        this.f280949c.y();
                        this.f280949c.q();
                        this.f280948b.invoke();
                    }
                    m2.j("MicroMsg.IAudioEncoder", "total encode used " + this.f280953g, null);
                } finally {
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.IAudioEncoder", "releaseEncoder error: %s", e16.getMessage());
        }
    }

    public abstract void c(byte[] bArr, long j16, boolean z16);
}
