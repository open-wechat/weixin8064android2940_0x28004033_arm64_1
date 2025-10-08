package wq4;

/* loaded from: classes8.dex */
public class zw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416434d;

    /* renamed from: e, reason: collision with root package name */
    public String f416435e;

    /* renamed from: f, reason: collision with root package name */
    public String f416436f;

    /* renamed from: g, reason: collision with root package name */
    public String f416437g;

    /* renamed from: h, reason: collision with root package name */
    public int f416438h;

    /* renamed from: i, reason: collision with root package name */
    public int f416439i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zw3)) {
            return false;
        }
        zw3 zw3Var = (zw3) fVar;
        return oy0.f.a(this.f416434d, zw3Var.f416434d) && oy0.f.a(this.f416435e, zw3Var.f416435e) && oy0.f.a(this.f416436f, zw3Var.f416436f) && oy0.f.a(this.f416437g, zw3Var.f416437g) && oy0.f.a(Integer.valueOf(this.f416438h), Integer.valueOf(zw3Var.f416438h)) && oy0.f.a(Integer.valueOf(this.f416439i), Integer.valueOf(zw3Var.f416439i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416434d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416435e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416436f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f416437g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f416438h);
            aVar.e(6, this.f416439i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f416434d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f416435e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f416436f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f416437g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f416438h) + gl5.a.e(6, this.f416439i);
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
        zw3 zw3Var = (zw3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zw3Var.f416434d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zw3Var.f416435e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zw3Var.f416436f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zw3Var.f416437g = aVar3.k(iIntValue);
                return 0;
            case 5:
                zw3Var.f416438h = aVar3.g(iIntValue);
                return 0;
            case 6:
                zw3Var.f416439i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
