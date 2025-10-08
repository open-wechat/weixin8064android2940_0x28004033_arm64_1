package wq4;

/* loaded from: classes9.dex */
public class lr5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404357d;

    /* renamed from: e, reason: collision with root package name */
    public int f404358e;

    /* renamed from: f, reason: collision with root package name */
    public int f404359f;

    /* renamed from: g, reason: collision with root package name */
    public String f404360g;

    /* renamed from: h, reason: collision with root package name */
    public String f404361h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lr5)) {
            return false;
        }
        lr5 lr5Var = (lr5) fVar;
        return oy0.f.a(this.f404357d, lr5Var.f404357d) && oy0.f.a(Integer.valueOf(this.f404358e), Integer.valueOf(lr5Var.f404358e)) && oy0.f.a(Integer.valueOf(this.f404359f), Integer.valueOf(lr5Var.f404359f)) && oy0.f.a(this.f404360g, lr5Var.f404360g) && oy0.f.a(this.f404361h, lr5Var.f404361h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404357d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f404358e);
            aVar.e(3, this.f404359f);
            String str2 = this.f404360g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404361h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f404357d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f404358e) + gl5.a.e(3, this.f404359f);
            String str5 = this.f404360g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f404361h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        lr5 lr5Var = (lr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lr5Var.f404357d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lr5Var.f404358e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lr5Var.f404359f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            lr5Var.f404360g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        lr5Var.f404361h = aVar3.k(iIntValue);
        return 0;
    }
}
