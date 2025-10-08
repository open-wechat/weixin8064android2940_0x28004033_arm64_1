package wq4;

/* loaded from: classes2.dex */
public class c54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396166d;

    /* renamed from: e */
    public String f396167e;

    /* renamed from: f */
    public String f396168f;

    /* renamed from: g */
    public String f396169g;

    /* renamed from: h */
    public long f396170h;

    /* renamed from: i */
    public int f396171i;

    /* renamed from: m */
    public String f396172m;

    /* renamed from: n */
    public boolean f396173n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c54)) {
            return false;
        }
        c54 c54Var = (c54) fVar;
        return oy0.f.a(this.f396166d, c54Var.f396166d) && oy0.f.a(this.f396167e, c54Var.f396167e) && oy0.f.a(this.f396168f, c54Var.f396168f) && oy0.f.a(this.f396169g, c54Var.f396169g) && oy0.f.a(Long.valueOf(this.f396170h), Long.valueOf(c54Var.f396170h)) && oy0.f.a(Integer.valueOf(this.f396171i), Integer.valueOf(c54Var.f396171i)) && oy0.f.a(this.f396172m, c54Var.f396172m) && oy0.f.a(Boolean.valueOf(this.f396173n), Boolean.valueOf(c54Var.f396173n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396166d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396167e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396168f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396169g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f396170h);
            aVar.e(6, this.f396171i);
            String str5 = this.f396172m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.a(8, this.f396173n);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f396166d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f396167e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f396168f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f396169g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iH = iJ + gl5.a.h(5, this.f396170h) + gl5.a.e(6, this.f396171i);
            String str10 = this.f396172m;
            if (str10 != null) {
                iH += gl5.a.j(7, str10);
            }
            return iH + gl5.a.a(8, this.f396173n);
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
        c54 c54Var = (c54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c54Var.f396166d = aVar3.k(iIntValue);
                return 0;
            case 2:
                c54Var.f396167e = aVar3.k(iIntValue);
                return 0;
            case 3:
                c54Var.f396168f = aVar3.k(iIntValue);
                return 0;
            case 4:
                c54Var.f396169g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c54Var.f396170h = aVar3.i(iIntValue);
                return 0;
            case 6:
                c54Var.f396171i = aVar3.g(iIntValue);
                return 0;
            case 7:
                c54Var.f396172m = aVar3.k(iIntValue);
                return 0;
            case 8:
                c54Var.f396173n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
