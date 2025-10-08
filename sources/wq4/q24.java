package wq4;

/* loaded from: classes4.dex */
public class q24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407961d;

    /* renamed from: e, reason: collision with root package name */
    public String f407962e;

    /* renamed from: f, reason: collision with root package name */
    public String f407963f;

    /* renamed from: g, reason: collision with root package name */
    public int f407964g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f407965h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q24)) {
            return false;
        }
        q24 q24Var = (q24) fVar;
        return oy0.f.a(this.f407961d, q24Var.f407961d) && oy0.f.a(this.f407962e, q24Var.f407962e) && oy0.f.a(this.f407963f, q24Var.f407963f) && oy0.f.a(Integer.valueOf(this.f407964g), Integer.valueOf(q24Var.f407964g)) && oy0.f.a(Boolean.valueOf(this.f407965h), Boolean.valueOf(q24Var.f407965h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407961d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407962e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407963f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f407964g);
            aVar.a(5, this.f407965h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f407961d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f407962e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f407963f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f407964g) + gl5.a.a(5, this.f407965h);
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
        q24 q24Var = (q24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q24Var.f407961d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            q24Var.f407962e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            q24Var.f407963f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            q24Var.f407964g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        q24Var.f407965h = aVar3.c(iIntValue);
        return 0;
    }
}
