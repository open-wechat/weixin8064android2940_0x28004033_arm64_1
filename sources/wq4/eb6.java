package wq4;

/* loaded from: classes2.dex */
public class eb6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398093d;

    /* renamed from: e, reason: collision with root package name */
    public String f398094e;

    /* renamed from: f, reason: collision with root package name */
    public int f398095f;

    /* renamed from: g, reason: collision with root package name */
    public int f398096g;

    /* renamed from: h, reason: collision with root package name */
    public float f398097h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eb6)) {
            return false;
        }
        eb6 eb6Var = (eb6) fVar;
        return oy0.f.a(this.f398093d, eb6Var.f398093d) && oy0.f.a(this.f398094e, eb6Var.f398094e) && oy0.f.a(Integer.valueOf(this.f398095f), Integer.valueOf(eb6Var.f398095f)) && oy0.f.a(Integer.valueOf(this.f398096g), Integer.valueOf(eb6Var.f398096g)) && oy0.f.a(Float.valueOf(this.f398097h), Float.valueOf(eb6Var.f398097h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398093d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398094e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398095f);
            aVar.e(4, this.f398096g);
            aVar.d(5, this.f398097h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398093d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f398094e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f398095f) + gl5.a.e(4, this.f398096g) + gl5.a.d(5, this.f398097h);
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
        eb6 eb6Var = (eb6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eb6Var.f398093d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eb6Var.f398094e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eb6Var.f398095f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eb6Var.f398096g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        eb6Var.f398097h = aVar3.f(iIntValue);
        return 0;
    }
}
