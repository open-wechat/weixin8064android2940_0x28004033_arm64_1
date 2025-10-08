package wq4;

/* loaded from: classes3.dex */
public class pp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407550d;

    /* renamed from: e, reason: collision with root package name */
    public String f407551e;

    /* renamed from: f, reason: collision with root package name */
    public String f407552f;

    /* renamed from: g, reason: collision with root package name */
    public String f407553g;

    /* renamed from: h, reason: collision with root package name */
    public String f407554h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pp3)) {
            return false;
        }
        pp3 pp3Var = (pp3) fVar;
        return oy0.f.a(this.f407550d, pp3Var.f407550d) && oy0.f.a(this.f407551e, pp3Var.f407551e) && oy0.f.a(this.f407552f, pp3Var.f407552f) && oy0.f.a(this.f407553g, pp3Var.f407553g) && oy0.f.a(this.f407554h, pp3Var.f407554h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407550d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407551e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407552f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407553g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407554h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f407550d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f407551e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f407552f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f407553g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f407554h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        pp3 pp3Var = (pp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pp3Var.f407550d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pp3Var.f407551e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pp3Var.f407552f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pp3Var.f407553g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        pp3Var.f407554h = aVar3.k(iIntValue);
        return 0;
    }
}
