package wq4;

/* loaded from: classes11.dex */
public class rg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409041d;

    /* renamed from: e, reason: collision with root package name */
    public String f409042e;

    /* renamed from: f, reason: collision with root package name */
    public String f409043f;

    /* renamed from: g, reason: collision with root package name */
    public String f409044g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rg0)) {
            return false;
        }
        rg0 rg0Var = (rg0) fVar;
        return oy0.f.a(Integer.valueOf(this.f409041d), Integer.valueOf(rg0Var.f409041d)) && oy0.f.a(this.f409042e, rg0Var.f409042e) && oy0.f.a(this.f409043f, rg0Var.f409043f) && oy0.f.a(this.f409044g, rg0Var.f409044g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409041d);
            String str = this.f409042e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409043f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409044g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409041d) + 0;
            String str4 = this.f409042e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f409043f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f409044g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        rg0 rg0Var = (rg0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rg0Var.f409041d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rg0Var.f409042e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rg0Var.f409043f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        rg0Var.f409044g = aVar3.k(iIntValue);
        return 0;
    }
}
