package im0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final km0.a f270854a;

    /* renamed from: b, reason: collision with root package name */
    public final String f270855b;

    /* renamed from: c, reason: collision with root package name */
    public final long f270856c;

    /* renamed from: d, reason: collision with root package name */
    public final long f270857d;

    /* renamed from: e, reason: collision with root package name */
    public di5.p f270858e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f270859f;

    /* renamed from: g, reason: collision with root package name */
    public final String f270860g;

    /* renamed from: h, reason: collision with root package name */
    public final i1 f270861h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f270862i;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f270863j;

    /* renamed from: k, reason: collision with root package name */
    public final int f270864k;

    /* renamed from: l, reason: collision with root package name */
    public int f270865l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f270866m;

    /* renamed from: n, reason: collision with root package name */
    public long f270867n;

    /* renamed from: o, reason: collision with root package name */
    public long f270868o;

    /* renamed from: p, reason: collision with root package name */
    public MediaCodec.BufferInfo f270869p;

    /* renamed from: q, reason: collision with root package name */
    public int f270870q;

    /* renamed from: r, reason: collision with root package name */
    public long f270871r;

    /* renamed from: s, reason: collision with root package name */
    public final int f270872s;

    /* renamed from: t, reason: collision with root package name */
    public long f270873t;

    public f(km0.a aVar, String audioId, long j16, long j17, di5.p pVar, di5.a aVar2) throws Exception {
        MediaFormat mediaFormat;
        MediaFormat mediaFormat2;
        kotlin.jvm.internal.o.g(audioId, "audioId");
        this.f270854a = aVar;
        this.f270855b = audioId;
        this.f270856c = j16;
        this.f270857d = j17;
        this.f270858e = pVar;
        this.f270859f = aVar2;
        String strConcat = "MicroMsg.IAudioDecoder@".concat(audioId);
        this.f270860g = strConcat;
        this.f270866m = new Object();
        this.f270869p = new MediaCodec.BufferInfo();
        this.f270872s = 1024;
        if (aVar != null) {
            this.f270862i = aVar.f291471f;
            m2.j(strConcat, "create MediaCodecAACDecoder, audioId:" + audioId + ", startTimeMs:" + j16 + ", endTimeMs:" + j17 + ", mediaFormat:" + this.f270862i, null);
            MediaFormat mediaFormat3 = this.f270862i;
            if (mediaFormat3 != null) {
                int integer = mediaFormat3.getInteger("channel-count");
                this.f270864k = integer;
                MediaFormat mediaFormat4 = this.f270862i;
                if (mediaFormat4 != null) {
                    mediaFormat4.setInteger("max-input-size", integer * 16384);
                }
                MediaFormat mediaFormat5 = this.f270862i;
                kotlin.jvm.internal.o.d(mediaFormat5);
                this.f270865l = mediaFormat5.getInteger("sample-rate");
                MediaFormat mediaFormat6 = this.f270862i;
                kotlin.jvm.internal.o.d(mediaFormat6);
                String string = mediaFormat6.getString("mime");
                kotlin.jvm.internal.o.d(string);
                MediaFormat mediaFormat7 = this.f270862i;
                if ((mediaFormat7 != null && mediaFormat7.containsKey("encoder-delay")) && (mediaFormat2 = this.f270862i) != null) {
                    mediaFormat2.setInteger("encoder-delay", 0);
                }
                MediaFormat mediaFormat8 = this.f270862i;
                if ((mediaFormat8 != null && mediaFormat8.containsKey("encoder-padding")) && (mediaFormat = this.f270862i) != null) {
                    mediaFormat.setInteger("encoder-padding", 0);
                }
                aVar.f();
                if (j16 >= 0) {
                    aVar.e(j16 * 1000);
                }
                i1 i1VarC = i1.c(string);
                this.f270861h = i1VarC;
                i1VarC.a(this.f270862i, null, null, 0);
            }
        }
    }

    public int a() {
        return this.f270864k;
    }

    public int b() {
        return this.f270865l;
    }

    public final void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        MediaCodec.BufferInfo bufferInfo2 = bufferInfo;
        kotlin.jvm.internal.o.g(bufferInfo2, "bufferInfo");
        long j16 = this.f270871r;
        String str = this.f270860g;
        if (j16 <= 0) {
            this.f270871r = fi5.d.c(((this.f270872s * 1.0d) / this.f270865l) * 1000000);
            m2.j(str, "checkFrameDuration, frameDuration:" + this.f270871r, null);
        }
        if (byteBuffer != null) {
            byteBuffer.position(bufferInfo2.offset);
            byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            int i16 = 0;
            byteBuffer.position(0);
            byteBuffer.get(bArr);
            int i17 = 1;
            if (!(iRemaining == 0)) {
                m2.j(str, "decoder pcmData size:" + iRemaining + ", pts:" + bufferInfo2.presentationTimeUs + ", diff:" + (bufferInfo2.presentationTimeUs - this.f270873t) + ", audioId:" + this.f270855b + ", frameCount:" + this.f270870q, null);
                long j17 = this.f270867n;
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j17;
                this.f270868o = this.f270868o + jElapsedRealtime;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hashCode());
                sb6.append(" decode frame cost ");
                sb6.append(jElapsedRealtime);
                m2.j(str, sb6.toString(), null);
                int i18 = this.f270864k == 1 ? 2048 : 4096;
                if (iRemaining > i18) {
                    int i19 = iRemaining / i18;
                    int i26 = 0;
                    int i27 = 0;
                    while (iRemaining > 0) {
                        int i28 = iRemaining > i18 ? i18 : iRemaining;
                        byte[] bArr2 = new byte[i28];
                        System.arraycopy(bArr, i26, bArr2, i16, i28);
                        iRemaining -= i28;
                        i26 += i28;
                        i27 += i17;
                        byte[] bArr3 = bArr;
                        long j18 = this.f270871r * this.f270870q;
                        StringBuilder sb7 = new StringBuilder("split ret pcmData, leftSize:");
                        sb7.append(iRemaining);
                        sb7.append(", sizeOffset:");
                        sb7.append(i26);
                        sb7.append(", maxBufferSize:");
                        sb7.append(i18);
                        sb7.append(", copySize:");
                        sb7.append(i28);
                        sb7.append(", data.size:");
                        sb7.append(i28);
                        sb7.append(", splitCount:");
                        sb7.append(i19);
                        sb7.append(", bufferInfo.pts:");
                        bufferInfo2 = bufferInfo;
                        int i29 = i18;
                        sb7.append(bufferInfo2.presentationTimeUs);
                        sb7.append(", pts:");
                        sb7.append(j18);
                        sb7.append(", count:");
                        sb7.append(i27);
                        m2.j(str, sb7.toString(), null);
                        di5.p pVar = this.f270858e;
                        if (pVar != null) {
                        }
                        this.f270870q++;
                        i18 = i29;
                        bArr = bArr3;
                        i17 = 1;
                        i16 = 0;
                    }
                } else {
                    di5.p pVar2 = this.f270858e;
                    if (pVar2 != null) {
                    }
                    this.f270870q++;
                }
            }
            this.f270873t = bufferInfo2.presentationTimeUs;
        }
    }

    public abstract void d();

    public void e() {
        m2.m(this.f270860g, "stop decoder", new Object[0]);
        synchronized (this.f270866m) {
            m2.j(this.f270860g, "stopDecoder in lock", null);
            try {
                if (!this.f270863j) {
                    this.f270863j = true;
                    i1 i1Var = this.f270861h;
                    if (i1Var != null) {
                        i1Var.y();
                    }
                    i1 i1Var2 = this.f270861h;
                    if (i1Var2 != null) {
                        i1Var2.q();
                    }
                    di5.a aVar = this.f270859f;
                    if (aVar != null) {
                    }
                    m2.j(this.f270860g, hashCode() + " total decode used " + this.f270868o, null);
                }
            } catch (Exception e16) {
                m2.n(this.f270860g, e16, "stopDecoder error", new Object[0]);
            }
        }
    }
}
