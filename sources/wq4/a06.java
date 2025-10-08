package wq4;

/* loaded from: classes2.dex */
public class a06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394345d;

    /* renamed from: e, reason: collision with root package name */
    public String f394346e;

    /* renamed from: f, reason: collision with root package name */
    public int f394347f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f394348g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f394349h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a06)) {
            return false;
        }
        a06 a06Var = (a06) fVar;
        return oy0.f.a(this.f394345d, a06Var.f394345d) && oy0.f.a(this.f394346e, a06Var.f394346e) && oy0.f.a(Integer.valueOf(this.f394347f), Integer.valueOf(a06Var.f394347f)) && oy0.f.a(Boolean.valueOf(this.f394348g), Boolean.valueOf(a06Var.f394348g)) && oy0.f.a(Boolean.valueOf(this.f394349h), Boolean.valueOf(a06Var.f394349h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394345d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394346e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f394347f);
            aVar.a(4, this.f394348g);
            aVar.a(5, this.f394349h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f394345d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f394346e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f394347f) + gl5.a.a(4, this.f394348g) + gl5.a.a(5, this.f394349h);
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
        a06 a06Var = (a06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a06Var.f394345d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a06Var.f394346e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a06Var.f394347f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a06Var.f394348g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a06Var.f394349h = aVar3.c(iIntValue);
        return 0;
    }
}
