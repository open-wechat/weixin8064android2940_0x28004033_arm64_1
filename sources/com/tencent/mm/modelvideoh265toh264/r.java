package com.tencent.mm.modelvideoh265toh264;

import android.graphics.Point;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class r implements a {

    /* renamed from: x */
    public static int f67606x = -1;

    /* renamed from: c */
    public int f67609c;

    /* renamed from: d */
    public int f67610d;

    /* renamed from: e */
    public int f67611e;

    /* renamed from: f */
    public int f67612f;

    /* renamed from: g */
    public int f67613g;

    /* renamed from: h */
    public int f67614h;

    /* renamed from: i */
    public int f67615i;

    /* renamed from: j */
    public int f67616j;

    /* renamed from: l */
    public q f67618l;

    /* renamed from: m */
    public e f67619m;

    /* renamed from: n */
    public p f67620n;

    /* renamed from: o */
    public VideoTransPara f67621o;

    /* renamed from: p */
    public String f67622p;

    /* renamed from: q */
    public fo.c f67623q;

    /* renamed from: r */
    public int f67624r;

    /* renamed from: s */
    public b f67625s;

    /* renamed from: u */
    public MediaFormat f67627u;

    /* renamed from: w */
    public final int f67629w;

    /* renamed from: a */
    public long f67607a = -1;

    /* renamed from: b */
    public long f67608b = -1;

    /* renamed from: k */
    public boolean f67617k = false;

    /* renamed from: t */
    public int f67626t = -1;

    /* renamed from: v */
    public boolean f67628v = false;

    public r(int i16) {
        m2.j("MicroMsg.VideoTranscoder", "create VideoTranscoder: %s", Integer.valueOf(i16));
        this.f67629w = i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00f4, code lost:
    
        if (r17 < 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00f6, code lost:
    
        r3 = r5[r17];
        r3.clear();
        r0.f67570j = r13.f(r3, 0);
        r3.position(0);
        r20 = r13.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaCodecTranscodeDecoder", "sampleTime: %s", java.lang.Long.valueOf(r20));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0118, code lost:
    
        if (r0.f67570j < 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x011f, code lost:
    
        if (r20 < (r0.f67564d * 1000)) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0122, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0124, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0125, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaCodecTranscodeDecoder", "sawInputEOS: %s", java.lang.Boolean.valueOf(r3));
        r5 = r0.f67566f;
        r14 = r0.f67570j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0139, code lost:
    
        if (r3 == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x013b, code lost:
    
        r22 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x013f, code lost:
    
        r22 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0141, code lost:
    
        r5.p(r17, 0, r14, r20, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0149, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaCodecTranscodeDecoder", "input buffer not available", null);
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x014d, code lost:
    
        r5 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        r14 = android.os.SystemClock.elapsedRealtime();
        r5 = r0.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaCodecTranscodeDecoder", "drain cost2 %d", java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime() - r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x016a, code lost:
    
        if (r5 == false) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0181 A[EDGE_INSN: B:145:0x0181->B:129:0x0181 BREAK  A[LOOP:0: B:92:0x0096->B:142:0x01f3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.r.a():void");
    }

    public int b(MediaFormat mediaFormat, boolean z16) {
        m2.j("MicroMsg.VideoTranscoder", "initDecoder, format: %s, filePath: %s, scaleFrame: %s", mediaFormat, this.f67622p, Boolean.valueOf(z16));
        this.f67627u = mediaFormat;
        this.f67628v = z16;
        g gVar = new g(this.f67623q, mediaFormat, this.f67624r);
        this.f67625s = gVar;
        int iB = gVar.b(this.f67622p, this.f67607a, this.f67608b);
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
        m2.j("MicroMsg.VideoTranscoder", "init decoder ret: %s", Integer.valueOf(iB));
        if (iB < 0) {
            m2.j("MicroMsg.VideoTranscoder", "init mediaCodecDecoder failed, try ffmepg", null);
            try {
                ((g) this.f67625s).d();
                this.f67625s = null;
            } catch (Exception unused) {
            }
            g gVar2 = new g(this.f67623q, mediaFormat, this.f67624r);
            this.f67625s = gVar2;
            iB = gVar2.b(this.f67622p, this.f67607a, this.f67608b);
        }
        ((g) this.f67625s).f67562b = this;
        m2.j("MicroMsg.VideoTranscoder", "init finish, ret: %d, decoderType: %d", Integer.valueOf(iB), Integer.valueOf(f67606x));
        return iB;
    }

    public void c() {
        m2.j("MicroMsg.VideoTranscoder", "release, decoderType: %d", Integer.valueOf(f67606x));
        try {
            try {
                b bVar = this.f67625s;
                if (bVar != null) {
                    ((g) bVar).d();
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.VideoTranscoder", "release error: %s", e16.getMessage());
            }
        } finally {
            MP4MuxerJNI.releaseDataBufLock(0);
            f67606x = -1;
        }
    }

    public final Point d(int i16, int i17, int i18, int i19) {
        int iMin;
        int i26;
        if (i16 <= i18 && i17 <= i19) {
            m2.j("MicroMsg.VideoTranscoder", "calc scale, small or equal to spec size", null);
            return null;
        }
        int iMax = Math.max(i16, i17);
        int iMin2 = Math.min(i16, i17);
        int iMax2 = Math.max(i18, i19);
        int iMin3 = Math.min(i18, i19);
        if (iMax % 16 == 0 && Math.abs(iMax - iMax2) < 16 && iMin2 % 16 == 0 && Math.abs(iMin2 - iMin3) < 16) {
            m2.j("MicroMsg.VideoTranscoder", "calc scale, same len divide by 16, no need scale", null);
            return null;
        }
        int i27 = iMax / 2;
        if (i27 == iMax2 && iMin2 / 2 == iMin3) {
            m2.j("MicroMsg.VideoTranscoder", "calc scale, double ratio", null);
            int i28 = i16 / 2;
            int i29 = i17 / 2;
            if (i28 % 2 != 0) {
                i28++;
            }
            if (i29 % 2 != 0) {
                i29++;
            }
            return new Point(i28, i29);
        }
        int i36 = iMin2 / 2;
        if (i27 % 16 == 0 && Math.abs(i27 - iMax2) < 16 && i36 % 16 == 0 && Math.abs(i36 - iMin3) < 16) {
            m2.j("MicroMsg.VideoTranscoder", "calc scale, double ratio divide by 16", null);
            int i37 = i16 / 2;
            int i38 = i17 / 2;
            if (i37 % 2 != 0) {
                i37++;
            }
            if (i38 % 2 != 0) {
                i38++;
            }
            return new Point(i37, i38);
        }
        Point point = new Point();
        if (i16 < i17) {
            iMin = Math.min(i18, i19);
            i26 = (int) (i17 / ((i16 * 1.0d) / iMin));
        } else {
            int iMin4 = Math.min(i18, i19);
            iMin = (int) (i16 / ((i17 * 1.0d) / iMin4));
            i26 = iMin4;
        }
        if (i26 % 2 != 0) {
            i26++;
        }
        if (iMin % 2 != 0) {
            iMin++;
        }
        m2.j("MicroMsg.VideoTranscoder", "calc scale, outputsize: %s %s", Integer.valueOf(iMin), Integer.valueOf(i26));
        point.x = iMin;
        point.y = i26;
        int i39 = iMin % 16;
        if (i39 != 0) {
            int iMin5 = iMin - Math.min(16, i39);
            iMin = iMin5 < Integer.MAX_VALUE ? iMin5 : iMin - i39;
        }
        point.x = iMin;
        int i46 = point.y;
        int i47 = i46 % 16;
        if (i47 != 0) {
            int iMin6 = i46 - Math.min(16, i47);
            i46 = iMin6 < Integer.MAX_VALUE ? iMin6 : i46 - i47;
        }
        point.y = i46;
        return point;
    }
}
