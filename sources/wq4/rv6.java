package wq4;

/* loaded from: classes8.dex */
public class rv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409354d;

    /* renamed from: e, reason: collision with root package name */
    public String f409355e;

    /* renamed from: f, reason: collision with root package name */
    public String f409356f;

    /* renamed from: g, reason: collision with root package name */
    public String f409357g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409358h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rv6)) {
            return false;
        }
        rv6 rv6Var = (rv6) fVar;
        return oy0.f.a(Integer.valueOf(this.f409354d), Integer.valueOf(rv6Var.f409354d)) && oy0.f.a(this.f409355e, rv6Var.f409355e) && oy0.f.a(this.f409356f, rv6Var.f409356f) && oy0.f.a(this.f409357g, rv6Var.f409357g) && oy0.f.a(this.f409358h, rv6Var.f409358h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409354d);
            String str = this.f409355e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409356f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409357g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f409358h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409354d) + 0;
            String str4 = this.f409355e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f409356f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f409357g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409358h;
            return gVar2 != null ? iE + gl5.a.b(5, gVar2) : iE;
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
        rv6 rv6Var = (rv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rv6Var.f409354d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rv6Var.f409355e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rv6Var.f409356f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            rv6Var.f409357g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        rv6Var.f409358h = aVar3.d(iIntValue);
        return 0;
    }
}
