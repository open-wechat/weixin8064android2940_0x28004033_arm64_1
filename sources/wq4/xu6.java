package wq4;

/* loaded from: classes4.dex */
public class xu6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414653d;

    /* renamed from: e, reason: collision with root package name */
    public String f414654e;

    /* renamed from: f, reason: collision with root package name */
    public float f414655f;

    /* renamed from: g, reason: collision with root package name */
    public String f414656g;

    /* renamed from: h, reason: collision with root package name */
    public String f414657h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xu6)) {
            return false;
        }
        xu6 xu6Var = (xu6) fVar;
        return oy0.f.a(this.f414653d, xu6Var.f414653d) && oy0.f.a(this.f414654e, xu6Var.f414654e) && oy0.f.a(Float.valueOf(this.f414655f), Float.valueOf(xu6Var.f414655f)) && oy0.f.a(this.f414656g, xu6Var.f414656g) && oy0.f.a(this.f414657h, xu6Var.f414657h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414653d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414654e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.d(3, this.f414655f);
            String str3 = this.f414656g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414657h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414653d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f414654e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iD = iJ + gl5.a.d(3, this.f414655f);
            String str7 = this.f414656g;
            if (str7 != null) {
                iD += gl5.a.j(4, str7);
            }
            String str8 = this.f414657h;
            return str8 != null ? iD + gl5.a.j(5, str8) : iD;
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
        xu6 xu6Var = (xu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xu6Var.f414653d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xu6Var.f414654e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xu6Var.f414655f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            xu6Var.f414656g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        xu6Var.f414657h = aVar3.k(iIntValue);
        return 0;
    }
}
