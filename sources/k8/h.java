package k8;

import android.util.Pair;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import j9.d0;

/* loaded from: classes15.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final int f286975a = d0.f("vide");

    /* renamed from: b, reason: collision with root package name */
    public static final int f286976b = d0.f("soun");

    /* renamed from: c, reason: collision with root package name */
    public static final int f286977c = d0.f(MimeTypes.BASE_TYPE_TEXT);

    /* renamed from: d, reason: collision with root package name */
    public static final int f286978d = d0.f("sbtl");

    /* renamed from: e, reason: collision with root package name */
    public static final int f286979e = d0.f("subt");

    /* renamed from: f, reason: collision with root package name */
    public static final int f286980f = d0.f("clcp");

    /* renamed from: g, reason: collision with root package name */
    public static final int f286981g;

    static {
        d0.f("cenc");
        f286981g = d0.f("meta");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair a(j9.p r3, int r4) {
        /*
            int r4 = r4 + 8
            int r4 = r4 + 4
            r3.w(r4)
            r4 = 1
            r3.x(r4)
            b(r3)
            r0 = 2
            r3.x(r0)
            int r1 = r3.m()
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L1d
            r3.x(r0)
        L1d:
            r2 = r1 & 64
            if (r2 == 0) goto L28
            int r2 = r3.r()
            r3.x(r2)
        L28:
            r2 = 32
            r1 = r1 & r2
            if (r1 == 0) goto L30
            r3.x(r0)
        L30:
            r3.x(r4)
            b(r3)
            int r0 = r3.m()
            if (r0 == r2) goto L8b
            r1 = 33
            if (r0 == r1) goto L88
            r1 = 35
            if (r0 == r1) goto L85
            r1 = 64
            if (r0 == r1) goto L82
            r1 = 107(0x6b, float:1.5E-43)
            r2 = 0
            if (r0 == r1) goto L7b
            r1 = 96
            if (r0 == r1) goto L78
            r1 = 97
            if (r0 == r1) goto L78
            r1 = 165(0xa5, float:2.31E-43)
            if (r0 == r1) goto L75
            r1 = 166(0xa6, float:2.33E-43)
            if (r0 == r1) goto L72
            switch(r0) {
                case 102: goto L82;
                case 103: goto L82;
                case 104: goto L82;
                default: goto L60;
            }
        L60:
            switch(r0) {
                case 169: goto L6b;
                case 170: goto L64;
                case 171: goto L64;
                case 172: goto L6b;
                default: goto L63;
            }
        L63:
            goto L8d
        L64:
            java.lang.String r3 = "audio/vnd.dts.hd"
            android.util.Pair r3 = android.util.Pair.create(r3, r2)
            return r3
        L6b:
            java.lang.String r3 = "audio/vnd.dts"
            android.util.Pair r3 = android.util.Pair.create(r3, r2)
            return r3
        L72:
            java.lang.String r2 = "audio/eac3"
            goto L8d
        L75:
            java.lang.String r2 = "audio/ac3"
            goto L8d
        L78:
            java.lang.String r2 = "video/mpeg2"
            goto L8d
        L7b:
            java.lang.String r3 = "audio/mpeg"
            android.util.Pair r3 = android.util.Pair.create(r3, r2)
            return r3
        L82:
            java.lang.String r2 = "audio/mp4a-latm"
            goto L8d
        L85:
            java.lang.String r2 = "video/hevc"
            goto L8d
        L88:
            java.lang.String r2 = "video/avc"
            goto L8d
        L8b:
            java.lang.String r2 = "video/mp4v-es"
        L8d:
            r0 = 12
            r3.x(r0)
            r3.x(r4)
            int r4 = b(r3)
            byte[] r0 = new byte[r4]
            r1 = 0
            r3.b(r0, r1, r4)
            android.util.Pair r3 = android.util.Pair.create(r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.h.a(j9.p, int):android.util.Pair");
    }

    public static int b(j9.p pVar) {
        int iM = pVar.m();
        int i16 = iM & 127;
        while ((iM & 128) == 128) {
            iM = pVar.m();
            i16 = (i16 << 7) | (iM & 127);
        }
        return i16;
    }

    public static Pair c(j9.p pVar, int i16, int i17) {
        Integer num;
        r rVar;
        Pair pairCreate;
        int i18;
        int i19;
        byte[] bArr;
        int i26 = pVar.f278622b;
        while (i26 - i16 < i17) {
            pVar.w(i26);
            int iC = pVar.c();
            j9.a.b(iC > 0, "childAtomSize should be positive");
            if (pVar.c() == c.W) {
                int i27 = i26 + 8;
                int i28 = 0;
                int i29 = -1;
                String strK = null;
                Integer numValueOf = null;
                while (i27 - i26 < iC) {
                    pVar.w(i27);
                    int iC2 = pVar.c();
                    int iC3 = pVar.c();
                    if (iC3 == c.f286910c0) {
                        numValueOf = Integer.valueOf(pVar.c());
                    } else if (iC3 == c.X) {
                        pVar.x(4);
                        strK = pVar.k(4);
                    } else if (iC3 == c.Y) {
                        i29 = i27;
                        i28 = iC2;
                    }
                    i27 += iC2;
                }
                if ("cenc".equals(strK) || "cbc1".equals(strK) || "cens".equals(strK) || "cbcs".equals(strK)) {
                    j9.a.b(numValueOf != null, "frma atom is mandatory");
                    j9.a.b(i29 != -1, "schi atom is mandatory");
                    int i36 = i29 + 8;
                    while (true) {
                        if (i36 - i29 >= i28) {
                            num = numValueOf;
                            rVar = null;
                            break;
                        }
                        pVar.w(i36);
                        int iC4 = pVar.c();
                        if (pVar.c() == c.Z) {
                            int iC5 = (pVar.c() >> 24) & 255;
                            pVar.x(1);
                            if (iC5 == 0) {
                                pVar.x(1);
                                i18 = 0;
                                i19 = 0;
                            } else {
                                int iM = pVar.m();
                                int i37 = (iM & 240) >> 4;
                                i18 = iM & 15;
                                i19 = i37;
                            }
                            boolean z16 = pVar.m() == 1;
                            int iM2 = pVar.m();
                            byte[] bArr2 = new byte[16];
                            pVar.b(bArr2, 0, 16);
                            if (z16 && iM2 == 0) {
                                int iM3 = pVar.m();
                                byte[] bArr3 = new byte[iM3];
                                pVar.b(bArr3, 0, iM3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = numValueOf;
                            rVar = new r(z16, strK, iM2, bArr2, i19, i18, bArr);
                        } else {
                            i36 += iC4;
                        }
                    }
                    j9.a.b(rVar != null, "tenc atom is mandatory");
                    pairCreate = Pair.create(num, rVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i26 += iC;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:409:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static k8.q d(k8.a r49, k8.b r50, long r51, com.google.android.exoplayer2.drm.DrmInitData r53, boolean r54, boolean r55) throws c8.x {
        /*
            Method dump skipped, instructions count: 2056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.h.d(k8.a, k8.b, long, com.google.android.exoplayer2.drm.DrmInitData, boolean, boolean):k8.q");
    }
}
