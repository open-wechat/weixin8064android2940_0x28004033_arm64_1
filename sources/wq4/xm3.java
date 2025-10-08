package wq4;

/* loaded from: classes10.dex */
public class xm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414470d;

    /* renamed from: e */
    public String f414471e;

    /* renamed from: f */
    public String f414472f;

    /* renamed from: g */
    public String f414473g;

    /* renamed from: h */
    public long f414474h;

    /* renamed from: i */
    public int f414475i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xm3)) {
            return false;
        }
        xm3 xm3Var = (xm3) fVar;
        return oy0.f.a(this.f414470d, xm3Var.f414470d) && oy0.f.a(this.f414471e, xm3Var.f414471e) && oy0.f.a(this.f414472f, xm3Var.f414472f) && oy0.f.a(this.f414473g, xm3Var.f414473g) && oy0.f.a(Long.valueOf(this.f414474h), Long.valueOf(xm3Var.f414474h)) && oy0.f.a(Integer.valueOf(this.f414475i), Integer.valueOf(xm3Var.f414475i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414470d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414471e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414472f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414473g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(6, this.f414474h);
            aVar.e(5, this.f414475i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414470d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f414471e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f414472f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f414473g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.h(6, this.f414474h) + gl5.a.e(5, this.f414475i);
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
        xm3 xm3Var = (xm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xm3Var.f414470d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xm3Var.f414471e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xm3Var.f414472f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xm3Var.f414473g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xm3Var.f414475i = aVar3.g(iIntValue);
                return 0;
            case 6:
                xm3Var.f414474h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
