package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public class l extends com.tencent.mm.protobuf.f {
    public static final l E = new l();
    public long A;
    public long B;
    public int C;
    public final boolean[] D = new boolean[24];

    /* renamed from: d, reason: collision with root package name */
    public long f167363d;

    /* renamed from: e, reason: collision with root package name */
    public long f167364e;

    /* renamed from: f, reason: collision with root package name */
    public int f167365f;

    /* renamed from: g, reason: collision with root package name */
    public o f167366g;

    /* renamed from: h, reason: collision with root package name */
    public n f167367h;

    /* renamed from: i, reason: collision with root package name */
    public m f167368i;

    /* renamed from: m, reason: collision with root package name */
    public m f167369m;

    /* renamed from: n, reason: collision with root package name */
    public long f167370n;

    /* renamed from: o, reason: collision with root package name */
    public long f167371o;

    /* renamed from: p, reason: collision with root package name */
    public long f167372p;

    /* renamed from: q, reason: collision with root package name */
    public long f167373q;

    /* renamed from: r, reason: collision with root package name */
    public long f167374r;

    /* renamed from: s, reason: collision with root package name */
    public long f167375s;

    /* renamed from: t, reason: collision with root package name */
    public long f167376t;

    /* renamed from: u, reason: collision with root package name */
    public long f167377u;

    /* renamed from: v, reason: collision with root package name */
    public long f167378v;

    /* renamed from: w, reason: collision with root package name */
    public int f167379w;

    /* renamed from: x, reason: collision with root package name */
    public int f167380x;

    /* renamed from: y, reason: collision with root package name */
    public int f167381y;

    /* renamed from: z, reason: collision with root package name */
    public long f167382z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Long.valueOf(this.f167363d), Long.valueOf(lVar.f167363d)) && oy0.f.a(Long.valueOf(this.f167364e), Long.valueOf(lVar.f167364e)) && oy0.f.a(Integer.valueOf(this.f167365f), Integer.valueOf(lVar.f167365f)) && oy0.f.a(this.f167366g, lVar.f167366g) && oy0.f.a(this.f167367h, lVar.f167367h) && oy0.f.a(this.f167368i, lVar.f167368i) && oy0.f.a(this.f167369m, lVar.f167369m) && oy0.f.a(Long.valueOf(this.f167370n), Long.valueOf(lVar.f167370n)) && oy0.f.a(Long.valueOf(this.f167371o), Long.valueOf(lVar.f167371o)) && oy0.f.a(Long.valueOf(this.f167372p), Long.valueOf(lVar.f167372p)) && oy0.f.a(Long.valueOf(this.f167373q), Long.valueOf(lVar.f167373q)) && oy0.f.a(Long.valueOf(this.f167374r), Long.valueOf(lVar.f167374r)) && oy0.f.a(Long.valueOf(this.f167375s), Long.valueOf(lVar.f167375s)) && oy0.f.a(Long.valueOf(this.f167376t), Long.valueOf(lVar.f167376t)) && oy0.f.a(Long.valueOf(this.f167377u), Long.valueOf(lVar.f167377u)) && oy0.f.a(Long.valueOf(this.f167378v), Long.valueOf(lVar.f167378v)) && oy0.f.a(Integer.valueOf(this.f167379w), Integer.valueOf(lVar.f167379w)) && oy0.f.a(Integer.valueOf(this.f167380x), Integer.valueOf(lVar.f167380x)) && oy0.f.a(Integer.valueOf(this.f167381y), Integer.valueOf(lVar.f167381y)) && oy0.f.a(Long.valueOf(this.f167382z), Long.valueOf(lVar.f167382z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(lVar.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(lVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(lVar.C));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.D;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167363d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167364e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f167365f);
            }
            o oVar = this.f167366g;
            if (oVar != null && zArr[4]) {
                aVar.e(4, oVar.f167410d);
            }
            n nVar = this.f167367h;
            if (nVar != null && zArr[5]) {
                aVar.e(5, nVar.f167404d);
            }
            m mVar = this.f167368i;
            if (mVar != null && zArr[6]) {
                aVar.e(6, mVar.f167387d);
            }
            m mVar2 = this.f167369m;
            if (mVar2 != null && zArr[7]) {
                aVar.e(7, mVar2.f167387d);
            }
            if (zArr[8]) {
                aVar.h(8, this.f167370n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f167371o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f167372p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f167373q);
            }
            if (zArr[12]) {
                aVar.h(12, this.f167374r);
            }
            if (zArr[13]) {
                aVar.h(13, this.f167375s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f167376t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f167377u);
            }
            if (zArr[16]) {
                aVar.h(16, this.f167378v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f167379w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f167380x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f167381y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f167382z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            if (zArr[22]) {
                aVar.h(22, this.B);
            }
            if (zArr[23]) {
                aVar.e(23, this.C);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f167363d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167364e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f167365f);
            }
            o oVar2 = this.f167366g;
            if (oVar2 != null && zArr[4]) {
                iH += gl5.a.e(4, oVar2.f167410d);
            }
            n nVar2 = this.f167367h;
            if (nVar2 != null && zArr[5]) {
                iH += gl5.a.e(5, nVar2.f167404d);
            }
            m mVar3 = this.f167368i;
            if (mVar3 != null && zArr[6]) {
                iH += gl5.a.e(6, mVar3.f167387d);
            }
            m mVar4 = this.f167369m;
            if (mVar4 != null && zArr[7]) {
                iH += gl5.a.e(7, mVar4.f167387d);
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f167370n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f167371o);
            }
            if (zArr[10]) {
                iH += gl5.a.h(10, this.f167372p);
            }
            if (zArr[11]) {
                iH += gl5.a.h(11, this.f167373q);
            }
            if (zArr[12]) {
                iH += gl5.a.h(12, this.f167374r);
            }
            if (zArr[13]) {
                iH += gl5.a.h(13, this.f167375s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f167376t);
            }
            if (zArr[15]) {
                iH += gl5.a.h(15, this.f167377u);
            }
            if (zArr[16]) {
                iH += gl5.a.h(16, this.f167378v);
            }
            if (zArr[17]) {
                iH += gl5.a.e(17, this.f167379w);
            }
            if (zArr[18]) {
                iH += gl5.a.e(18, this.f167380x);
            }
            if (zArr[19]) {
                iH += gl5.a.e(19, this.f167381y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f167382z);
            }
            if (zArr[21]) {
                iH += gl5.a.h(21, this.A);
            }
            if (zArr[22]) {
                iH += gl5.a.h(22, this.B);
            }
            return zArr[23] ? iH + gl5.a.e(23, this.C) : iH;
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
        m mVar5 = m.VQMProfileInfoCommonKernalIlink;
        m mVar6 = m.VQMProfileInfoCommonKernalNormal;
        m mVar7 = m.VQMProfileInfoCommonKernalNull;
        o oVar3 = null;
        n nVar3 = null;
        switch (iIntValue) {
            case 1:
                this.f167363d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167364e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167365f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                int iG = aVar3.g(iIntValue);
                if (iG == 0) {
                    oVar3 = o.VQMProfileInfoCommonRoomTypeNull;
                } else if (iG == 19999) {
                    oVar3 = o.VQMProfileInfoCommonRoomTypeUnknown;
                } else if (iG == 10001) {
                    oVar3 = o.VQMProfileInfoCommonRoomTypeVoice;
                } else if (iG == 10002) {
                    oVar3 = o.VQMProfileInfoCommonRoomTypeVideo;
                }
                this.f167366g = oVar3;
                zArr[4] = true;
                return 0;
            case 5:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == 0) {
                    nVar3 = n.VQMProfileInfoCommonOpenFromNull;
                } else if (iG2 != 10007) {
                    switch (iG2) {
                        case 10000:
                            nVar3 = n.VQMProfileInfoCommonOpenFromUnknown;
                            break;
                        case 10001:
                            nVar3 = n.VQMProfileInfoCommonOpenFromBubble;
                            break;
                        case 10002:
                            nVar3 = n.VQMProfileInfoCommonOpenFromContact;
                            break;
                        case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                            nVar3 = n.VQMProfileInfoCommonOpenFromInputTool;
                            break;
                        case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                            nVar3 = n.VQMProfileInfoCommonOpenFromSignal;
                            break;
                        case 10005:
                            nVar3 = n.VQMProfileInfoCommonOpenFromExceptionTip;
                            break;
                        default:
                            switch (iG2) {
                                case 10100:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosApns;
                                    break;
                                case 10101:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosPushKit;
                                    break;
                                case 10102:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosCallKit;
                                    break;
                                case 10103:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosOpenIm;
                                    break;
                                case 10104:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosRightMenu;
                                    break;
                                case 10105:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosWidgetQuickCall;
                                    break;
                                case 10106:
                                    nVar3 = n.VQMProfileInfoCommonOpenFromIosCarPlay;
                                    break;
                            }
                    }
                } else {
                    nVar3 = n.VQMProfileInfoCommonOpenFromInviteWhenCalling;
                }
                this.f167367h = nVar3;
                zArr[5] = true;
                return 0;
            case 6:
                int iG3 = aVar3.g(iIntValue);
                this.f167368i = iG3 != 0 ? iG3 != 10000 ? iG3 != 10001 ? null : mVar5 : mVar6 : mVar7;
                zArr[6] = true;
                return 0;
            case 7:
                int iG4 = aVar3.g(iIntValue);
                this.f167369m = iG4 != 0 ? iG4 != 10000 ? iG4 != 10001 ? null : mVar5 : mVar6 : mVar7;
                zArr[7] = true;
                return 0;
            case 8:
                this.f167370n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167371o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167372p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167373q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f167374r = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f167375s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167376t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f167377u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f167378v = aVar3.i(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f167379w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f167380x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f167381y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f167382z = aVar3.i(iIntValue);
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
                this.C = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l) super.parseFrom(bArr);
    }
}
