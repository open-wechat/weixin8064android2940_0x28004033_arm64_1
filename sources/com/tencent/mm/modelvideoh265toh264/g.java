package com.tencent.mm.modelvideoh265toh264;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.i1;

/* loaded from: classes13.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final fo.c f67561a;

    /* renamed from: b, reason: collision with root package name */
    public a f67562b;

    /* renamed from: c, reason: collision with root package name */
    public long f67563c;

    /* renamed from: d, reason: collision with root package name */
    public long f67564d;

    /* renamed from: e, reason: collision with root package name */
    public MediaFormat f67565e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f67566f;

    /* renamed from: h, reason: collision with root package name */
    public final int f67568h;

    /* renamed from: i, reason: collision with root package name */
    public int f67569i;

    /* renamed from: j, reason: collision with root package name */
    public int f67570j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f67571k;

    /* renamed from: g, reason: collision with root package name */
    public final MediaCodec.BufferInfo f67567g = new MediaCodec.BufferInfo();

    /* renamed from: l, reason: collision with root package name */
    public int f67572l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f67573m = -1;

    public g(fo.c cVar, MediaFormat mediaFormat, int i16) {
        m2.j("MicroMsg.MediaCodecTranscodeDecoder", "create MediaCodecTranscodeDecoder: %s, %s, %s", cVar, mediaFormat, Integer.valueOf(i16));
        this.f67561a = cVar;
        this.f67565e = mediaFormat;
        this.f67568h = i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x04ae, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04af A[LOOP:0: B:7:0x003e->B:167:0x04af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.g.a():boolean");
    }

    public int b(String str, long j16, long j17) {
        MediaCodecInfo codecInfoAt;
        this.f67563c = j16;
        this.f67564d = j17;
        m2.j("MicroMsg.MediaCodecTranscodeDecoder", "initDecoder() called with: format = [" + this.f67565e + "]", null);
        try {
            String string = this.f67565e.getString("mime");
            if ("video/dolby-vision".equalsIgnoreCase(string) && !h63.e.f()) {
                string = "video/hevc";
            }
            this.f67566f = i1.c(string);
            int codecCount = MediaCodecList.getCodecCount();
            int i16 = 0;
            loop0: while (true) {
                if (i16 >= codecCount) {
                    codecInfoAt = null;
                    break;
                }
                codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
                if (!codecInfoAt.isEncoder()) {
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (str2.equalsIgnoreCase(string)) {
                            break loop0;
                        }
                    }
                }
                i16++;
            }
            m2.j("MicroMsg.MediaCodecTranscodeDecoder", "found codec: %s", codecInfoAt);
            if (codecInfoAt != null) {
                m2.j("MicroMsg.MediaCodecTranscodeDecoder", "codec name: %s", codecInfoAt.getName());
                int iC = c(codecInfoAt, string);
                this.f67573m = iC;
                m2.j("MicroMsg.MediaCodecTranscodeDecoder", "found colorFormat: %s", Integer.valueOf(iC));
                this.f67565e.setInteger("color-format", this.f67573m);
            }
            this.f67566f.a(this.f67565e, null, null, 0);
            this.f67566f.x();
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecTranscodeDecoder", e16, "Init decoder failed : %s", e16.getMessage());
            return -1;
        }
    }

    public int c(MediaCodecInfo mediaCodecInfo, String str) {
        m2.j("MicroMsg.MediaCodecTranscodeDecoder", "selectColorFormat, mimeType: %s, codecInfo: %s", str, mediaCodecInfo);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        m2.j("MicroMsg.MediaCodecTranscodeDecoder", "getCapabilitiesForType used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        m2.j("MicroMsg.MediaCodecTranscodeDecoder", "color format length: %s", Integer.valueOf(capabilitiesForType.colorFormats.length));
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int[] iArr = capabilitiesForType.colorFormats;
            if (i16 >= iArr.length) {
                m2.j("MicroMsg.MediaCodecTranscodeDecoder", "codec: %s, colorFormat: %s", mediaCodecInfo.getName(), Integer.valueOf(i17));
                return i17;
            }
            int i18 = iArr[i16];
            m2.j("MicroMsg.MediaCodecTranscodeDecoder", "capabilities colorFormat: %s", Integer.valueOf(i18));
            if ((i18 == 19 || i18 == 21) && (i18 > i17 || i18 == 21)) {
                i17 = i18;
            }
            i16++;
        }
    }

    public void d() {
        if (this.f67566f != null) {
            try {
                m2.j("MicroMsg.MediaCodecTranscodeDecoder", "stop decoder", null);
                this.f67566f.y();
                this.f67566f.q();
                this.f67566f = null;
            } catch (Exception e16) {
                m2.n("MicroMsg.MediaCodecTranscodeDecoder", e16, "stop decoder error: %s", e16.getMessage());
            }
        }
    }
}
