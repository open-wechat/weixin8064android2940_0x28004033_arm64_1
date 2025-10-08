package com.tencent.wechat.iam.biz;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203006d;

    /* renamed from: e, reason: collision with root package name */
    public int f203007e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203008f;

    /* renamed from: g, reason: collision with root package name */
    public int f203009g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203010h;

    /* renamed from: i, reason: collision with root package name */
    public int f203011i;

    static {
        new f();
    }

    public f() {
        com.tencent.mm.protobuf.g gVar = com.tencent.mm.protobuf.g.f181695b;
        this.f203006d = gVar;
        this.f203007e = 0;
        this.f203008f = gVar;
        this.f203009g = 0;
        this.f203010h = gVar;
        this.f203011i = 0;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f parseFrom(byte[] bArr) {
        return (f) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f203006d, fVar2.f203006d) && oy0.f.a(Integer.valueOf(this.f203007e), Integer.valueOf(fVar2.f203007e)) && oy0.f.a(this.f203008f, fVar2.f203008f) && oy0.f.a(Integer.valueOf(this.f203009g), Integer.valueOf(fVar2.f203009g)) && oy0.f.a(this.f203010h, fVar2.f203010h) && oy0.f.a(Integer.valueOf(this.f203011i), Integer.valueOf(fVar2.f203011i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f203006d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f203007e);
            com.tencent.mm.protobuf.g gVar2 = this.f203008f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            aVar.e(4, this.f203009g);
            com.tencent.mm.protobuf.g gVar3 = this.f203010h;
            if (gVar3 != null) {
                aVar.b(5, gVar3);
            }
            aVar.e(6, this.f203011i);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar4 = this.f203006d;
            int iB = (gVar4 != null ? 0 + gl5.a.b(1, gVar4) : 0) + gl5.a.e(2, this.f203007e);
            com.tencent.mm.protobuf.g gVar5 = this.f203008f;
            if (gVar5 != null) {
                iB += gl5.a.b(3, gVar5);
            }
            int iE = iB + gl5.a.e(4, this.f203009g);
            com.tencent.mm.protobuf.g gVar6 = this.f203010h;
            if (gVar6 != null) {
                iE += gl5.a.b(5, gVar6);
            }
            return iE + gl5.a.e(6, this.f203011i);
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
                this.f203006d = aVar3.d(iIntValue);
                return 0;
            case 2:
                this.f203007e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203008f = aVar3.d(iIntValue);
                return 0;
            case 4:
                this.f203009g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203010h = aVar3.d(iIntValue);
                return 0;
            case 6:
                this.f203011i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
