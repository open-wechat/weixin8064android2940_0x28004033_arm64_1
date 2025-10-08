package ob4;

import android.media.MediaFormat;
import android.os.HandlerThread;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.vlog.model.n0;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;

/* loaded from: classes13.dex */
public final class g extends im0.f {
    public final MediaFormat A;
    public volatile int B;
    public volatile int C;
    public long D;
    public long E;
    public long F;

    /* renamed from: u, reason: collision with root package name */
    public final List f317703u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f317704v;

    /* renamed from: w, reason: collision with root package name */
    public volatile int f317705w;

    /* renamed from: x, reason: collision with root package name */
    public volatile int f317706x;

    /* renamed from: y, reason: collision with root package name */
    public final q3 f317707y;

    /* renamed from: z, reason: collision with root package name */
    public final HandlerThread f317708z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List materials) {
        Iterator it;
        super(null, "background", -1L, -1L, null, null);
        kotlin.jvm.internal.o.g(materials, "materials");
        this.f317703u = materials;
        this.f317704v = new ArrayList();
        this.B = 1;
        this.C = 44100;
        this.D = 23L;
        this.E = -1L;
        Iterator it5 = materials.iterator();
        int i16 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            p0 p0Var = (p0) next;
            if (p0Var instanceof p1) {
                km0.a aVar = new km0.a(p0Var.f165638c);
                MediaFormat mediaFormat = aVar.f291471f;
                if (mediaFormat != null && mediaFormat.containsKey("frame-rate")) {
                    m2.j("MicroMsg.VLogAudioBackgroundDecoder", "index:" + i16 + ", material:" + p0Var.f165638c + ", audioFps:" + mediaFormat.getInteger("frame-rate"), null);
                }
                p1 p1Var = (p1) p0Var;
                long j16 = p1Var.f165639d;
                it = it5;
                long j17 = (p0Var.f165637b - p0Var.f165636a) + j16;
                im0.f hVar = eo.h.a(23) ? new im0.h(aVar, "background", j16, j17, null, null) : new im0.l(aVar, "background", j16, j17, null, null);
                hVar.f270858e = new b(this, i16, p0Var);
                hVar.f270859f = new c(this, i16, p0Var, hVar, aVar);
                this.f317704v.add(new d(i16, p1Var, hVar, aVar, j16, j17));
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "add video decoder, index:" + i16 + ", material:" + p0Var.f165638c + ", start:" + j16 + ',' + p0Var.f165636a + ", end:" + j17 + ',' + p0Var.f165637b, null);
            } else {
                it = it5;
            }
            it5 = it;
            i16 = i17;
        }
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "init finish, decoderList:" + this.f317704v.size(), null);
        if (!this.f317704v.isEmpty()) {
            this.B = ((d) this.f317704v.get(0)).f317694c.a();
            this.C = ((d) this.f317704v.get(0)).f317694c.b();
            this.D = 23L;
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", "init currentChannelCount:" + this.B + ", currentSampleRate:" + this.C + ", currentAudioFrameInterval:" + this.D, null);
        }
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("VLogAudioBackgroundDecoder_sendVideoFrameDataThread", 5);
        this.f317708z = handlerThreadA;
        handlerThreadA.start();
        this.f317707y = new q3(handlerThreadA.getLooper());
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", "audio/mp4a-latm");
        mediaFormat2.setInteger("aac-profile", 2);
        mediaFormat2.setInteger("sample-rate", 44100);
        mediaFormat2.setInteger("channel-count", 1);
        mediaFormat2.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, 64000);
        mediaFormat2.setInteger("max-input-size", 16384);
        this.A = mediaFormat2;
        this.f317705w = 0;
        this.f317706x = 0;
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "init finish, defaultMediaFormat:" + mediaFormat2, null);
    }

    @Override // im0.f
    public int a() {
        return this.B;
    }

    @Override // im0.f
    public int b() {
        return this.C;
    }

    @Override // im0.f
    public void d() {
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "startDecoder: " + this.f317704v.size(), null);
        if (!this.f317704v.isEmpty()) {
            this.F = 0L;
            this.f317706x = 0;
            this.f317705w = 0;
            p0 p0Var = (p0) this.f317703u.get(0);
            if (p0Var instanceof n0) {
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "firstMaterial is image, startTime:" + p0Var.f165636a + ", endTime:" + p0Var.f165637b, null);
                f(p0Var);
                StringBuilder sb6 = new StringBuilder("finish process first image material, index:");
                sb6.append(this.f317705w);
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", sb6.toString(), null);
                g(this.f317706x, p0Var, null, null);
                return;
            }
            km0.a aVar = ((d) this.f317704v.get(0)).f317695d;
            if (aVar.f291471f != null && aVar.f291469d >= 0) {
                this.B = ((d) this.f317704v.get(0)).f317694c.a();
                this.C = ((d) this.f317704v.get(0)).f317694c.b();
                this.E = -1L;
                ((d) this.f317704v.get(0)).f317694c.d();
                return;
            }
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", "first video not have audio:" + ((d) this.f317704v.get(0)).f317693b.f165638c, null);
            f(((d) this.f317704v.get(0)).f317693b);
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", "finish process first mute video material", null);
            g(this.f317706x, ((d) this.f317704v.get(0)).f317693b, ((d) this.f317704v.get(0)).f317694c, ((d) this.f317704v.get(0)).f317695d);
        }
    }

    @Override // im0.f
    public void e() {
        m2.o("MicroMsg.VLogAudioBackgroundDecoder", "stopDecoder, decoderStop:" + this.f270863j, new Object[0]);
        if (!this.f270863j) {
            Iterator it = this.f317704v.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f317694c.e();
            }
            this.f317704v.clear();
        }
        this.f317708z.quitSafely();
        this.f317705w = 0;
        this.f317706x = 0;
    }

    public final void f(p0 p0Var) {
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "dumpFakeMaterialDecodeData, currentChannelCount:" + this.B + ", currentSampleRate:" + this.C + ", currentAudioFrameInterval:" + this.D, null);
        long j16 = p0Var.f165636a;
        long j17 = p0Var.f165637b;
        long j18 = this.D;
        if (j18 <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + j18 + '.');
        }
        long jB = xh5.b.b(j16, j17, j18);
        if (j16 > jB) {
            return;
        }
        while (true) {
            this.f317707y.post(new e(this));
            if (j16 == jB) {
                return;
            } else {
                j16 += j18;
            }
        }
    }

    public final void g(int i16, p0 p0Var, im0.f fVar, km0.a aVar) {
        Object next;
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "videoDecodeEnd, index:" + i16 + ", material:" + p0Var.f165638c + ", currentPts:" + this.F, null);
        if (fVar != null) {
            try {
                fVar.e();
            } catch (Exception unused) {
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "videoDecodeEnd release decoder and extractor error", null);
            }
        }
        if (aVar != null) {
            aVar.d();
        }
        int i17 = i16 + 1;
        if (i17 >= this.f317703u.size()) {
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", "finish decode all material", null);
            di5.a aVar2 = this.f270859f;
            if (aVar2 != null) {
                return;
            }
            return;
        }
        p0 p0Var2 = (p0) this.f317703u.get(i17);
        this.f317706x = i17;
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "nextMaterial:" + p0Var2.f165638c, null);
        if (!(p0Var2 instanceof p1)) {
            if (!(p0Var2 instanceof n0)) {
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "cannot find next material", null);
                return;
            }
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", "next material is image, startTime:" + p0Var2.f165636a + ", endTime:" + p0Var2.f165637b, null);
            f(p0Var2);
            StringBuilder sb6 = new StringBuilder("finish process image material, index:");
            sb6.append(this.f317705w);
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", sb6.toString(), null);
            g(this.f317706x, p0Var2, null, null);
            return;
        }
        Iterator it = this.f317704v.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((d) next).f317692a == i17) {
                    break;
                }
            }
        }
        d dVar = (d) next;
        if (dVar != null) {
            StringBuilder sb7 = new StringBuilder("find start next decoder index:");
            sb7.append(i17);
            sb7.append(", hasAudio:");
            km0.a aVar3 = dVar.f317695d;
            sb7.append(aVar3.f291471f != null && aVar3.f291469d >= 0);
            m2.j("MicroMsg.VLogAudioBackgroundDecoder", sb7.toString(), null);
            km0.a aVar4 = dVar.f317695d;
            if (aVar4.f291471f != null && aVar4.f291469d >= 0) {
                this.B = dVar.f317694c.a();
                this.C = dVar.f317694c.b();
                this.E = -1L;
                dVar.f317694c.d();
            } else {
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "next material not have audio: " + dVar.f317693b.f165638c, null);
                f(dVar.f317693b);
                m2.j("MicroMsg.VLogAudioBackgroundDecoder", "finish process mute video material, index:" + this.f317705w, null);
                g(this.f317706x, dVar.f317693b, dVar.f317694c, dVar.f317695d);
            }
        }
        this.f317705w = i17;
    }
}
