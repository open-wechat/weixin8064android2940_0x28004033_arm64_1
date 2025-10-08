package wq4;

/* loaded from: classes8.dex */
public class kd5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403059d;

    /* renamed from: e, reason: collision with root package name */
    public int f403060e;

    /* renamed from: f, reason: collision with root package name */
    public String f403061f;

    /* renamed from: g, reason: collision with root package name */
    public String f403062g;

    /* renamed from: h, reason: collision with root package name */
    public int f403063h;

    /* renamed from: i, reason: collision with root package name */
    public int f403064i;

    /* renamed from: m, reason: collision with root package name */
    public String f403065m;

    /* renamed from: n, reason: collision with root package name */
    public String f403066n;

    /* renamed from: o, reason: collision with root package name */
    public String f403067o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kd5)) {
            return false;
        }
        kd5 kd5Var = (kd5) fVar;
        return oy0.f.a(this.f403059d, kd5Var.f403059d) && oy0.f.a(Integer.valueOf(this.f403060e), Integer.valueOf(kd5Var.f403060e)) && oy0.f.a(this.f403061f, kd5Var.f403061f) && oy0.f.a(this.f403062g, kd5Var.f403062g) && oy0.f.a(Integer.valueOf(this.f403063h), Integer.valueOf(kd5Var.f403063h)) && oy0.f.a(Integer.valueOf(this.f403064i), Integer.valueOf(kd5Var.f403064i)) && oy0.f.a(this.f403065m, kd5Var.f403065m) && oy0.f.a(this.f403066n, kd5Var.f403066n) && oy0.f.a(this.f403067o, kd5Var.f403067o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403059d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403060e);
            String str2 = this.f403061f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403062g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f403063h);
            aVar.e(6, this.f403064i);
            String str4 = this.f403065m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f403066n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f403067o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f403059d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f403060e);
            String str8 = this.f403061f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f403062g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f403063h) + gl5.a.e(6, this.f403064i);
            String str10 = this.f403065m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f403066n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f403067o;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        kd5 kd5Var = (kd5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kd5Var.f403059d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kd5Var.f403060e = aVar3.g(iIntValue);
                return 0;
            case 3:
                kd5Var.f403061f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kd5Var.f403062g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kd5Var.f403063h = aVar3.g(iIntValue);
                return 0;
            case 6:
                kd5Var.f403064i = aVar3.g(iIntValue);
                return 0;
            case 7:
                kd5Var.f403065m = aVar3.k(iIntValue);
                return 0;
            case 8:
                kd5Var.f403066n = aVar3.k(iIntValue);
                return 0;
            case 9:
                kd5Var.f403067o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
