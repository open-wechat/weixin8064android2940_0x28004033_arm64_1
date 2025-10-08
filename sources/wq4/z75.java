package wq4;

/* loaded from: classes8.dex */
public class z75 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415799d;

    /* renamed from: e, reason: collision with root package name */
    public String f415800e;

    /* renamed from: f, reason: collision with root package name */
    public String f415801f;

    /* renamed from: g, reason: collision with root package name */
    public int f415802g;

    /* renamed from: h, reason: collision with root package name */
    public int f415803h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z75)) {
            return false;
        }
        z75 z75Var = (z75) fVar;
        return oy0.f.a(this.f415799d, z75Var.f415799d) && oy0.f.a(this.f415800e, z75Var.f415800e) && oy0.f.a(this.f415801f, z75Var.f415801f) && oy0.f.a(Integer.valueOf(this.f415802g), Integer.valueOf(z75Var.f415802g)) && oy0.f.a(Integer.valueOf(this.f415803h), Integer.valueOf(z75Var.f415803h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415799d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415800e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415801f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f415802g);
            aVar.e(5, this.f415803h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415799d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415800e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f415801f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f415802g) + gl5.a.e(5, this.f415803h);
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
        z75 z75Var = (z75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z75Var.f415799d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z75Var.f415800e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z75Var.f415801f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            z75Var.f415802g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        z75Var.f415803h = aVar3.g(iIntValue);
        return 0;
    }
}
