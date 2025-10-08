package wq4;

/* loaded from: classes8.dex */
public class i5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401335d;

    /* renamed from: e, reason: collision with root package name */
    public int f401336e;

    /* renamed from: f, reason: collision with root package name */
    public int f401337f;

    /* renamed from: g, reason: collision with root package name */
    public String f401338g;

    static {
        new i5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i5 parseFrom(byte[] bArr) {
        return (i5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i5)) {
            return false;
        }
        i5 i5Var = (i5) fVar;
        return oy0.f.a(this.f401335d, i5Var.f401335d) && oy0.f.a(Integer.valueOf(this.f401336e), Integer.valueOf(i5Var.f401336e)) && oy0.f.a(Integer.valueOf(this.f401337f), Integer.valueOf(i5Var.f401337f)) && oy0.f.a(this.f401338g, i5Var.f401338g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401335d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401336e);
            aVar.e(3, this.f401337f);
            String str2 = this.f401338g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401335d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f401336e) + gl5.a.e(3, this.f401337f);
            String str4 = this.f401338g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
            this.f401335d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f401336e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f401337f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f401338g = aVar3.k(iIntValue);
        return 0;
    }
}
