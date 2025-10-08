package wq4;

/* loaded from: classes10.dex */
public class xn3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414492d;

    /* renamed from: e, reason: collision with root package name */
    public String f414493e;

    /* renamed from: f, reason: collision with root package name */
    public String f414494f;

    /* renamed from: g, reason: collision with root package name */
    public String f414495g;

    /* renamed from: h, reason: collision with root package name */
    public String f414496h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xn3)) {
            return false;
        }
        xn3 xn3Var = (xn3) fVar;
        return oy0.f.a(Integer.valueOf(this.f414492d), Integer.valueOf(xn3Var.f414492d)) && oy0.f.a(this.f414493e, xn3Var.f414493e) && oy0.f.a(this.f414494f, xn3Var.f414494f) && oy0.f.a(this.f414495g, xn3Var.f414495g) && oy0.f.a(this.f414496h, xn3Var.f414496h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414492d);
            String str = this.f414493e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414494f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414495g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414496h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414492d) + 0;
            String str5 = this.f414493e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f414494f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f414495g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f414496h;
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
        xn3 xn3Var = (xn3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xn3Var.f414492d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xn3Var.f414493e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xn3Var.f414494f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            xn3Var.f414495g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        xn3Var.f414496h = aVar3.k(iIntValue);
        return 0;
    }
}
