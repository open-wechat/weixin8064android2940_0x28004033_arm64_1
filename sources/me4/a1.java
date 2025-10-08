package me4;

/* loaded from: classes12.dex */
public class a1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f304471d;

    /* renamed from: e, reason: collision with root package name */
    public String f304472e;

    /* renamed from: f, reason: collision with root package name */
    public String f304473f;

    /* renamed from: g, reason: collision with root package name */
    public String f304474g;

    /* renamed from: h, reason: collision with root package name */
    public String f304475h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) fVar;
        return oy0.f.a(Integer.valueOf(this.f304471d), Integer.valueOf(a1Var.f304471d)) && oy0.f.a(this.f304472e, a1Var.f304472e) && oy0.f.a(this.f304473f, a1Var.f304473f) && oy0.f.a(this.f304474g, a1Var.f304474g) && oy0.f.a(this.f304475h, a1Var.f304475h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f304471d);
            String str = this.f304472e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f304473f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f304474g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f304475h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f304471d) + 0;
            String str5 = this.f304472e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f304473f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f304474g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f304475h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
        a1 a1Var = (a1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a1Var.f304471d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a1Var.f304472e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a1Var.f304473f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a1Var.f304474g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a1Var.f304475h = aVar3.k(iIntValue);
        return 0;
    }
}
