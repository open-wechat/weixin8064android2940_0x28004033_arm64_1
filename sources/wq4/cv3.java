package wq4;

/* loaded from: classes7.dex */
public class cv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396826d;

    /* renamed from: e */
    public String f396827e;

    static {
        new cv3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public cv3 parseFrom(byte[] bArr) {
        return (cv3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cv3)) {
            return false;
        }
        cv3 cv3Var = (cv3) fVar;
        return oy0.f.a(this.f396826d, cv3Var.f396826d) && oy0.f.a(this.f396827e, cv3Var.f396827e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cv3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396826d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396827e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396826d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f396827e;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
            this.f396826d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f396827e = aVar3.k(iIntValue);
        return 0;
    }
}
