package wq4;

/* loaded from: classes8.dex */
public class g5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399623d;

    /* renamed from: e, reason: collision with root package name */
    public int f399624e;

    /* renamed from: f, reason: collision with root package name */
    public int f399625f;

    static {
        new g5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g5 parseFrom(byte[] bArr) {
        return (g5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) fVar;
        return oy0.f.a(this.f399623d, g5Var.f399623d) && oy0.f.a(Integer.valueOf(this.f399624e), Integer.valueOf(g5Var.f399624e)) && oy0.f.a(Integer.valueOf(this.f399625f), Integer.valueOf(g5Var.f399625f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399623d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399624e);
            aVar.e(3, this.f399625f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399623d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f399624e) + gl5.a.e(3, this.f399625f);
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
            this.f399623d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f399624e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f399625f = aVar3.g(iIntValue);
        return 0;
    }
}
