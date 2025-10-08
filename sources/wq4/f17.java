package wq4;

/* loaded from: classes8.dex */
public class f17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398704d;

    /* renamed from: e, reason: collision with root package name */
    public int f398705e;

    /* renamed from: f, reason: collision with root package name */
    public int f398706f;

    /* renamed from: g, reason: collision with root package name */
    public String f398707g;

    /* renamed from: h, reason: collision with root package name */
    public String f398708h;

    /* renamed from: i, reason: collision with root package name */
    public String f398709i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f17)) {
            return false;
        }
        f17 f17Var = (f17) fVar;
        return oy0.f.a(this.f398704d, f17Var.f398704d) && oy0.f.a(Integer.valueOf(this.f398705e), Integer.valueOf(f17Var.f398705e)) && oy0.f.a(Integer.valueOf(this.f398706f), Integer.valueOf(f17Var.f398706f)) && oy0.f.a(this.f398707g, f17Var.f398707g) && oy0.f.a(this.f398708h, f17Var.f398708h) && oy0.f.a(this.f398709i, f17Var.f398709i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398704d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398705e);
            aVar.e(3, this.f398706f);
            String str2 = this.f398707g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398708h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f398709i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398704d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f398705e) + gl5.a.e(3, this.f398706f);
            String str6 = this.f398707g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            String str7 = this.f398708h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f398709i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        f17 f17Var = (f17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f17Var.f398704d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f17Var.f398705e = aVar3.g(iIntValue);
                return 0;
            case 3:
                f17Var.f398706f = aVar3.g(iIntValue);
                return 0;
            case 4:
                f17Var.f398707g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f17Var.f398708h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f17Var.f398709i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
