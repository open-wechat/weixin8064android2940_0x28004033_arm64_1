package gf5;

/* loaded from: classes4.dex */
public class y1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246259d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246260e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246261f = new boolean[3];

    static {
        new y1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y1 parseFrom(byte[] bArr) {
        return (y1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) fVar;
        return oy0.f.a(this.f246259d, y1Var.f246259d) && oy0.f.a(this.f246260e, y1Var.f246260e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246261f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246259d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f246260e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f246259d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246260e;
            return (gVar2 == null || !zArr[2]) ? iJ : iJ + gl5.a.b(2, gVar2);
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
            this.f246259d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f246260e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
