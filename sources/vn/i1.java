package vn;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public class i1 {

    /* renamed from: a */
    public final MediaCodec f384831a;

    /* renamed from: b */
    public final j1 f384832b;

    /* renamed from: c */
    public volatile boolean f384833c;

    /* renamed from: d */
    public final AtomicInteger f384834d = new AtomicInteger();

    /* renamed from: e */
    public final AtomicInteger f384835e = new AtomicInteger();

    /* renamed from: f */
    public final AtomicInteger f384836f = new AtomicInteger();

    /* renamed from: g */
    public final AtomicInteger f384837g = new AtomicInteger();

    /* renamed from: h */
    public final AtomicInteger f384838h = new AtomicInteger();

    public i1(MediaCodec mediaCodec, j1 j1Var) {
        this.f384833c = false;
        this.f384831a = mediaCodec;
        this.f384832b = j1Var;
        this.f384833c = true;
    }

    public static i1 b(String str) throws Exception {
        m2.j("MicroMsg.MediaCodecProxy", "into createByCodecName, name = [%s]", str);
        j1 j1Var = new j1();
        try {
            k1.a(7);
            k1.a(66);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            k1.a(67);
            j1Var = n1.d(mediaCodecCreateByCodecName.hashCode(), str);
            int codecCount = MediaCodecList.getCodecCount();
            int i16 = 0;
            while (true) {
                if (i16 >= codecCount) {
                    m2.e("MicroMsg.MediaCodecProxyUtils", "codecNameSupportCheck error, type unsupport:[%s]", str);
                    k1.a(24);
                    k1.b(24, j1Var);
                    break;
                }
                if (TextUtils.equals(str, MediaCodecList.getCodecInfoAt(i16).getName())) {
                    j1Var.f384844e = str;
                    break;
                }
                i16++;
            }
            n1.a();
            return new i1(mediaCodecCreateByCodecName, j1Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "createByCodecName func error " + str, new Object[0]);
            u(2, e16, j1Var);
            int codecCount2 = MediaCodecList.getCodecCount();
            for (int i17 = 0; i17 < codecCount2; i17++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i17);
                if (TextUtils.equals(codecInfoAt.getName(), str)) {
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    if (supportedTypes.length > 0) {
                        n1.c(codecInfoAt.isEncoder(), supportedTypes[0], j1Var);
                    }
                }
            }
            throw e16;
        }
    }

    public static i1 c(String str) throws Exception {
        m2.j("MicroMsg.MediaCodecProxy", "into createDecoderByType, type = [%s]", str);
        j1 j1Var = new j1();
        try {
            k1.a(7);
            k1.a(60);
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
            k1.a(61);
            j1Var = n1.e(mediaCodecCreateDecoderByType.hashCode(), false, str);
            n1.f(str, j1Var);
            n1.a();
            return new i1(mediaCodecCreateDecoderByType, j1Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "createDecoderByType error " + str, new Object[0]);
            u(0, e16, j1Var);
            n1.c(false, str, j1Var);
            throw e16;
        }
    }

    public static i1 d(String str, boolean z16) throws Exception {
        m2.j("MicroMsg.MediaCodecProxy", "into createEncoderByType, type = [%s]", str);
        j1 j1Var = new j1();
        try {
            k1.a(7);
            k1.a(63);
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
            k1.a(64);
            j1Var = n1.e(mediaCodecCreateEncoderByType.hashCode(), true, str);
            n1.f(str, j1Var);
            n1.a();
            return new i1(mediaCodecCreateEncoderByType, j1Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "createByCodecName error " + str, new Object[0]);
            if (!z16) {
                u(1, e16, j1Var);
                n1.c(true, str, j1Var);
            }
            throw e16;
        }
    }

    public static void u(int i16, Exception exc, j1 j1Var) {
        String strB;
        if (j1Var != null) {
            if (exc != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(exc.toString());
                sb6.append("----");
                boolean z16 = x8.f182599a;
                sb6.append(c4.b(true));
                strB = sb6.toString();
            } else {
                boolean z17 = x8.f182599a;
                strB = c4.b(true);
            }
            j1Var.f384842c = strB;
        }
        k1.a(i16);
        k1.b(i16, j1Var);
    }

    public void a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) {
        try {
            m2.j("MicroMsg.MediaCodecProxy", "configure 1 function, thread:[%s], threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
            StringBuilder sb6 = new StringBuilder("configure 1 format = ");
            sb6.append(mediaFormat != null ? mediaFormat.toString() : "null");
            sb6.append(" surface = ");
            sb6.append(surface != null ? surface.toString() : "null");
            sb6.append(" crypto = ");
            sb6.append(mediaCrypto != null ? mediaCrypto.toString() : "null");
            sb6.append(" flags = ");
            sb6.append(i16);
            m2.j("MicroMsg.MediaCodecProxy", sb6.toString(), null);
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy configure not alive", null);
            }
            if (mediaFormat != null) {
                this.f384832b.f384845f = mediaFormat.toString();
            }
            k1.a(75);
            this.f384831a.configure(mediaFormat, surface, mediaCrypto, i16);
            k1.a(76);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy configure 1", new Object[0]);
            u(32, e16, this.f384832b);
            throw e16;
        }
    }

    public final Surface e() throws Exception {
        try {
            k1.a(87);
            Surface surfaceCreateInputSurface = this.f384831a.createInputSurface();
            k1.a(88);
            return surfaceCreateInputSurface;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy createInputSurface", new Object[0]);
            u(36, e16, this.f384832b);
            throw e16;
        }
    }

    public final int f(long j16) {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "dequeueInputBuffer function, threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy dequeueInputBuffer not alive", null);
            }
            return this.f384831a.dequeueInputBuffer(j16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy dequeueInputBuffer, thread:[%s]", Integer.valueOf(Process.myTid()));
            k1.a(42);
            this.f384837g.getAndIncrement();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            throw e16;
        }
    }

    public final int g(MediaCodec.BufferInfo bufferInfo, long j16) {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "dequeueOutputBuffer function, threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy dequeueOutputBuffer not alive", null);
            }
            return this.f384831a.dequeueOutputBuffer(bufferInfo, j16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy dequeueOutputBuffer, thread:[%s]", Integer.valueOf(Process.myTid()));
            k1.a(43);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            this.f384838h.getAndIncrement();
            throw e16;
        }
    }

    public final void h() throws Exception {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy flush not alive", null);
            }
            k1.a(96);
            this.f384831a.flush();
            k1.a(97);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy flush, thread:[%s]", Integer.valueOf(Process.myTid()));
            k1.a(39);
            this.f384834d.getAndIncrement();
            throw e16;
        }
    }

    public MediaCodecInfo i() throws Exception {
        try {
            k1.a(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
            MediaCodecInfo codecInfo = this.f384831a.getCodecInfo();
            k1.a(154);
            return codecInfo;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getCodecInfo, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(58, e16, this.f384832b);
            throw e16;
        }
    }

    public ByteBuffer j(int i16) {
        try {
            return this.f384831a.getInputBuffer(i16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getInputBuffer", new Object[0]);
            u(51, e16, this.f384832b);
            throw e16;
        }
    }

    public ByteBuffer[] k() {
        try {
            k1.a(126);
            ByteBuffer[] inputBuffers = this.f384831a.getInputBuffers();
            k1.a(127);
            return inputBuffers;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getInputBuffers", new Object[0]);
            u(49, e16, this.f384832b);
            throw e16;
        }
    }

    public final String l() throws Exception {
        try {
            k1.a(147);
            String name = this.f384831a.getName();
            k1.a(148);
            return name;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getName", new Object[0]);
            u(56, e16, this.f384832b);
            throw e16;
        }
    }

    public ByteBuffer m(int i16) throws Exception {
        try {
            return this.f384831a.getOutputBuffer(i16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getOutputBuffer", new Object[0]);
            u(53, e16, this.f384832b);
            throw e16;
        }
    }

    public ByteBuffer[] n() {
        try {
            k1.a(129);
            ByteBuffer[] outputBuffers = this.f384831a.getOutputBuffers();
            k1.a(130);
            return outputBuffers;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getOutputBuffers", new Object[0]);
            u(50, e16, this.f384832b);
            throw e16;
        }
    }

    public final MediaFormat o() {
        try {
            k1.a(120);
            MediaFormat outputFormat = this.f384831a.getOutputFormat();
            k1.a(121);
            return outputFormat;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy getOutputFormat, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(47, e16, this.f384832b);
            throw e16;
        }
    }

    public final void p(int i16, int i17, int i18, long j16, int i19) {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "queueInputBuffer function, threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy queueInputBuffer not alive", null);
            }
            this.f384831a.queueInputBuffer(i16, i17, i18, j16, i19);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy queueInputBuffer, thread:[%s]", Integer.valueOf(Process.myTid()));
            k1.a(40);
            this.f384835e.getAndIncrement();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            throw e16;
        }
    }

    public final void q() {
        try {
            k1.a(11);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.MediaCodecProxy", "into release function, thread:[%s], stack:[%s]", Integer.valueOf(Process.myTid()), c4.b(true));
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "release error, multi release, stack:[%s]", c4.b(true));
                u(10, null, this.f384832b);
            }
            n1.g(this.f384831a.hashCode());
            n1.a();
            k1.a(69);
            this.f384831a.release();
            k1.a(70);
            t();
            this.f384833c = false;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy release", new Object[0]);
            u(30, e16, this.f384832b);
            throw e16;
        }
    }

    public final void r(int i16, long j16) throws Exception {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "releaseOutputBuffer function, threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy releaseOutputBuffer not alive", null);
            }
            k1.a(114);
            this.f384831a.releaseOutputBuffer(i16, j16);
            k1.a(115);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy releaseOutputBuffer 2, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(45, e16, this.f384832b);
            throw e16;
        }
    }

    public final void s(int i16, boolean z16) {
        try {
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "releaseOutputBuffer function, threadName:[%s]", Integer.valueOf(Process.myTid()), Thread.currentThread().getName());
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy releaseOutputBuffer not alive", null);
            }
            this.f384831a.releaseOutputBuffer(i16, z16);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy releaseOutputBuffer 1, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(44, e16, this.f384832b);
            throw e16;
        }
    }

    public final void t() {
        AtomicInteger atomicInteger = this.f384834d;
        int i16 = atomicInteger.get();
        AtomicInteger atomicInteger2 = this.f384837g;
        int i17 = i16 + atomicInteger2.get();
        AtomicInteger atomicInteger3 = this.f384838h;
        int i18 = i17 + atomicInteger3.get();
        AtomicInteger atomicInteger4 = this.f384835e;
        int i19 = i18 + atomicInteger4.get();
        AtomicInteger atomicInteger5 = this.f384836f;
        if (i19 + atomicInteger5.get() > 10) {
            StringBuilder sb6 = new StringBuilder("countFlush:");
            sb6.append(atomicInteger);
            sb6.append(";countDequeueInputBuffer:");
            sb6.append(atomicInteger2);
            sb6.append(";countDequeueOutputBuffer:");
            sb6.append(atomicInteger3);
            sb6.append(";countQueueInputBuffer:");
            sb6.append(atomicInteger4);
            sb6.append(";countQueueSecureInputBuffer:");
            sb6.append(atomicInteger5);
            sb6.append(";");
            j1 j1Var = this.f384832b;
            if (j1Var != null) {
                String str = j1Var.f384845f;
                String strReplace = str != null ? str.replace(",", ";") : "";
                sb6.append(j1Var.f384841b);
                sb6.append(";");
                sb6.append(j1Var.f384843d);
                sb6.append(";");
                sb6.append(j1Var.f384844e);
                sb6.append(";");
                sb6.append(com.tencent.mm.app.z.f51272c);
                sb6.append(";");
                sb6.append(strReplace);
                sb6.append(";stack:");
                sb6.append(j1Var.f384842c);
            }
            k1.a(16);
            k1.c(16, sb6.toString());
            atomicInteger.set(0);
            atomicInteger2.set(0);
            atomicInteger3.set(0);
            atomicInteger4.set(0);
            atomicInteger5.set(0);
        }
    }

    public final void v(Bundle bundle) {
        try {
            k1.a(150);
            this.f384831a.setParameters(bundle);
            k1.a(151);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy setParameters, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(57, e16, this.f384832b);
            throw e16;
        }
    }

    public final void w() throws Exception {
        try {
            m2.j("MicroMsg.MediaCodecProxy", "signalEndOfInputStream function, thread:[%s]", Integer.valueOf(Process.myTid()));
            k1.a(117);
            this.f384831a.signalEndOfInputStream();
            k1.a(118);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy signalEndOfInputStream, thread:[%s]", Integer.valueOf(Process.myTid()));
            u(46, e16, this.f384832b);
            throw e16;
        }
    }

    public final void x() {
        try {
            m2.j("MicroMsg.MediaCodecProxy", "start function, thread:[%s]", Integer.valueOf(Process.myTid()));
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy start not alive", null);
            }
            k1.a(90);
            this.f384831a.start();
            k1.a(91);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy start", new Object[0]);
            u(37, e16, this.f384832b);
            throw e16;
        }
    }

    public final void y() {
        try {
            m2.j("MicroMsg.MediaCodecProxy", "stop function, thread:[%s]", Integer.valueOf(Process.myTid()));
            if (!this.f384833c) {
                m2.e("MicroMsg.MediaCodecProxy", "MediaCodecProxy stop not alive", null);
            }
            k1.a(93);
            this.f384831a.stop();
            k1.a(94);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy stop", new Object[0]);
            u(38, e16, this.f384832b);
            throw e16;
        }
    }
}
