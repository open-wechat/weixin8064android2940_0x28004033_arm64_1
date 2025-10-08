package jm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.List;
import ph5.n0;

/* loaded from: classes13.dex */
public final class e extends MediaCodec.Callback {

    /* renamed from: a */
    public final /* synthetic */ h f280967a;

    public e(h hVar) {
        this.f280967a = hVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        m2.e("MicroMsg.MediaCodecAACEncoderAsync", "onError, e:" + e16.getMessage() + ", " + e16, null);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(codec, "codec");
        try {
            m2.j("MicroMsg.MediaCodecAACEncoderAsync", "has input buffer " + i16, null);
            if (this.f280967a.f280970i.size() == 0) {
                m2.j("MicroMsg.MediaCodecAACEncoderAsync", "current data is null", null);
                this.f280967a.f280971j.add(Integer.valueOf(i16));
                return;
            }
            m2.j("MicroMsg.MediaCodecAACEncoderAsync", "has input buffer avaiable" + i16, null);
            if (this.f280967a.f280951e) {
                m2.j("MicroMsg.MediaCodecAACEncoderAsync", "sendDataToEncoder end now", null);
                return;
            }
            h hVar = this.f280967a;
            boolean z17 = x8.f182599a;
            hVar.f280952f = SystemClock.elapsedRealtime();
            if (i16 < 0) {
                return;
            }
            List list = this.f280967a.f280970i;
            kotlin.jvm.internal.o.f(list, "access$getInputDataSource$p(...)");
            d dVar = (d) n0.V(list);
            byte[] bArr = dVar.f280964a;
            long j16 = dVar.f280965b;
            boolean z18 = dVar.f280966c;
            StringBuilder sb6 = new StringBuilder("encode data, pts:");
            sb6.append(j16);
            sb6.append(", isLast:");
            sb6.append(z18);
            sb6.append(", pcmData:");
            sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
            sb6.append(", inputDataSource.size:");
            sb6.append(this.f280967a.f280970i.size());
            m2.j("MicroMsg.MediaCodecAACEncoderAsync", sb6.toString(), null);
            if (bArr != null && i16 >= 0) {
                ByteBuffer byteBufferJ = this.f280967a.f280949c.j(i16);
                if (byteBufferJ != null) {
                    byteBufferJ.clear();
                }
                if (byteBufferJ != null) {
                    byteBufferJ.position(0);
                }
                if (byteBufferJ != null) {
                    byteBufferJ.put(bArr);
                }
                if (z18) {
                    m2.j("MicroMsg.MediaCodecAACEncoderAsync", "last, send EOS and try delay stop encoder", null);
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    this.f280967a.getClass();
                    m2.j("MicroMsg.MediaCodecAACEncoderAsync", "EOS received in sendAudioToEncoder", null);
                    this.f280967a.f280949c.p(i16, 0, bArr.length, j16, 4);
                    final di5.a aVar = this.f280967a.f280974m;
                    x3.l(new Runnable(aVar) { // from class: jm0.f

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ di5.a f280968d;

                        {
                            kotlin.jvm.internal.o.g(aVar, "function");
                            this.f280968d = aVar;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f280968d.invoke();
                        }
                    });
                    x3.i(new Runnable(aVar) { // from class: jm0.f

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ di5.a f280968d;

                        {
                            kotlin.jvm.internal.o.g(aVar, "function");
                            this.f280968d = aVar;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f280968d.invoke();
                        }
                    }, 2000L);
                } else {
                    this.f280967a.f280949c.p(i16, 0, bArr.length, j16, 0);
                }
                this.f280967a.f280970i.remove(dVar);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACEncoderAsync", e16, "onInputBufferAvailable error", new Object[0]);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec codec, int i16, MediaCodec.BufferInfo info) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(info, "info");
        if (i16 == -1) {
            return;
        }
        h hVar = this.f280967a;
        try {
            if (i16 == -2) {
                MediaFormat mediaFormatO = hVar.f280949c.o();
                kotlin.jvm.internal.o.f(mediaFormatO, "getOutputFormat(...)");
                hVar.getClass();
                hVar.f280950d = mediaFormatO;
                m2.j("MicroMsg.MediaCodecAACEncoderAsync", "dstMediaFormat change: %s", hVar.f280950d);
                return;
            }
            if (i16 < 0) {
                m2.e("MicroMsg.MediaCodecAACEncoderAsync", "unexpected encoderOutputBufferIndex: %s", Integer.valueOf(i16));
                return;
            }
            if ((info.flags & 2) != 0) {
                hVar.getClass();
                hVar.getClass();
                info.size = 0;
            }
            hVar.a(hVar.f280949c.m(i16), info);
            hVar.f280949c.s(i16, false);
            if ((info.flags & 4) != 0) {
                m2.j("MicroMsg.MediaCodecAACEncoderAsync", "receive EOS!", null);
                hVar.b();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACEncoderAsync", e16, "drainEncoder error: %s", e16.getMessage());
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        m2.j("MicroMsg.MediaCodecAACEncoderAsync", "onOutputFormatChanged: " + format, null);
    }
}
