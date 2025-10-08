package vv2;

/* loaded from: classes2.dex */
public class s4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386766d;

    /* renamed from: e, reason: collision with root package name */
    public int f386767e;

    /* renamed from: f, reason: collision with root package name */
    public long f386768f;

    /* renamed from: g, reason: collision with root package name */
    public String f386769g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386770h;

    /* renamed from: i, reason: collision with root package name */
    public int f386771i;

    /* renamed from: m, reason: collision with root package name */
    public String f386772m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) fVar;
        return oy0.f.a(this.f386766d, s4Var.f386766d) && oy0.f.a(Integer.valueOf(this.f386767e), Integer.valueOf(s4Var.f386767e)) && oy0.f.a(Long.valueOf(this.f386768f), Long.valueOf(s4Var.f386768f)) && oy0.f.a(this.f386769g, s4Var.f386769g) && oy0.f.a(Boolean.valueOf(this.f386770h), Boolean.valueOf(s4Var.f386770h)) && oy0.f.a(Integer.valueOf(this.f386771i), Integer.valueOf(s4Var.f386771i)) && oy0.f.a(this.f386772m, s4Var.f386772m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386766d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f386767e);
            aVar.h(3, this.f386768f);
            String str2 = this.f386769g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f386770h);
            aVar.e(6, this.f386771i);
            String str3 = this.f386772m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386766d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f386767e) + gl5.a.h(3, this.f386768f);
            String str5 = this.f386769g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            int iA = iJ + gl5.a.a(5, this.f386770h) + gl5.a.e(6, this.f386771i);
            String str6 = this.f386772m;
            return str6 != null ? iA + gl5.a.j(7, str6) : iA;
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
        s4 s4Var = (s4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s4Var.f386766d = aVar3.k(iIntValue);
                return 0;
            case 2:
                s4Var.f386767e = aVar3.g(iIntValue);
                return 0;
            case 3:
                s4Var.f386768f = aVar3.i(iIntValue);
                return 0;
            case 4:
                s4Var.f386769g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s4Var.f386770h = aVar3.c(iIntValue);
                return 0;
            case 6:
                s4Var.f386771i = aVar3.g(iIntValue);
                return 0;
            case 7:
                s4Var.f386772m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
