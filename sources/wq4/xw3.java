package wq4;

/* loaded from: classes2.dex */
public class xw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414693d;

    /* renamed from: e, reason: collision with root package name */
    public String f414694e;

    /* renamed from: f, reason: collision with root package name */
    public long f414695f;

    /* renamed from: g, reason: collision with root package name */
    public String f414696g;

    /* renamed from: h, reason: collision with root package name */
    public int f414697h;

    /* renamed from: i, reason: collision with root package name */
    public String f414698i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xw3)) {
            return false;
        }
        xw3 xw3Var = (xw3) fVar;
        return oy0.f.a(Integer.valueOf(this.f414693d), Integer.valueOf(xw3Var.f414693d)) && oy0.f.a(this.f414694e, xw3Var.f414694e) && oy0.f.a(Long.valueOf(this.f414695f), Long.valueOf(xw3Var.f414695f)) && oy0.f.a(this.f414696g, xw3Var.f414696g) && oy0.f.a(Integer.valueOf(this.f414697h), Integer.valueOf(xw3Var.f414697h)) && oy0.f.a(this.f414698i, xw3Var.f414698i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414693d);
            String str = this.f414694e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414695f);
            String str2 = this.f414696g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f414697h);
            String str3 = this.f414698i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414693d) + 0;
            String str4 = this.f414694e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iH = iE + gl5.a.h(3, this.f414695f);
            String str5 = this.f414696g;
            if (str5 != null) {
                iH += gl5.a.j(4, str5);
            }
            int iE2 = iH + gl5.a.e(5, this.f414697h);
            String str6 = this.f414698i;
            return str6 != null ? iE2 + gl5.a.j(6, str6) : iE2;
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
        xw3 xw3Var = (xw3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xw3Var.f414693d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xw3Var.f414694e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xw3Var.f414695f = aVar3.i(iIntValue);
                return 0;
            case 4:
                xw3Var.f414696g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xw3Var.f414697h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xw3Var.f414698i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
