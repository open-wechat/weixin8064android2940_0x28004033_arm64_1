package wq4;

/* loaded from: classes8.dex */
public class id6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401499d;

    /* renamed from: e, reason: collision with root package name */
    public String f401500e;

    /* renamed from: f, reason: collision with root package name */
    public int f401501f;

    /* renamed from: g, reason: collision with root package name */
    public String f401502g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof id6)) {
            return false;
        }
        id6 id6Var = (id6) fVar;
        return oy0.f.a(this.f401499d, id6Var.f401499d) && oy0.f.a(this.f401500e, id6Var.f401500e) && oy0.f.a(Integer.valueOf(this.f401501f), Integer.valueOf(id6Var.f401501f)) && oy0.f.a(this.f401502g, id6Var.f401502g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401499d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401500e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f401501f);
            String str3 = this.f401502g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f401499d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f401500e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f401501f);
            String str6 = this.f401502g;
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
        id6 id6Var = (id6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            id6Var.f401499d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            id6Var.f401500e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            id6Var.f401501f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        id6Var.f401502g = aVar3.k(iIntValue);
        return 0;
    }
}
