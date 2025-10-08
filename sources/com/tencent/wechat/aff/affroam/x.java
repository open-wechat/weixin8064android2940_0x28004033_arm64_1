package com.tencent.wechat.aff.affroam;

/* loaded from: classes11.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final x f202628i = new x();

    /* renamed from: d, reason: collision with root package name */
    public y f202629d = y.kAffRoamDiskTypeUnknown;

    /* renamed from: e, reason: collision with root package name */
    public long f202630e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202631f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202632g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f202633h = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(this.f202629d, xVar.f202629d) && oy0.f.a(Long.valueOf(this.f202630e), Long.valueOf(xVar.f202630e)) && oy0.f.a(Long.valueOf(this.f202631f), Long.valueOf(xVar.f202631f)) && oy0.f.a(Long.valueOf(this.f202632g), Long.valueOf(xVar.f202632g)) && oy0.f.a(Boolean.valueOf(this.f202633h), Boolean.valueOf(xVar.f202633h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            y yVar = this.f202629d;
            if (yVar != null) {
                aVar.e(1, yVar.f202641d);
            }
            aVar.h(2, this.f202630e);
            aVar.h(3, this.f202631f);
            aVar.h(4, this.f202632g);
            aVar.a(5, this.f202633h);
            return 0;
        }
        if (i16 == 1) {
            y yVar2 = this.f202629d;
            return (yVar2 != null ? 0 + gl5.a.e(1, yVar2.f202641d) : 0) + gl5.a.h(2, this.f202630e) + gl5.a.h(3, this.f202631f) + gl5.a.h(4, this.f202632g) + gl5.a.a(5, this.f202633h);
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
        if (iIntValue == 1) {
            int iG = aVar3.g(iIntValue);
            this.f202629d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? iG != 5 ? null : y.kAffRoamDiskTypePortableDisk : y.kAffRoamDiskTypeMacOS : y.kAffRoamDiskTypeWindows : y.kAffRoamDiskTypeICloud : y.kAffRoamDiskTypeNas : y.kAffRoamDiskTypeUnknown;
            return 0;
        }
        if (iIntValue == 2) {
            this.f202630e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202631f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f202632g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f202633h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (x) super.parseFrom(bArr);
    }
}
