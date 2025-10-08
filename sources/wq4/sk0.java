package wq4;

/* loaded from: classes4.dex */
public class sk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409943d;

    /* renamed from: e */
    public String f409944e;

    /* renamed from: f */
    public String f409945f;

    /* renamed from: g */
    public String f409946g;

    /* renamed from: h */
    public int f409947h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sk0)) {
            return false;
        }
        sk0 sk0Var = (sk0) fVar;
        return oy0.f.a(this.f409943d, sk0Var.f409943d) && oy0.f.a(this.f409944e, sk0Var.f409944e) && oy0.f.a(this.f409945f, sk0Var.f409945f) && oy0.f.a(this.f409946g, sk0Var.f409946g) && oy0.f.a(Integer.valueOf(this.f409947h), Integer.valueOf(sk0Var.f409947h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409943d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409944e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409945f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409946g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f409947h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f409943d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f409944e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f409945f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f409946g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f409947h);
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
        sk0 sk0Var = (sk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sk0Var.f409943d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sk0Var.f409944e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            sk0Var.f409945f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            sk0Var.f409946g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        sk0Var.f409947h = aVar3.g(iIntValue);
        return 0;
    }
}
