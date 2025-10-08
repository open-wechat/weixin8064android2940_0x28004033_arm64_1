package wq4;

/* loaded from: classes7.dex */
public class of4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406529d;

    /* renamed from: e, reason: collision with root package name */
    public String f406530e;

    /* renamed from: f, reason: collision with root package name */
    public String f406531f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406532g;

    /* renamed from: h, reason: collision with root package name */
    public String f406533h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof of4)) {
            return false;
        }
        of4 of4Var = (of4) fVar;
        return oy0.f.a(this.f406529d, of4Var.f406529d) && oy0.f.a(this.f406530e, of4Var.f406530e) && oy0.f.a(this.f406531f, of4Var.f406531f) && oy0.f.a(Boolean.valueOf(this.f406532g), Boolean.valueOf(of4Var.f406532g)) && oy0.f.a(this.f406533h, of4Var.f406533h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406529d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406530e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406531f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f406532g);
            String str4 = this.f406533h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f406529d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f406530e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f406531f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iA = iJ + gl5.a.a(4, this.f406532g);
            String str8 = this.f406533h;
            return str8 != null ? iA + gl5.a.j(5, str8) : iA;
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
        of4 of4Var = (of4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            of4Var.f406529d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            of4Var.f406530e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            of4Var.f406531f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            of4Var.f406532g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        of4Var.f406533h = aVar3.k(iIntValue);
        return 0;
    }
}
