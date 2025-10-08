package vv2;

/* loaded from: classes9.dex */
public class z5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386950d;

    /* renamed from: e */
    public String f386951e;

    /* renamed from: f */
    public String f386952f;

    /* renamed from: g */
    public String f386953g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z5)) {
            return false;
        }
        z5 z5Var = (z5) fVar;
        return oy0.f.a(this.f386950d, z5Var.f386950d) && oy0.f.a(this.f386951e, z5Var.f386951e) && oy0.f.a(this.f386952f, z5Var.f386952f) && oy0.f.a(this.f386953g, z5Var.f386953g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386950d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386951e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386952f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386953g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386950d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386951e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f386952f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f386953g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        z5 z5Var = (z5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z5Var.f386950d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z5Var.f386951e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z5Var.f386952f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        z5Var.f386953g = aVar3.k(iIntValue);
        return 0;
    }
}
