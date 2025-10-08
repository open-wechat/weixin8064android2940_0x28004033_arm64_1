package wq4;

/* loaded from: classes2.dex */
public class co5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396613d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f396614e;

    /* renamed from: f, reason: collision with root package name */
    public String f396615f;

    /* renamed from: g, reason: collision with root package name */
    public String f396616g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof co5)) {
            return false;
        }
        co5 co5Var = (co5) fVar;
        return oy0.f.a(this.f396613d, co5Var.f396613d) && oy0.f.a(Boolean.valueOf(this.f396614e), Boolean.valueOf(co5Var.f396614e)) && oy0.f.a(this.f396615f, co5Var.f396615f) && oy0.f.a(this.f396616g, co5Var.f396616g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396613d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f396614e);
            String str2 = this.f396615f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396616g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396613d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.a(2, this.f396614e);
            String str5 = this.f396615f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f396616g;
            return str6 != null ? iJ + gl5.a.j(4, str6) : iJ;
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
        co5 co5Var = (co5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            co5Var.f396613d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            co5Var.f396614e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            co5Var.f396615f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        co5Var.f396616g = aVar3.k(iIntValue);
        return 0;
    }
}
