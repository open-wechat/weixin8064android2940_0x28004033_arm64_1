package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public class j extends com.tencent.mm.protobuf.f {
    public static final j C = new j();
    public long A;
    public final boolean[] B = new boolean[22];

    /* renamed from: d, reason: collision with root package name */
    public long f167336d;

    /* renamed from: e, reason: collision with root package name */
    public long f167337e;

    /* renamed from: f, reason: collision with root package name */
    public long f167338f;

    /* renamed from: g, reason: collision with root package name */
    public long f167339g;

    /* renamed from: h, reason: collision with root package name */
    public long f167340h;

    /* renamed from: i, reason: collision with root package name */
    public long f167341i;

    /* renamed from: m, reason: collision with root package name */
    public long f167342m;

    /* renamed from: n, reason: collision with root package name */
    public long f167343n;

    /* renamed from: o, reason: collision with root package name */
    public int f167344o;

    /* renamed from: p, reason: collision with root package name */
    public int f167345p;

    /* renamed from: q, reason: collision with root package name */
    public int f167346q;

    /* renamed from: r, reason: collision with root package name */
    public int f167347r;

    /* renamed from: s, reason: collision with root package name */
    public int f167348s;

    /* renamed from: t, reason: collision with root package name */
    public long f167349t;

    /* renamed from: u, reason: collision with root package name */
    public long f167350u;

    /* renamed from: v, reason: collision with root package name */
    public k f167351v;

    /* renamed from: w, reason: collision with root package name */
    public String f167352w;

    /* renamed from: x, reason: collision with root package name */
    public long f167353x;

    /* renamed from: y, reason: collision with root package name */
    public long f167354y;

    /* renamed from: z, reason: collision with root package name */
    public long f167355z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Long.valueOf(this.f167336d), Long.valueOf(jVar.f167336d)) && oy0.f.a(Long.valueOf(this.f167337e), Long.valueOf(jVar.f167337e)) && oy0.f.a(Long.valueOf(this.f167338f), Long.valueOf(jVar.f167338f)) && oy0.f.a(Long.valueOf(this.f167339g), Long.valueOf(jVar.f167339g)) && oy0.f.a(Long.valueOf(this.f167340h), Long.valueOf(jVar.f167340h)) && oy0.f.a(Long.valueOf(this.f167341i), Long.valueOf(jVar.f167341i)) && oy0.f.a(Long.valueOf(this.f167342m), Long.valueOf(jVar.f167342m)) && oy0.f.a(Long.valueOf(this.f167343n), Long.valueOf(jVar.f167343n)) && oy0.f.a(Integer.valueOf(this.f167344o), Integer.valueOf(jVar.f167344o)) && oy0.f.a(Integer.valueOf(this.f167345p), Integer.valueOf(jVar.f167345p)) && oy0.f.a(Integer.valueOf(this.f167346q), Integer.valueOf(jVar.f167346q)) && oy0.f.a(Integer.valueOf(this.f167347r), Integer.valueOf(jVar.f167347r)) && oy0.f.a(Integer.valueOf(this.f167348s), Integer.valueOf(jVar.f167348s)) && oy0.f.a(Long.valueOf(this.f167349t), Long.valueOf(jVar.f167349t)) && oy0.f.a(Long.valueOf(this.f167350u), Long.valueOf(jVar.f167350u)) && oy0.f.a(this.f167351v, jVar.f167351v) && oy0.f.a(this.f167352w, jVar.f167352w) && oy0.f.a(Long.valueOf(this.f167353x), Long.valueOf(jVar.f167353x)) && oy0.f.a(Long.valueOf(this.f167354y), Long.valueOf(jVar.f167354y)) && oy0.f.a(Long.valueOf(this.f167355z), Long.valueOf(jVar.f167355z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(jVar.A));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        k kVar;
        boolean[] zArr = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167336d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167337e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f167338f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167339g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f167340h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f167341i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f167342m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f167343n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f167344o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f167345p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f167346q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f167347r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f167348s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f167349t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f167350u);
            }
            k kVar2 = this.f167351v;
            if (kVar2 != null && zArr[16]) {
                aVar.e(16, kVar2.f167362d);
            }
            String str = this.f167352w;
            if (str != null && zArr[17]) {
                aVar.j(17, str);
            }
            if (zArr[18]) {
                aVar.h(18, this.f167353x);
            }
            if (zArr[19]) {
                aVar.h(19, this.f167354y);
            }
            if (zArr[20]) {
                aVar.h(20, this.f167355z);
            }
            if (zArr[21]) {
                aVar.h(21, this.A);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f167336d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167337e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f167338f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f167339g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f167340h);
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f167341i);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f167342m);
            }
            if (zArr[8]) {
                iH += gl5.a.h(8, this.f167343n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f167344o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f167345p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f167346q);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f167347r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f167348s);
            }
            if (zArr[14]) {
                iH += gl5.a.h(14, this.f167349t);
            }
            if (zArr[15]) {
                iH += gl5.a.h(15, this.f167350u);
            }
            k kVar3 = this.f167351v;
            if (kVar3 != null && zArr[16]) {
                iH += gl5.a.e(16, kVar3.f167362d);
            }
            String str2 = this.f167352w;
            if (str2 != null && zArr[17]) {
                iH += gl5.a.j(17, str2);
            }
            if (zArr[18]) {
                iH += gl5.a.h(18, this.f167353x);
            }
            if (zArr[19]) {
                iH += gl5.a.h(19, this.f167354y);
            }
            if (zArr[20]) {
                iH += gl5.a.h(20, this.f167355z);
            }
            return zArr[21] ? iH + gl5.a.h(21, this.A) : iH;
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
                this.f167336d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167337e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167338f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167339g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167340h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167341i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f167342m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f167343n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167344o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167345p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167346q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f167347r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f167348s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167349t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f167350u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                int iG = aVar3.g(iIntValue);
                if (iG != 0) {
                    switch (iG) {
                        case 10001:
                            kVar = k.VQMProfileInfoAudioDeviceTypeSpeaker;
                            break;
                        case 10002:
                            kVar = k.VQMProfileInfoAudioDeviceTypeEarpiece;
                            break;
                        case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                            kVar = k.VQMProfileInfoAudioDeviceTypeHeadset;
                            break;
                        case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                            kVar = k.VQMProfileInfoAudioDeviceTypeBluetooth;
                            break;
                        default:
                            kVar = null;
                            break;
                    }
                } else {
                    kVar = k.VQMProfileInfoAudioDeviceTypeNull;
                }
                this.f167351v = kVar;
                zArr[16] = true;
                return 0;
            case 17:
                this.f167352w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f167353x = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f167354y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f167355z = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j) super.parseFrom(bArr);
    }
}
