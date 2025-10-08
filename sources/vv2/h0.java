package vv2;

/* loaded from: classes9.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386450d;

    /* renamed from: e, reason: collision with root package name */
    public String f386451e;

    /* renamed from: f, reason: collision with root package name */
    public int f386452f;

    /* renamed from: g, reason: collision with root package name */
    public String f386453g;

    /* renamed from: h, reason: collision with root package name */
    public int f386454h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(Integer.valueOf(this.f386450d), Integer.valueOf(h0Var.f386450d)) && oy0.f.a(this.f386451e, h0Var.f386451e) && oy0.f.a(Integer.valueOf(this.f386452f), Integer.valueOf(h0Var.f386452f)) && oy0.f.a(this.f386453g, h0Var.f386453g) && oy0.f.a(Integer.valueOf(this.f386454h), Integer.valueOf(h0Var.f386454h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386450d);
            String str = this.f386451e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f386452f);
            String str2 = this.f386453g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f386454h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386450d) + 0;
            String str3 = this.f386451e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f386452f);
            String str4 = this.f386453g;
            if (str4 != null) {
                iE2 += gl5.a.j(4, str4);
            }
            return iE2 + gl5.a.e(5, this.f386454h);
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
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f386450d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h0Var.f386451e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h0Var.f386452f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            h0Var.f386453g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        h0Var.f386454h = aVar3.g(iIntValue);
        return 0;
    }
}
