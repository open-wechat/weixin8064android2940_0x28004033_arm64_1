package wq4;

/* loaded from: classes4.dex */
public class w5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413161d;

    /* renamed from: e, reason: collision with root package name */
    public int f413162e;

    /* renamed from: f, reason: collision with root package name */
    public int f413163f;

    static {
        new w5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w5 parseFrom(byte[] bArr) {
        return (w5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w5)) {
            return false;
        }
        w5 w5Var = (w5) fVar;
        return oy0.f.a(this.f413161d, w5Var.f413161d) && oy0.f.a(Integer.valueOf(this.f413162e), Integer.valueOf(w5Var.f413162e)) && oy0.f.a(Integer.valueOf(this.f413163f), Integer.valueOf(w5Var.f413163f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413161d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413162e);
            aVar.e(3, this.f413163f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413161d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f413162e) + gl5.a.e(3, this.f413163f);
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
            this.f413161d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f413162e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f413163f = aVar3.g(iIntValue);
        return 0;
    }
}
