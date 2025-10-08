package wq4;

/* loaded from: classes7.dex */
public class de4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397305d;

    /* renamed from: e, reason: collision with root package name */
    public int f397306e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397307f;

    /* renamed from: g, reason: collision with root package name */
    public String f397308g;

    /* renamed from: h, reason: collision with root package name */
    public String f397309h;

    /* renamed from: i, reason: collision with root package name */
    public String f397310i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof de4)) {
            return false;
        }
        de4 de4Var = (de4) fVar;
        return oy0.f.a(Integer.valueOf(this.f397305d), Integer.valueOf(de4Var.f397305d)) && oy0.f.a(Integer.valueOf(this.f397306e), Integer.valueOf(de4Var.f397306e)) && oy0.f.a(this.f397307f, de4Var.f397307f) && oy0.f.a(this.f397308g, de4Var.f397308g) && oy0.f.a(this.f397309h, de4Var.f397309h) && oy0.f.a(this.f397310i, de4Var.f397310i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397305d);
            aVar.e(2, this.f397306e);
            com.tencent.mm.protobuf.g gVar = this.f397307f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str = this.f397308g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f397309h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f397310i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397305d) + 0 + gl5.a.e(2, this.f397306e);
            com.tencent.mm.protobuf.g gVar2 = this.f397307f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            String str4 = this.f397308g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            String str5 = this.f397309h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f397310i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        de4 de4Var = (de4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                de4Var.f397305d = aVar3.g(iIntValue);
                return 0;
            case 2:
                de4Var.f397306e = aVar3.g(iIntValue);
                return 0;
            case 3:
                de4Var.f397307f = aVar3.d(iIntValue);
                return 0;
            case 4:
                de4Var.f397308g = aVar3.k(iIntValue);
                return 0;
            case 5:
                de4Var.f397309h = aVar3.k(iIntValue);
                return 0;
            case 6:
                de4Var.f397310i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
