package gf5;

/* loaded from: classes9.dex */
public class vu extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245610d;

    /* renamed from: e */
    public final boolean[] f245611e = new boolean[2];

    static {
        new vu();
    }

    public String b() {
        return this.f245611e[1] ? this.f245610d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof vu) && oy0.f.a(this.f245610d, ((vu) fVar).f245610d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245611e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245610d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245610d;
            if (str2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.j(1, str2);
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
        if (iIntValue != 1) {
            return -1;
        }
        this.f245610d = aVar3.k(iIntValue);
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (vu) super.parseFrom(bArr);
    }
}
