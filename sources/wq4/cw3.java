package wq4;

/* loaded from: classes10.dex */
public class cw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396834d;

    /* renamed from: e, reason: collision with root package name */
    public String f396835e;

    /* renamed from: f, reason: collision with root package name */
    public String f396836f;

    static {
        new cw3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cw3 parseFrom(byte[] bArr) {
        return (cw3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cw3)) {
            return false;
        }
        cw3 cw3Var = (cw3) fVar;
        return oy0.f.a(this.f396834d, cw3Var.f396834d) && oy0.f.a(this.f396835e, cw3Var.f396835e) && oy0.f.a(this.f396836f, cw3Var.f396836f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cw3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396834d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396835e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396836f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396834d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396835e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f396836f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
            this.f396834d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f396835e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f396836f = aVar3.k(iIntValue);
        return 0;
    }
}
