package om0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class b1 {

    /* renamed from: a */
    public final long f320679a;

    /* renamed from: b */
    public final long f320680b;

    /* renamed from: c */
    public final int f320681c;

    /* renamed from: d */
    public final boolean f320682d;

    /* renamed from: e */
    public com.tencent.mm.plugin.sight.base.h f320683e;

    /* renamed from: f */
    public int f320684f;

    /* renamed from: g */
    public final int f320685g;

    /* renamed from: h */
    public boolean f320686h;

    /* renamed from: i */
    public final boolean f320687i;

    public b1(long j16, long j17, int i16, boolean z16, boolean z17, um0.q qVar) {
        com.tencent.mm.plugin.sight.base.h hVar;
        this.f320679a = j16;
        this.f320680b = j17;
        this.f320681c = i16;
        this.f320682d = z16;
        int i17 = (int) (j17 - j16);
        this.f320685g = i17;
        if (i17 != 0 && !z16) {
            this.f320683e = com.tencent.mm.plugin.sight.base.h.f152661b.a(z17);
        }
        this.f320686h = false;
        this.f320687i = com.tencent.mm.plugin.sight.base.c.c(z16, z17);
        StringBuilder sb6 = new StringBuilder("init endTime:");
        sb6.append(j17);
        sb6.append(", startTime:");
        sb6.append(j16);
        sb6.append(", duration:");
        sb6.append(i17);
        sb6.append(", bufId:");
        com.tencent.mm.plugin.sight.base.h hVar2 = this.f320683e;
        sb6.append(hVar2 != null ? Integer.valueOf(hVar2.f152663a) : null);
        sb6.append(", enableHevc:");
        sb6.append(z17);
        m2.j("MicroMsg.MixMuxerController", sb6.toString(), null);
        if (qVar == null || (hVar = this.f320683e) == null) {
            return;
        }
        um0.r.f374280a.b(hVar, qVar);
    }

    public static void d(b1 b1Var, km0.a aVar, long j16, long j17, int i16, Object obj) {
        String str;
        Object[] objArr;
        long j18 = (i16 & 2) != 0 ? b1Var.f320679a : j16;
        long j19 = (i16 & 4) != 0 ? b1Var.f320680b : j17;
        if (aVar == null) {
            b1Var.getClass();
            return;
        }
        Object[] objArr2 = null;
        String str2 = "MicroMsg.MixMuxerController";
        if (b1Var.f320686h) {
            m2.e("MicroMsg.MixMuxerController", "writeAudioData, already release", null);
            return;
        }
        if (aVar.f291477l) {
            m2.e("MicroMsg.MixMuxerController", "writeAudioData, mediaExtractor already release", null);
            return;
        }
        MediaFormat mediaFormat = aVar.f291471f;
        String string = mediaFormat != null ? mediaFormat.getString("mime") : null;
        int i17 = aVar.f291469d;
        if (i17 < 0 || mediaFormat == null || x8.K0(string)) {
            return;
        }
        m2.j("MicroMsg.MixMuxerController", "writeAudioData, startTime: " + j18, null);
        aVar.f();
        if (j18 > 0) {
            m2.j("MicroMsg.MixMuxerController", "writeAudioData, seek to startTime:" + b1Var.f320679a, null);
            aVar.e(((long) 1000) * j18);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : 1024);
        while (true) {
            try {
                byteBufferAllocateDirect.clear();
                km0.a.c(aVar, byteBufferAllocateDirect, 0, 2, objArr2);
                int i18 = aVar.f291474i;
                if (i18 <= 0) {
                    m2.j(str2, "muxAudio size = %d. Saw eos.", Integer.valueOf(i18));
                    return;
                }
                long jA = aVar.a();
                m2.j(str2, "aac pts:" + jA, objArr2);
                str = str2;
                long j26 = 1000;
                if (jA >= j19 * j26) {
                    m2.j(str, "pts exceed endTime", null);
                    return;
                }
                try {
                    if (aVar.f291467b.c() != i17) {
                        m2.e(str, "track index not match! break", null);
                        return;
                    }
                    if (jA < j26 * j18) {
                        objArr = null;
                        m2.j(str, "not reach start", null);
                    } else {
                        objArr = null;
                        byteBufferAllocateDirect.position(0);
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        bufferInfo.set(0, i18, jA, 0);
                        b1Var.c(byteBufferAllocateDirect, bufferInfo, mediaFormat);
                    }
                    objArr2 = objArr;
                    str2 = str;
                } catch (Exception e16) {
                    e = e16;
                    m2.n(str, e, "writeAudioData error", new Object[0]);
                    return;
                }
            } catch (Exception e17) {
                e = e17;
                str = str2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(km0.a r19, java.lang.String r20, int r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om0.b1.a(km0.a, java.lang.String, int, int, boolean):int");
    }

    public final void b() {
        m2.j("MicroMsg.MixMuxerController", "release", null);
        com.tencent.mm.plugin.sight.base.h hVar = this.f320683e;
        if (hVar != null) {
            hVar.c();
        }
        this.f320683e = null;
        this.f320686h = true;
    }

    public final void c(ByteBuffer encodeData, MediaCodec.BufferInfo bufferInfo, MediaFormat mediaFormat) {
        kotlin.jvm.internal.o.g(encodeData, "encodeData");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        if (this.f320686h) {
            m2.e("MicroMsg.MixMuxerController", "writeAACData, already release", null);
            return;
        }
        if (this.f320687i) {
            com.tencent.mm.plugin.sight.base.h hVar = this.f320683e;
            if (hVar != null) {
                int i16 = bufferInfo.size;
                long j16 = bufferInfo.presentationTimeUs;
                boolean z16 = false;
                int integer = mediaFormat != null && mediaFormat.containsKey("aac-profile") ? mediaFormat.getInteger("aac-profile") : 2;
                int iB = mediaFormat != null && mediaFormat.containsKey("sample-rate") ? v63.a.b(mediaFormat.getInteger("sample-rate")) : 4;
                if (mediaFormat != null && mediaFormat.containsKey("channel-count")) {
                    z16 = true;
                }
                hVar.d(encodeData, i16, j16, integer, iB, z16 ? mediaFormat.getInteger("channel-count") : 1);
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("writeAACData: ");
        sb6.append(encodeData.capacity());
        sb6.append(", ");
        sb6.append(bufferInfo.size);
        sb6.append(", bufId:");
        com.tencent.mm.plugin.sight.base.h hVar2 = this.f320683e;
        sb6.append(hVar2 != null ? Integer.valueOf(hVar2.f152663a) : null);
        m2.j("MicroMsg.MixMuxerController", sb6.toString(), null);
        com.tencent.mm.plugin.sight.base.h hVar3 = this.f320683e;
        if (hVar3 != null) {
            hVar3.d(encodeData, bufferInfo.size, bufferInfo.presentationTimeUs, (56 & 8) != 0 ? -1 : 0, (56 & 16) != 0 ? -1 : 0, (56 & 32) != 0 ? -1 : 0);
        }
    }

    public final void e(ByteBuffer encodeData, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(encodeData, "encodeData");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        if (this.f320686h) {
            m2.e("MicroMsg.MixMuxerController", "writeVideoData, already release", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("writeH264Data: ");
        sb6.append(encodeData.capacity());
        sb6.append(", ");
        sb6.append(bufferInfo.size);
        sb6.append(", bufId:");
        com.tencent.mm.plugin.sight.base.h hVar = this.f320683e;
        sb6.append(hVar != null ? Integer.valueOf(hVar.f152663a) : null);
        sb6.append(", pts:");
        sb6.append(bufferInfo.presentationTimeUs);
        m2.j("MicroMsg.MixMuxerController", sb6.toString(), null);
        com.tencent.mm.plugin.sight.base.h hVar2 = this.f320683e;
        if (hVar2 != null) {
            int i16 = bufferInfo.size;
            long j16 = bufferInfo.presentationTimeUs;
            synchronized (com.tencent.mm.plugin.sight.base.h.f152662c) {
                SightVideoJNI.writeH264Data(hVar2.f152663a, encodeData, i16, j16);
            }
        }
        this.f320684f++;
        m2.j("MicroMsg.MixMuxerController", "frameCount: " + this.f320684f, null);
    }

    public final void f(long j16) {
        if (this.f320686h) {
            m2.e("MicroMsg.MixMuxerController", "writeVideoDts, already release", null);
            return;
        }
        m2.j("MicroMsg.MixMuxerController", "writeVideoDts: " + j16, null);
        com.tencent.mm.plugin.sight.base.h hVar = this.f320683e;
        if (hVar != null) {
            hVar.f(j16);
        }
    }

    public /* synthetic */ b1(long j16, long j17, int i16, boolean z16, boolean z17, um0.q qVar, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 0L : j16, (i17 & 2) != 0 ? 0L : j17, i16, (i17 & 8) != 0 ? false : z16, (i17 & 16) != 0 ? false : z17, (i17 & 32) != 0 ? null : qVar);
    }

    public b1(long j16, long j17, int i16, int i17, int i18, boolean z16, float f16, boolean z17, um0.q qVar) {
        com.tencent.mm.plugin.sight.base.h hVarB;
        this(j16, j17, i16, z16, z17, qVar);
        m2.j("MicroMsg.MixMuxerController", "secondary create MixMuxerController, outputFps:" + f16 + ", outputVideoWidth:" + i17 + ", outputVideoHeight:" + i18 + ", enableHevc:" + z17, null);
        boolean zC = com.tencent.mm.plugin.sight.base.c.c(z16, z17);
        this.f320687i = zC;
        int i19 = (int) (j17 - j16);
        this.f320685g = i19;
        if (i19 != 0) {
            if (z16) {
                if (qVar != null) {
                    hVarB = com.tencent.mm.plugin.sight.base.h.f152661b.b(i17, i18, i16, f16, z17, zC, (3584 & 64) != 0 ? -1 : qVar.f374276a, (3584 & 128) != 0 ? -1 : qVar.f374277b, (3584 & 256) != 0 ? -1 : qVar.f374278c, (3584 & 512) != 0 ? -1 : 0, (3584 & 1024) != 0 ? 23.0f : 0.0f, (3584 & 2048) != 0 ? 0 : 0);
                } else {
                    hVarB = com.tencent.mm.plugin.sight.base.h.f152661b.b(i17, i18, i16, f16, z17, zC, (3584 & 64) != 0 ? -1 : 0, (3584 & 128) != 0 ? -1 : 0, (3584 & 256) != 0 ? -1 : 0, (3584 & 512) != 0 ? -1 : 0, (3584 & 1024) != 0 ? 23.0f : 0.0f, (3584 & 2048) != 0 ? 0 : 0);
                }
                this.f320683e = hVarB;
            } else {
                this.f320683e = com.tencent.mm.plugin.sight.base.h.f152661b.a(z17);
            }
        }
        this.f320686h = false;
        StringBuilder sb6 = new StringBuilder("secondary init endTime:");
        sb6.append(j17);
        sb6.append(", startTime:");
        sb6.append(j16);
        sb6.append(", duration:");
        sb6.append(i19);
        sb6.append(", bufId:");
        com.tencent.mm.plugin.sight.base.h hVar = this.f320683e;
        sb6.append(hVar != null ? Integer.valueOf(hVar.f152663a) : null);
        m2.j("MicroMsg.MixMuxerController", sb6.toString(), null);
    }
}
