package wq4;

/* loaded from: classes2.dex */
public class f25 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398725d;

    /* renamed from: e, reason: collision with root package name */
    public String f398726e;

    /* renamed from: f, reason: collision with root package name */
    public int f398727f;

    /* renamed from: g, reason: collision with root package name */
    public String f398728g;

    /* renamed from: h, reason: collision with root package name */
    public String f398729h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f25)) {
            return false;
        }
        f25 f25Var = (f25) fVar;
        return oy0.f.a(Integer.valueOf(this.f398725d), Integer.valueOf(f25Var.f398725d)) && oy0.f.a(this.f398726e, f25Var.f398726e) && oy0.f.a(Integer.valueOf(this.f398727f), Integer.valueOf(f25Var.f398727f)) && oy0.f.a(this.f398728g, f25Var.f398728g) && oy0.f.a(this.f398729h, f25Var.f398729h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398725d);
            String str = this.f398726e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398727f);
            String str2 = this.f398728g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398729h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398725d) + 0;
            String str4 = this.f398726e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iE2 = iE + gl5.a.e(3, this.f398727f);
            String str5 = this.f398728g;
            if (str5 != null) {
                iE2 += gl5.a.j(4, str5);
            }
            String str6 = this.f398729h;
            return str6 != null ? iE2 + gl5.a.j(5, str6) : iE2;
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
        f25 f25Var = (f25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f25Var.f398725d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f25Var.f398726e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            f25Var.f398727f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            f25Var.f398728g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        f25Var.f398729h = aVar3.k(iIntValue);
        return 0;
    }
}
