package wq4;

/* loaded from: classes8.dex */
public class af5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394743d;

    /* renamed from: e */
    public String f394744e;

    /* renamed from: f */
    public String f394745f;

    /* renamed from: g */
    public int f394746g;

    /* renamed from: h */
    public int f394747h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof af5)) {
            return false;
        }
        af5 af5Var = (af5) fVar;
        return oy0.f.a(this.f394743d, af5Var.f394743d) && oy0.f.a(this.f394744e, af5Var.f394744e) && oy0.f.a(this.f394745f, af5Var.f394745f) && oy0.f.a(Integer.valueOf(this.f394746g), Integer.valueOf(af5Var.f394746g)) && oy0.f.a(Integer.valueOf(this.f394747h), Integer.valueOf(af5Var.f394747h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394743d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394744e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394745f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f394746g);
            aVar.e(5, this.f394747h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394743d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f394744e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f394745f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f394746g) + gl5.a.e(5, this.f394747h);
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
        af5 af5Var = (af5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            af5Var.f394743d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            af5Var.f394744e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            af5Var.f394745f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            af5Var.f394746g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        af5Var.f394747h = aVar3.g(iIntValue);
        return 0;
    }
}
