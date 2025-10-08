package com.tencent.mm.plugin.vqm;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public class p extends com.tencent.mm.protobuf.f {
    public static final p K = new p();
    public long A;
    public long B;
    public r C;
    public long D;
    public int E;
    public q F;
    public q G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean[] f167411J = new boolean[30];

    /* renamed from: d, reason: collision with root package name */
    public long f167412d;

    /* renamed from: e, reason: collision with root package name */
    public long f167413e;

    /* renamed from: f, reason: collision with root package name */
    public long f167414f;

    /* renamed from: g, reason: collision with root package name */
    public long f167415g;

    /* renamed from: h, reason: collision with root package name */
    public long f167416h;

    /* renamed from: i, reason: collision with root package name */
    public long f167417i;

    /* renamed from: m, reason: collision with root package name */
    public long f167418m;

    /* renamed from: n, reason: collision with root package name */
    public long f167419n;

    /* renamed from: o, reason: collision with root package name */
    public long f167420o;

    /* renamed from: p, reason: collision with root package name */
    public long f167421p;

    /* renamed from: q, reason: collision with root package name */
    public long f167422q;

    /* renamed from: r, reason: collision with root package name */
    public long f167423r;

    /* renamed from: s, reason: collision with root package name */
    public long f167424s;

    /* renamed from: t, reason: collision with root package name */
    public long f167425t;

    /* renamed from: u, reason: collision with root package name */
    public s f167426u;

    /* renamed from: v, reason: collision with root package name */
    public s f167427v;

    /* renamed from: w, reason: collision with root package name */
    public long f167428w;

    /* renamed from: x, reason: collision with root package name */
    public long f167429x;

    /* renamed from: y, reason: collision with root package name */
    public long f167430y;

    /* renamed from: z, reason: collision with root package name */
    public long f167431z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(Long.valueOf(this.f167412d), Long.valueOf(pVar.f167412d)) && oy0.f.a(Long.valueOf(this.f167413e), Long.valueOf(pVar.f167413e)) && oy0.f.a(Long.valueOf(this.f167414f), Long.valueOf(pVar.f167414f)) && oy0.f.a(Long.valueOf(this.f167415g), Long.valueOf(pVar.f167415g)) && oy0.f.a(Long.valueOf(this.f167416h), Long.valueOf(pVar.f167416h)) && oy0.f.a(Long.valueOf(this.f167417i), Long.valueOf(pVar.f167417i)) && oy0.f.a(Long.valueOf(this.f167418m), Long.valueOf(pVar.f167418m)) && oy0.f.a(Long.valueOf(this.f167419n), Long.valueOf(pVar.f167419n)) && oy0.f.a(Long.valueOf(this.f167420o), Long.valueOf(pVar.f167420o)) && oy0.f.a(Long.valueOf(this.f167421p), Long.valueOf(pVar.f167421p)) && oy0.f.a(Long.valueOf(this.f167422q), Long.valueOf(pVar.f167422q)) && oy0.f.a(Long.valueOf(this.f167423r), Long.valueOf(pVar.f167423r)) && oy0.f.a(Long.valueOf(this.f167424s), Long.valueOf(pVar.f167424s)) && oy0.f.a(Long.valueOf(this.f167425t), Long.valueOf(pVar.f167425t)) && oy0.f.a(this.f167426u, pVar.f167426u) && oy0.f.a(this.f167427v, pVar.f167427v) && oy0.f.a(Long.valueOf(this.f167428w), Long.valueOf(pVar.f167428w)) && oy0.f.a(Long.valueOf(this.f167429x), Long.valueOf(pVar.f167429x)) && oy0.f.a(Long.valueOf(this.f167430y), Long.valueOf(pVar.f167430y)) && oy0.f.a(Long.valueOf(this.f167431z), Long.valueOf(pVar.f167431z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(pVar.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(pVar.B)) && oy0.f.a(this.C, pVar.C) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(pVar.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(pVar.E)) && oy0.f.a(this.F, pVar.F) && oy0.f.a(this.G, pVar.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(pVar.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(pVar.I));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        r rVar;
        boolean[] zArr = this.f167411J;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167412d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167413e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f167414f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167415g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f167416h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f167417i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f167418m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f167419n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f167420o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f167421p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f167422q);
            }
            if (zArr[12]) {
                aVar.h(12, this.f167423r);
            }
            if (zArr[13]) {
                aVar.h(13, this.f167424s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f167425t);
            }
            s sVar = this.f167426u;
            if (sVar != null && zArr[15]) {
                aVar.e(15, sVar.f167465d);
            }
            s sVar2 = this.f167427v;
            if (sVar2 != null && zArr[16]) {
                aVar.e(16, sVar2.f167465d);
            }
            if (zArr[17]) {
                aVar.h(17, this.f167428w);
            }
            if (zArr[18]) {
                aVar.h(18, this.f167429x);
            }
            if (zArr[19]) {
                aVar.h(19, this.f167430y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f167431z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.h(22, this.B);
            }
            r rVar2 = this.C;
            if (rVar2 != null && zArr[23]) {
                aVar.e(23, rVar2.f167458d);
            }
            if (zArr[24]) {
                aVar.h(24, this.D);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            q qVar = this.F;
            if (qVar != null && zArr[26]) {
                aVar.e(26, qVar.f167437d);
            }
            q qVar2 = this.G;
            if (qVar2 != null && zArr[27]) {
                aVar.e(27, qVar2.f167437d);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            if (zArr[29]) {
                aVar.e(29, this.I);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f167412d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167413e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f167414f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f167415g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f167416h);
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f167417i);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f167418m);
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f167419n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f167420o);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f167421p);
            }
            if (zArr[11]) {
                iH += gl5.a.h(11, this.f167422q);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f167423r);
            }
            if (zArr[13]) {
                iH += gl5.a.h(13, this.f167424s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f167425t);
            }
            s sVar3 = this.f167426u;
            if (sVar3 != null && zArr[15]) {
                iH += gl5.a.e(15, sVar3.f167465d);
            }
            s sVar4 = this.f167427v;
            if (sVar4 != null && zArr[16]) {
                iH += gl5.a.e(16, sVar4.f167465d);
            }
            if (zArr[17]) {
                iH += gl5.a.h(17, this.f167428w);
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f167429x);
            }
            if (zArr[19]) {
                iH += gl5.a.h(19, this.f167430y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f167431z);
            }
            if (zArr[21]) {
                iH += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.h(22, this.B);
            }
            r rVar3 = this.C;
            if (rVar3 != null && zArr[23]) {
                iH += gl5.a.e(23, rVar3.f167458d);
            }
            if (zArr[24]) {
                iH += gl5.a.h(24, this.D);
            }
            if (zArr[25]) {
                iH += gl5.a.e(25, this.E);
            }
            q qVar3 = this.F;
            if (qVar3 != null && zArr[26]) {
                iH += gl5.a.e(26, qVar3.f167437d);
            }
            q qVar4 = this.G;
            if (qVar4 != null && zArr[27]) {
                iH += gl5.a.e(27, qVar4.f167437d);
            }
            if (zArr[28]) {
                iH += gl5.a.e(28, this.H);
            }
            return zArr[29] ? iH + gl5.a.e(29, this.I) : iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f167412d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167413e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167414f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167415g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167416h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167417i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f167418m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f167419n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167420o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167421p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167422q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f167423r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f167424s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167425t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f167426u = s.a(aVar3.g(iIntValue));
                zArr[15] = true;
                return 0;
            case 16:
                this.f167427v = s.a(aVar3.g(iIntValue));
                zArr[16] = true;
                return 0;
            case 17:
                this.f167428w = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f167429x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f167430y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f167431z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.i(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                int iG = aVar3.g(iIntValue);
                if (iG == 0) {
                    rVar = r.VQMProfileInfoMatrixRebootNull;
                } else if (iG != 19999) {
                    switch (iG) {
                        case 10000:
                            rVar = r.VQMProfileInfoMatrixRebootBegin;
                            break;
                        case 10001:
                            rVar = r.VQMProfileInfoMatrixRebootOsVersionChange;
                            break;
                        case 10002:
                            rVar = r.VQMProfileInfoMatrixRebootAppVersionChange;
                            break;
                        case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                            rVar = r.VQMProfileInfoMatrixRebootOsReboot;
                            break;
                        case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                            rVar = r.VQMProfileInfoMatrixRebootNormalCrash;
                            break;
                        case 10005:
                            rVar = r.VQMProfileInfoMatrixRebootQuitByExit;
                            break;
                        case 10006:
                            rVar = r.VQMProfileInfoMatrixRebootQuitByUser;
                            break;
                        case CdnLogic.kMediaTypeFavoriteBigFile /* 10007 */:
                            rVar = r.VQMProfileInfoMatrixRebootAppSuspendOom;
                            break;
                        case 10008:
                            rVar = r.VQMProfileInfoMatrixRebootAppBackgroundOom;
                            break;
                        case 10009:
                            rVar = r.VQMProfileInfoMatrixRebootAppForegroundOom;
                            break;
                        case 10010:
                            rVar = r.VQMProfileInfoMatrixRebootPrewarmLaunch;
                            break;
                        case CdnLogic.kMediaTypeBeatificFile /* 10011 */:
                            rVar = r.VQMProfileInfoMatrixRebootAppForegroundDeadLoop;
                            break;
                        case 10012:
                            rVar = r.VQMProfileInfoMatrixRebootAppSuspendCrash;
                            break;
                        case 10013:
                            rVar = r.VQMProfileInfoMatrixRebootBackgroundFetchLaunch;
                            break;
                        default:
                            switch (iG) {
                                case CdnLogic.kMediaTypeExposeImage /* 11000 */:
                                    rVar = r.VQMProfileInfoMatrixRebootExitSelfForAndroid;
                                    break;
                                case 11001:
                                    rVar = r.VQMProfileInfoMatrixRebootSignaledForAndroid;
                                    break;
                                case 11002:
                                    rVar = r.VQMProfileInfoMatrixRebootLowMemoryForAndroid;
                                    break;
                                case 11003:
                                    rVar = r.VQMProfileInfoMatrixRebootCrashForAndroid;
                                    break;
                                case 11004:
                                    rVar = r.VQMProfileInfoMatrixRebootNativeCrashForAndroid;
                                    break;
                                case 11005:
                                    rVar = r.VQMProfileInfoMatrixRebootANRForAndroid;
                                    break;
                                case 11006:
                                    rVar = r.VQMProfileInfoMatrixRebootInitializationFailureForAndroid;
                                    break;
                                case 11007:
                                    rVar = r.VQMProfileInfoMatrixRebootPermissionChangeForAndroid;
                                    break;
                                case 11008:
                                    rVar = r.VQMProfileInfoMatrixRebootExcessiveResourceUsageForAndroid;
                                    break;
                                case 11009:
                                    rVar = r.VQMProfileInfoMatrixRebootUserRequestedForAndroid;
                                    break;
                                case 11010:
                                    rVar = r.VQMProfileInfoMatrixRebootUserStoppedForAndroid;
                                    break;
                                case 11011:
                                    rVar = r.VQMProfileInfoMatrixRebootDependencyDiedForAndroid;
                                    break;
                                case 11012:
                                    rVar = r.VQMProfileInfoMatrixRebootOtherForAndroid;
                                    break;
                                case 11013:
                                    rVar = r.VQMProfileInfoMatrixRebootFreezerForAndroid;
                                    break;
                                case 11014:
                                    rVar = r.VQMProfileInfoMatrixRebootPackageStateChangeForAndroid;
                                    break;
                                case 11015:
                                    rVar = r.VQMProfileInfoMatrixRebootPackageUpdatedForAndroid;
                                    break;
                                default:
                                    rVar = null;
                                    break;
                            }
                    }
                } else {
                    rVar = r.VQMProfileInfoMatrixRebootUnknown;
                }
                this.C = rVar;
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.i(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = q.a(aVar3.g(iIntValue));
                zArr[26] = true;
                return 0;
            case 27:
                this.G = q.a(aVar3.g(iIntValue));
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.g(iIntValue);
                zArr[29] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (p) super.parseFrom(bArr);
    }
}
