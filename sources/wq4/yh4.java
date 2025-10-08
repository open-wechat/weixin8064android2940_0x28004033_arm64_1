package wq4;

/* loaded from: classes12.dex */
public class yh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415196d;

    /* renamed from: e, reason: collision with root package name */
    public int f415197e;

    /* renamed from: f, reason: collision with root package name */
    public String f415198f;

    /* renamed from: g, reason: collision with root package name */
    public int f415199g;

    /* renamed from: h, reason: collision with root package name */
    public String f415200h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yh4)) {
            return false;
        }
        yh4 yh4Var = (yh4) fVar;
        return oy0.f.a(this.f415196d, yh4Var.f415196d) && oy0.f.a(Integer.valueOf(this.f415197e), Integer.valueOf(yh4Var.f415197e)) && oy0.f.a(this.f415198f, yh4Var.f415198f) && oy0.f.a(Integer.valueOf(this.f415199g), Integer.valueOf(yh4Var.f415199g)) && oy0.f.a(this.f415200h, yh4Var.f415200h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415196d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415197e);
            String str2 = this.f415198f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f415199g);
            String str3 = this.f415200h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415196d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f415197e);
            String str5 = this.f415198f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iE = iJ + gl5.a.e(4, this.f415199g);
            String str6 = this.f415200h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        yh4 yh4Var = (yh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yh4Var.f415196d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yh4Var.f415197e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yh4Var.f415198f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            yh4Var.f415199g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        yh4Var.f415200h = aVar3.k(iIntValue);
        return 0;
    }
}
