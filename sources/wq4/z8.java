package wq4;

/* loaded from: classes7.dex */
public class z8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415816d;

    /* renamed from: e, reason: collision with root package name */
    public String f415817e;

    /* renamed from: f, reason: collision with root package name */
    public int f415818f;

    /* renamed from: g, reason: collision with root package name */
    public int f415819g;

    /* renamed from: h, reason: collision with root package name */
    public long f415820h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z8)) {
            return false;
        }
        z8 z8Var = (z8) fVar;
        return oy0.f.a(this.f415816d, z8Var.f415816d) && oy0.f.a(this.f415817e, z8Var.f415817e) && oy0.f.a(Integer.valueOf(this.f415818f), Integer.valueOf(z8Var.f415818f)) && oy0.f.a(Integer.valueOf(this.f415819g), Integer.valueOf(z8Var.f415819g)) && oy0.f.a(Long.valueOf(this.f415820h), Long.valueOf(z8Var.f415820h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415816d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415817e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415818f);
            aVar.e(4, this.f415819g);
            aVar.h(5, this.f415820h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415816d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415817e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f415818f) + gl5.a.e(4, this.f415819g) + gl5.a.h(5, this.f415820h);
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
        z8 z8Var = (z8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z8Var.f415816d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z8Var.f415817e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z8Var.f415818f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            z8Var.f415819g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        z8Var.f415820h = aVar3.i(iIntValue);
        return 0;
    }
}
