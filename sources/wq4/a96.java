package wq4;

/* loaded from: classes4.dex */
public class a96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394557d;

    /* renamed from: e, reason: collision with root package name */
    public String f394558e;

    /* renamed from: f, reason: collision with root package name */
    public String f394559f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a96)) {
            return false;
        }
        a96 a96Var = (a96) fVar;
        return oy0.f.a(Integer.valueOf(this.f394557d), Integer.valueOf(a96Var.f394557d)) && oy0.f.a(this.f394558e, a96Var.f394558e) && oy0.f.a(this.f394559f, a96Var.f394559f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394557d);
            String str = this.f394558e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394559f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394557d) + 0;
            String str3 = this.f394558e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f394559f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
        a96 a96Var = (a96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a96Var.f394557d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a96Var.f394558e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        a96Var.f394559f = aVar3.k(iIntValue);
        return 0;
    }
}
