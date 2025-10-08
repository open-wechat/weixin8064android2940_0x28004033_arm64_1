package de4;

/* loaded from: classes13.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: o, reason: collision with root package name */
    public static final o f210721o = new o();

    /* renamed from: d, reason: collision with root package name */
    public long f210722d;

    /* renamed from: e, reason: collision with root package name */
    public String f210723e;

    /* renamed from: f, reason: collision with root package name */
    public String f210724f;

    /* renamed from: g, reason: collision with root package name */
    public String f210725g;

    /* renamed from: h, reason: collision with root package name */
    public q f210726h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f210727i;

    /* renamed from: m, reason: collision with root package name */
    public p f210728m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f210729n = new boolean[8];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(Long.valueOf(this.f210722d), Long.valueOf(oVar.f210722d)) && oy0.f.a(this.f210723e, oVar.f210723e) && oy0.f.a(this.f210724f, oVar.f210724f) && oy0.f.a(this.f210725g, oVar.f210725g) && oy0.f.a(this.f210726h, oVar.f210726h) && oy0.f.a(Boolean.valueOf(this.f210727i), Boolean.valueOf(oVar.f210727i)) && oy0.f.a(this.f210728m, oVar.f210728m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f210729n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f210722d);
            }
            String str = this.f210723e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f210724f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f210725g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            q qVar = this.f210726h;
            if (qVar != null && zArr[5]) {
                aVar.e(5, qVar.f210746d);
            }
            if (zArr[6]) {
                aVar.a(6, this.f210727i);
            }
            p pVar = this.f210728m;
            if (pVar != null && zArr[7]) {
                aVar.e(7, pVar.f210735d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f210722d) : 0;
            String str4 = this.f210723e;
            if (str4 != null && zArr[2]) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f210724f;
            if (str5 != null && zArr[3]) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f210725g;
            if (str6 != null && zArr[4]) {
                iH += gl5.a.j(4, str6);
            }
            q qVar2 = this.f210726h;
            if (qVar2 != null && zArr[5]) {
                iH += gl5.a.e(5, qVar2.f210746d);
            }
            if (zArr[6]) {
                iH += gl5.a.a(6, this.f210727i);
            }
            p pVar2 = this.f210728m;
            return (pVar2 == null || !zArr[7]) ? iH : iH + gl5.a.e(7, pVar2.f210735d);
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
        q qVar3 = null;
        p pVar3 = null;
        switch (iIntValue) {
            case 1:
                this.f210722d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f210723e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f210724f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f210725g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                switch (aVar3.g(iIntValue)) {
                    case 0:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_UNKOWN;
                        break;
                    case 1:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_JOINED;
                        break;
                    case 2:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_CALLEE;
                        break;
                    case 3:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_ACKED;
                        break;
                    case 4:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_EXIT;
                        break;
                    case 5:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_CANCEL;
                        break;
                    case 6:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_BUSY;
                        break;
                    case 7:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_REJECT;
                        break;
                    case 8:
                        qVar3 = q.VoIPMP_MEMBER_STATUS_NO_RESP;
                        break;
                }
                this.f210726h = qVar3;
                zArr[5] = true;
                return 0;
            case 6:
                this.f210727i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                int iG = aVar3.g(iIntValue);
                if (iG == 0) {
                    pVar3 = p.VoIPMP_MEMBER_SCREEN_STATUS_NONE;
                } else if (iG == 1) {
                    pVar3 = p.VoIPMP_MEMBER_SCREEN_STATUS_START;
                } else if (iG == 2) {
                    pVar3 = p.VoIPMP_MEMBER_SCREEN_STATUS_PAUSE;
                } else if (iG == 3) {
                    pVar3 = p.VoIPMP_MEMBER_SCREEN_STATUS_UNKOWN;
                }
                this.f210728m = pVar3;
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o) super.parseFrom(bArr);
    }
}
