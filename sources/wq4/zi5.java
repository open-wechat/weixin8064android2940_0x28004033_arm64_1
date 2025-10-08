package wq4;

/* loaded from: classes7.dex */
public class zi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f416040d;

    /* renamed from: e */
    public String f416041e;

    /* renamed from: f */
    public int f416042f;

    /* renamed from: g */
    public int f416043g;

    /* renamed from: h */
    public int f416044h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi5)) {
            return false;
        }
        zi5 zi5Var = (zi5) fVar;
        return oy0.f.a(this.f416040d, zi5Var.f416040d) && oy0.f.a(this.f416041e, zi5Var.f416041e) && oy0.f.a(Integer.valueOf(this.f416042f), Integer.valueOf(zi5Var.f416042f)) && oy0.f.a(Integer.valueOf(this.f416043g), Integer.valueOf(zi5Var.f416043g)) && oy0.f.a(Integer.valueOf(this.f416044h), Integer.valueOf(zi5Var.f416044h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416040d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416041e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f416042f);
            aVar.e(4, this.f416043g);
            aVar.e(5, this.f416044h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f416040d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f416041e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f416042f) + gl5.a.e(4, this.f416043g) + gl5.a.e(5, this.f416044h);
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
        zi5 zi5Var = (zi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zi5Var.f416040d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zi5Var.f416041e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zi5Var.f416042f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zi5Var.f416043g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        zi5Var.f416044h = aVar3.g(iIntValue);
        return 0;
    }
}
