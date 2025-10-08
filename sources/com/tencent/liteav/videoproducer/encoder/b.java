package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.t;
import com.tencent.liteav.videobase.videobase.e;
import com.tencent.liteav.videoproducer.encoder.e;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;
import com.tencent.liteav.videoproducer.producer.a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f28668a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f28669b;

    /* renamed from: c, reason: collision with root package name */
    public CustomHandler f28670c;

    /* renamed from: d, reason: collision with root package name */
    public MediaCodec f28671d;

    /* renamed from: e, reason: collision with root package name */
    public e.a f28672e;

    /* renamed from: f, reason: collision with root package name */
    public VideoEncodeParams f28673f;

    /* renamed from: l, reason: collision with root package name */
    private final com.tencent.liteav.videobase.videobase.c f28679l;

    /* renamed from: y, reason: collision with root package name */
    private ServerVideoProducerConfig f28692y;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f28681n = null;

    /* renamed from: o, reason: collision with root package name */
    private boolean f28682o = true;

    /* renamed from: g, reason: collision with root package name */
    public long f28674g = 0;

    /* renamed from: h, reason: collision with root package name */
    public t f28675h = null;

    /* renamed from: p, reason: collision with root package name */
    private long f28683p = 0;

    /* renamed from: q, reason: collision with root package name */
    private long f28684q = 0;

    /* renamed from: r, reason: collision with root package name */
    private long f28685r = 0;

    /* renamed from: s, reason: collision with root package name */
    private int f28686s = -1;

    /* renamed from: i, reason: collision with root package name */
    public final Deque<Long> f28676i = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    private long f28687t = 0;

    /* renamed from: u, reason: collision with root package name */
    private long f28688u = 0;

    /* renamed from: v, reason: collision with root package name */
    private long f28689v = 0;

    /* renamed from: w, reason: collision with root package name */
    private long f28690w = Long.MIN_VALUE;

    /* renamed from: x, reason: collision with root package name */
    private boolean f28691x = false;

    /* renamed from: z, reason: collision with root package name */
    private double f28693z = 0.0d;
    private long A = 0;
    private long B = 0;
    private long C = 0;
    private long D = 0;
    private long E = 0;
    private final Deque<Long> F = new LinkedList();
    private int G = 0;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicLong f28677j = new AtomicLong(0);
    private final List<Long> H = new ArrayList();
    private final AtomicLong I = new AtomicLong(0);

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f28678k = c.a(this);

    /* renamed from: m, reason: collision with root package name */
    private final a.EnumC0016a f28680m = a.EnumC0016a.STREAM_TYPE_BIG_VIDEO;

    public b(Bundle bundle, com.tencent.liteav.videobase.videobase.c cVar, String str) {
        this.f28679l = cVar;
        this.f28669b = bundle;
        this.f28668a = str + "SurfaceInputVideoEncoder_" + hashCode();
    }

    private void e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= this.A + TimeUnit.SECONDS.toMillis(2L)) {
            this.B++;
            return;
        }
        this.f28693z = (this.B * 1000.0d) / (jElapsedRealtime - this.A);
        this.B = 1L;
        this.A = jElapsedRealtime;
        Iterator<Long> it = this.H.iterator();
        long j16 = -1;
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            if (j16 < jLongValue) {
                j16 = jLongValue;
            }
        }
        this.I.set(j16);
        this.H.clear();
    }

    public final void a(ServerVideoProducerConfig serverVideoProducerConfig) {
        this.f28692y = serverVideoProducerConfig;
        LiteavLog.i(this.f28668a, "Set serverConfig: " + this.f28692y);
    }

    public final void b() {
        if (this.f28675h != null) {
            LiteavLog.i(this.f28668a, "stopEosTimer");
            this.f28675h.a();
            this.f28675h = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 933
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.b.c():void");
    }

    public final void d() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 19 || this.f28671d == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.f28671d.setParameters(bundle);
        } catch (Throwable th6) {
            LiteavLog.e(this.f28668a, "requestSyncFrame failed.", th6);
        }
    }

    public final void a(int i16) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i17 = 1; i17 <= 3; i17++) {
            this.F.addLast(Long.valueOf((i17 * 2000) + jElapsedRealtime));
        }
        this.G = i16;
    }

    private static byte[] b(byte[] bArr) {
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(20);
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int i19 = 1;
            if (i16 > length) {
                break;
            }
            int i26 = i16 + 2;
            if (i26 < length && bArr[i16] == 0 && bArr[i16 + 1] == 0 && bArr[i26] == 1) {
                i19 = 3;
            } else {
                int i27 = i16 + 3;
                if (i27 < length && bArr[i16] == 0 && bArr[i16 + 1] == 0 && bArr[i26] == 0 && bArr[i27] == 1) {
                    i19 = 4;
                }
            }
            if (i19 == 3 || i19 == 4 || i16 == length) {
                if (i18 != i16) {
                    arrayList.add(new int[]{i18, i16});
                    i17 += i16 - i18;
                }
                i18 = i16 + i19;
            }
            i16 += i19;
        }
        byte[] bArrA = com.tencent.liteav.videobase.utils.d.a(i17 + (arrayList.size() * 4));
        if (bArrA == null) {
            return bArr;
        }
        Iterator it = arrayList.iterator();
        int i28 = 0;
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            int i29 = iArr[1] - iArr[0];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(new byte[4]).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.putInt(i29);
            System.arraycopy(byteBufferOrder.array(), 0, bArrA, i28, 4);
            int i36 = i28 + 4;
            System.arraycopy(bArr, iArr[0], bArrA, i36, i29);
            i28 = i36 + i29;
        }
        return bArrA;
    }

    public final void a(MediaCodec mediaCodec, int i16) {
        if (mediaCodec == null || LiteavSystemInfo.getSystemOSVersionInt() < 19) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", i16 * 1024);
            mediaCodec.setParameters(bundle);
        } catch (Throwable th6) {
            LiteavLog.e(this.f28668a, "updateBitrateToMediaCodec failed.", th6);
        }
    }

    private void a(String str) {
        LiteavLog.e(this.f28668a, "notifyEncodeError message = ".concat(String.valueOf(str)));
        e.a aVar = this.f28672e;
        if (aVar != null) {
            aVar.onEncodedFail(e.a.ERR_VIDEO_ENCODE_FAIL);
        }
    }

    public final void a() {
        this.f28670c.removeMessages(10);
        a(this.f28671d);
        this.f28671d = null;
    }

    private MediaCodec b(String str) throws IOException {
        String name;
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
        try {
            name = mediaCodecCreateEncoderByType.getName();
        } catch (Throwable th6) {
            LiteavLog.e(this.f28668a, "mediaCodec getName failed.", th6);
            name = null;
        }
        LiteavLog.i(this.f28668a, "codecName=".concat(String.valueOf(name)));
        if (name == null || !name.equals("OMX.google.h264.encoder")) {
            return mediaCodecCreateEncoderByType;
        }
        LiteavLog.w(this.f28668a, "will be destroyed codecName=".concat(name));
        a(mediaCodecCreateEncoderByType);
        throw new IOException("this is a Google H264 soft encoder. cancel use MediaCodec.");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #1 {all -> 0x0168, blocks: (B:34:0x00a2, B:36:0x00bc, B:41:0x00ce, B:70:0x0160, B:71:0x0167), top: B:89:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0160 A[Catch: all -> 0x0168, TRY_ENTER, TryCatch #1 {all -> 0x0168, blocks: (B:34:0x00a2, B:36:0x00bc, B:41:0x00ce, B:70:0x0160, B:71:0x0167), top: B:89:0x00a2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.Surface a(com.tencent.liteav.videoproducer.encoder.VideoEncodeParams r9) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.b.a(com.tencent.liteav.videoproducer.encoder.VideoEncodeParams):android.view.Surface");
    }

    private boolean a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            return false;
        }
        try {
            LiteavLog.i(this.f28668a, "configure format: %s", mediaFormat);
            mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
            return true;
        } catch (Throwable th6) {
            LiteavLog.e(this.f28668a, "configure failed.", th6);
            return false;
        }
    }

    private static byte[] a(byte[] bArr) {
        byte[] bArrA;
        if (bArr.length > 5 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0 && bArr[5] == 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 3;
                if (i17 >= bArr.length) {
                    i16 = 0;
                    break;
                }
                byte b16 = bArr[i16];
                if ((b16 == 0 && bArr[i16 + 1] == 0 && bArr[i16 + 2] == 0 && bArr[i17] == 1) || (b16 == 0 && bArr[i16 + 1] == 0 && bArr[i16 + 2] == 1)) {
                    break;
                }
                i16++;
            }
            if (i16 == 0 || (bArrA = com.tencent.liteav.videobase.utils.d.a(bArr.length - i16)) == null) {
                return bArr;
            }
            System.arraycopy(bArr, i16, bArrA, 0, bArrA.length);
            return bArrA;
        }
        return bArr;
    }

    private void a(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Throwable th6) {
            LiteavLog.e(this.f28668a, "destroy mediaCodec stop failed.", th6);
        }
        try {
            mediaCodec.release();
        } catch (Throwable th7) {
            LiteavLog.e(this.f28668a, "destroy mediaCodec release failed.", th7);
        }
        LiteavLog.i(this.f28668a, "destroy mediaCodec");
    }
}
