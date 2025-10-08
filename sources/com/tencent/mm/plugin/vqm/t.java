package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: r, reason: collision with root package name */
    public static final t f167466r = new t();

    /* renamed from: d, reason: collision with root package name */
    public v f167467d;

    /* renamed from: e, reason: collision with root package name */
    public x f167468e;

    /* renamed from: f, reason: collision with root package name */
    public x f167469f;

    /* renamed from: g, reason: collision with root package name */
    public x f167470g;

    /* renamed from: h, reason: collision with root package name */
    public x f167471h;

    /* renamed from: i, reason: collision with root package name */
    public x f167472i;

    /* renamed from: m, reason: collision with root package name */
    public u f167473m;

    /* renamed from: n, reason: collision with root package name */
    public int f167474n;

    /* renamed from: o, reason: collision with root package name */
    public int f167475o;

    /* renamed from: p, reason: collision with root package name */
    public w f167476p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f167477q = new boolean[11];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(this.f167467d, tVar.f167467d) && oy0.f.a(this.f167468e, tVar.f167468e) && oy0.f.a(this.f167469f, tVar.f167469f) && oy0.f.a(this.f167470g, tVar.f167470g) && oy0.f.a(this.f167471h, tVar.f167471h) && oy0.f.a(this.f167472i, tVar.f167472i) && oy0.f.a(this.f167473m, tVar.f167473m) && oy0.f.a(Integer.valueOf(this.f167474n), Integer.valueOf(tVar.f167474n)) && oy0.f.a(Integer.valueOf(this.f167475o), Integer.valueOf(tVar.f167475o)) && oy0.f.a(this.f167476p, tVar.f167476p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f167477q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v vVar = this.f167467d;
            if (vVar != null && zArr[1]) {
                aVar.e(1, vVar.f167491d);
            }
            x xVar = this.f167468e;
            if (xVar != null && zArr[2]) {
                aVar.e(2, xVar.f167503d);
            }
            x xVar2 = this.f167469f;
            if (xVar2 != null && zArr[3]) {
                aVar.e(3, xVar2.f167503d);
            }
            x xVar3 = this.f167470g;
            if (xVar3 != null && zArr[4]) {
                aVar.e(4, xVar3.f167503d);
            }
            x xVar4 = this.f167471h;
            if (xVar4 != null && zArr[5]) {
                aVar.e(5, xVar4.f167503d);
            }
            x xVar5 = this.f167472i;
            if (xVar5 != null && zArr[6]) {
                aVar.e(6, xVar5.f167503d);
            }
            u uVar = this.f167473m;
            if (uVar != null && zArr[7]) {
                aVar.e(7, uVar.f167483d);
            }
            if (zArr[8]) {
                aVar.e(8, this.f167474n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f167475o);
            }
            w wVar = this.f167476p;
            if (wVar != null && zArr[10]) {
                aVar.e(10, wVar.f167497d);
            }
            return 0;
        }
        if (i16 == 1) {
            v vVar2 = this.f167467d;
            if (vVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, vVar2.f167491d);
            }
            x xVar6 = this.f167468e;
            if (xVar6 != null && zArr[2]) {
                iE += gl5.a.e(2, xVar6.f167503d);
            }
            x xVar7 = this.f167469f;
            if (xVar7 != null && zArr[3]) {
                iE += gl5.a.e(3, xVar7.f167503d);
            }
            x xVar8 = this.f167470g;
            if (xVar8 != null && zArr[4]) {
                iE += gl5.a.e(4, xVar8.f167503d);
            }
            x xVar9 = this.f167471h;
            if (xVar9 != null && zArr[5]) {
                iE += gl5.a.e(5, xVar9.f167503d);
            }
            x xVar10 = this.f167472i;
            if (xVar10 != null && zArr[6]) {
                iE += gl5.a.e(6, xVar10.f167503d);
            }
            u uVar2 = this.f167473m;
            if (uVar2 != null && zArr[7]) {
                iE += gl5.a.e(7, uVar2.f167483d);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f167474n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f167475o);
            }
            w wVar2 = this.f167476p;
            return (wVar2 == null || !zArr[10]) ? iE : iE + gl5.a.e(10, wVar2.f167497d);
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
        v vVar3 = null;
        w wVar3 = null;
        u uVar3 = null;
        switch (iIntValue) {
            case 1:
                int iG = aVar3.g(iIntValue);
                if (iG != 0) {
                    switch (iG) {
                        case 10000:
                            vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusNotDetermined;
                            break;
                        case 10001:
                            vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusDenied;
                            break;
                        case 10002:
                            vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusAuthorized;
                            break;
                        case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                            vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusProvisional;
                            break;
                        case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                            vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusEphemeral;
                            break;
                    }
                } else {
                    vVar3 = v.VQMProfileInfoNotificationAuthorizationStatusNull;
                }
                this.f167467d = vVar3;
                zArr[1] = true;
                return 0;
            case 2:
                this.f167468e = x.a(aVar3.g(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                this.f167469f = x.a(aVar3.g(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f167470g = x.a(aVar3.g(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                this.f167471h = x.a(aVar3.g(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f167472i = x.a(aVar3.g(iIntValue));
                zArr[6] = true;
                return 0;
            case 7:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 != 0) {
                    switch (iG2) {
                        case 10000:
                            uVar3 = u.VQMProfileInfoNotificationAlertStyleNone;
                            break;
                        case 10001:
                            uVar3 = u.VQMProfileInfoNotificationAlertStyleBanner;
                            break;
                        case 10002:
                            uVar3 = u.VQMProfileInfoNotificationAlertStyleAlert;
                            break;
                    }
                } else {
                    uVar3 = u.VQMProfileInfoNotificationAlertStyleNull;
                }
                this.f167473m = uVar3;
                zArr[7] = true;
                return 0;
            case 8:
                this.f167474n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167475o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                int iG3 = aVar3.g(iIntValue);
                if (iG3 != 0) {
                    switch (iG3) {
                        case 10000:
                            wVar3 = w.VQMProfileInfoNotificationPushTypeNone;
                            break;
                        case 10001:
                            wVar3 = w.VQMProfileInfoNotificationPushTypePushKit;
                            break;
                        case 10002:
                            wVar3 = w.VQMProfileInfoNotificationPushTypeAPNS;
                            break;
                    }
                } else {
                    wVar3 = w.VQMProfileInfoNotificationPushTypeNull;
                }
                this.f167476p = wVar3;
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t) super.parseFrom(bArr);
    }
}
