package wq4;

/* loaded from: classes4.dex */
public class et6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f398508d;

    /* renamed from: e, reason: collision with root package name */
    public float f398509e;

    /* renamed from: f, reason: collision with root package name */
    public String f398510f;

    /* renamed from: g, reason: collision with root package name */
    public String f398511g;

    /* renamed from: h, reason: collision with root package name */
    public String f398512h;

    /* renamed from: i, reason: collision with root package name */
    public String f398513i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof et6)) {
            return false;
        }
        et6 et6Var = (et6) fVar;
        return oy0.f.a(Float.valueOf(this.f398508d), Float.valueOf(et6Var.f398508d)) && oy0.f.a(Float.valueOf(this.f398509e), Float.valueOf(et6Var.f398509e)) && oy0.f.a(this.f398510f, et6Var.f398510f) && oy0.f.a(this.f398511g, et6Var.f398511g) && oy0.f.a(this.f398512h, et6Var.f398512h) && oy0.f.a(this.f398513i, et6Var.f398513i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f398508d);
            aVar.d(2, this.f398509e);
            String str = this.f398510f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f398511g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398512h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f398513i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f398508d) + 0 + gl5.a.d(2, this.f398509e);
            String str5 = this.f398510f;
            if (str5 != null) {
                iD += gl5.a.j(3, str5);
            }
            String str6 = this.f398511g;
            if (str6 != null) {
                iD += gl5.a.j(4, str6);
            }
            String str7 = this.f398512h;
            if (str7 != null) {
                iD += gl5.a.j(5, str7);
            }
            String str8 = this.f398513i;
            return str8 != null ? iD + gl5.a.j(6, str8) : iD;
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
        et6 et6Var = (et6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                et6Var.f398508d = aVar3.f(iIntValue);
                return 0;
            case 2:
                et6Var.f398509e = aVar3.f(iIntValue);
                return 0;
            case 3:
                et6Var.f398510f = aVar3.k(iIntValue);
                return 0;
            case 4:
                et6Var.f398511g = aVar3.k(iIntValue);
                return 0;
            case 5:
                et6Var.f398512h = aVar3.k(iIntValue);
                return 0;
            case 6:
                et6Var.f398513i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
