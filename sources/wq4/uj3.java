package wq4;

/* loaded from: classes2.dex */
public class uj3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411664d;

    /* renamed from: e, reason: collision with root package name */
    public String f411665e;

    /* renamed from: f, reason: collision with root package name */
    public String f411666f;

    /* renamed from: g, reason: collision with root package name */
    public String f411667g;

    /* renamed from: h, reason: collision with root package name */
    public String f411668h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uj3)) {
            return false;
        }
        uj3 uj3Var = (uj3) fVar;
        return oy0.f.a(this.f411664d, uj3Var.f411664d) && oy0.f.a(this.f411665e, uj3Var.f411665e) && oy0.f.a(this.f411666f, uj3Var.f411666f) && oy0.f.a(this.f411667g, uj3Var.f411667g) && oy0.f.a(this.f411668h, uj3Var.f411668h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411664d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411665e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411666f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411667g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f411668h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f411664d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f411665e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f411666f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f411667g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f411668h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        uj3 uj3Var = (uj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uj3Var.f411664d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uj3Var.f411665e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uj3Var.f411666f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            uj3Var.f411667g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        uj3Var.f411668h = aVar3.k(iIntValue);
        return 0;
    }
}
