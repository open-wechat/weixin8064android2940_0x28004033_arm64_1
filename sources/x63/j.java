package x63;

import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vn.i1;

/* loaded from: classes13.dex */
public class j implements a {

    /* renamed from: a */
    public fo.c f421079a;

    /* renamed from: b */
    public p f421080b;

    /* renamed from: c */
    public long f421081c;

    /* renamed from: d */
    public long f421082d;

    /* renamed from: e */
    public MediaFormat f421083e;

    /* renamed from: f */
    public i1 f421084f;

    /* renamed from: i */
    public int f421087i;

    /* renamed from: j */
    public int f421088j;

    /* renamed from: k */
    public byte[] f421089k;

    /* renamed from: g */
    public final MediaCodec.BufferInfo f421085g = new MediaCodec.BufferInfo();

    /* renamed from: h */
    public int f421086h = -1;

    /* renamed from: l */
    public int f421090l = 0;

    /* renamed from: m */
    public boolean f421091m = false;

    @Override // x63.a
    public Point a() {
        return new Point(this.f421083e.getInteger("width"), this.f421083e.getInteger("height"));
    }

    @Override // x63.a
    public void b(p pVar) {
        this.f421080b = pVar;
    }

    @Override // x63.a
    public void c(int i16) {
        m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "setFrameDropInterval: %s", Integer.valueOf(i16));
        this.f421087i = i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0067, code lost:
    
        if (r15 < 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0069, code lost:
    
        r3 = r3[r15];
        r3.clear();
        r21.f421088j = r2.f(r3, 0);
        r3.position(0);
        r18 = r2.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "sampleTime: %s", java.lang.Long.valueOf(r18));
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x008b, code lost:
    
        if (r21.f421088j < 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0092, code lost:
    
        if (r18 < (r21.f421082d * 1000)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0095, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0097, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0098, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "sawInputEOS: %s", java.lang.Boolean.valueOf(r2));
        r14 = r21.f421084f;
        r3 = r21.f421088j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00ac, code lost:
    
        if (r2 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00ae, code lost:
    
        r20 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00b2, code lost:
    
        r20 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00b4, code lost:
    
        r14.p(r15, 0, r3, r18, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ba, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSightRemuxMediaCodecDecoder", "input buffer not available", null);
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00be, code lost:
    
        r3 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        r12 = android.os.SystemClock.elapsedRealtime();
        r3 = g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "drain cost2 %d", java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime() - r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00da, code lost:
    
        if (r3 == false) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00f5 A[EDGE_INSN: B:114:0x00f5->B:101:0x00f5 BREAK  A[LOOP:0: B:63:0x0007->B:116:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e0  */
    @Override // x63.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x63.j.d():void");
    }

    @Override // x63.a
    public int e() {
        int integer = this.f421083e.getInteger("color-format");
        m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "src color format: %s", Integer.valueOf(integer));
        return integer != 19 ? 1 : 2;
    }

    @Override // x63.a
    public int f(String str, long j16, long j17, int i16) {
        MediaCodecInfo codecInfoAt;
        if (!x8.K0(str)) {
            m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "initDecoder, srcFilePath: %s, startTime: %s, endTime: %s, videoFps: %s", str, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16));
            try {
                fo.c cVar = new fo.c();
                this.f421079a = cVar;
                cVar.k(str);
                int i17 = 0;
                while (true) {
                    if (i17 >= this.f421079a.d()) {
                        break;
                    }
                    MediaFormat mediaFormatE = this.f421079a.e(i17);
                    if (mediaFormatE.getString("mime").toLowerCase().startsWith("video/")) {
                        this.f421086h = i17;
                        this.f421083e = mediaFormatE;
                        break;
                    }
                    i17++;
                }
                int i18 = this.f421086h;
                if (i18 < 0) {
                    return -1;
                }
                this.f421081c = j16;
                this.f421082d = j17;
                this.f421079a.i(i18);
                String string = this.f421083e.getString("mime");
                this.f421084f = i1.c(string);
                int codecCount = MediaCodecList.getCodecCount();
                int i19 = 0;
                loop1: while (true) {
                    if (i19 >= codecCount) {
                        codecInfoAt = null;
                        break;
                    }
                    codecInfoAt = MediaCodecList.getCodecInfoAt(i19);
                    if (!codecInfoAt.isEncoder()) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(string)) {
                                break loop1;
                            }
                        }
                    }
                    i19++;
                }
                m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "found codec: %s", codecInfoAt);
                if (codecInfoAt != null) {
                    m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "codec name: %s", codecInfoAt.getName());
                    int iH = h(codecInfoAt, string);
                    m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "found colorFormat: %s", Integer.valueOf(iH));
                    this.f421083e.setInteger("color-format", iH);
                }
                this.f421084f.a(this.f421083e, null, null, 0);
                this.f421084f.x();
                return 0;
            } catch (Exception e16) {
                m2.n("MicroMsg.MMSightRemuxMediaCodecDecoder", e16, "Init decoder failed : %s", e16.getMessage());
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x01b3, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01b4 A[LOOP:0: B:99:0x003e->B:173:0x01b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01b3 A[EDGE_INSN: B:179:0x01b3->B:172:0x01b3 BREAK  A[LOOP:0: B:99:0x003e->B:173:0x01b4], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g() {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x63.j.g():boolean");
    }

    public int h(MediaCodecInfo mediaCodecInfo, String str) {
        m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "selectColorFormat, mimeType: %s, codecInfo: %s", str, mediaCodecInfo);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "getCapabilitiesForType used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "color format length: %s", Integer.valueOf(capabilitiesForType.colorFormats.length));
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int[] iArr = capabilitiesForType.colorFormats;
            if (i16 >= iArr.length) {
                m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "codec: %s, colorFormat: %s", mediaCodecInfo.getName(), Integer.valueOf(i17));
                return i17;
            }
            int i18 = iArr[i16];
            m2.j("MicroMsg.MMSightRemuxMediaCodecDecoder", "capabilities colorFormat: %s", Integer.valueOf(i18));
            if ((i18 == 19 || i18 == 21) && (i18 > i17 || i18 == 21)) {
                i17 = i18;
            }
            i16++;
        }
    }
}
