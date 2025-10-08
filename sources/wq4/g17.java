package wq4;

/* loaded from: classes8.dex */
public class g17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399565d;

    /* renamed from: e, reason: collision with root package name */
    public int f399566e;

    /* renamed from: f, reason: collision with root package name */
    public int f399567f;

    /* renamed from: g, reason: collision with root package name */
    public String f399568g;

    /* renamed from: h, reason: collision with root package name */
    public String f399569h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g17)) {
            return false;
        }
        g17 g17Var = (g17) fVar;
        return oy0.f.a(this.f399565d, g17Var.f399565d) && oy0.f.a(Integer.valueOf(this.f399566e), Integer.valueOf(g17Var.f399566e)) && oy0.f.a(Integer.valueOf(this.f399567f), Integer.valueOf(g17Var.f399567f)) && oy0.f.a(this.f399568g, g17Var.f399568g) && oy0.f.a(this.f399569h, g17Var.f399569h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399565d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399566e);
            aVar.e(3, this.f399567f);
            String str2 = this.f399568g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399569h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f399565d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f399566e) + gl5.a.e(3, this.f399567f);
            String str5 = this.f399568g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f399569h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        g17 g17Var = (g17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g17Var.f399565d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g17Var.f399566e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            g17Var.f399567f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            g17Var.f399568g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        g17Var.f399569h = aVar3.k(iIntValue);
        return 0;
    }
}
