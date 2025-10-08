package wq4;

/* loaded from: classes8.dex */
public class r7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f408802d;

    /* renamed from: e */
    public String f408803e;

    /* renamed from: f */
    public boolean f408804f;

    /* renamed from: g */
    public boolean f408805g;

    /* renamed from: h */
    public boolean f408806h;

    /* renamed from: i */
    public int f408807i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r7)) {
            return false;
        }
        r7 r7Var = (r7) fVar;
        return oy0.f.a(Integer.valueOf(this.f408802d), Integer.valueOf(r7Var.f408802d)) && oy0.f.a(this.f408803e, r7Var.f408803e) && oy0.f.a(Boolean.valueOf(this.f408804f), Boolean.valueOf(r7Var.f408804f)) && oy0.f.a(Boolean.valueOf(this.f408805g), Boolean.valueOf(r7Var.f408805g)) && oy0.f.a(Boolean.valueOf(this.f408806h), Boolean.valueOf(r7Var.f408806h)) && oy0.f.a(Integer.valueOf(this.f408807i), Integer.valueOf(r7Var.f408807i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408802d);
            String str = this.f408803e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f408804f);
            aVar.a(4, this.f408805g);
            aVar.a(5, this.f408806h);
            aVar.e(6, this.f408807i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408802d) + 0;
            String str2 = this.f408803e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.a(3, this.f408804f) + gl5.a.a(4, this.f408805g) + gl5.a.a(5, this.f408806h) + gl5.a.e(6, this.f408807i);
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
        r7 r7Var = (r7) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r7Var.f408802d = aVar3.g(iIntValue);
                return 0;
            case 2:
                r7Var.f408803e = aVar3.k(iIntValue);
                return 0;
            case 3:
                r7Var.f408804f = aVar3.c(iIntValue);
                return 0;
            case 4:
                r7Var.f408805g = aVar3.c(iIntValue);
                return 0;
            case 5:
                r7Var.f408806h = aVar3.c(iIntValue);
                return 0;
            case 6:
                r7Var.f408807i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
