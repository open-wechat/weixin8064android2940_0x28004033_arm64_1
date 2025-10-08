package rn0;

/* loaded from: classes4.dex */
public class j0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f347336d;

    /* renamed from: e, reason: collision with root package name */
    public int f347337e;

    /* renamed from: f, reason: collision with root package name */
    public int f347338f;

    /* renamed from: g, reason: collision with root package name */
    public String f347339g;

    /* renamed from: h, reason: collision with root package name */
    public long f347340h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) fVar;
        return oy0.f.a(this.f347336d, j0Var.f347336d) && oy0.f.a(Integer.valueOf(this.f347337e), Integer.valueOf(j0Var.f347337e)) && oy0.f.a(Integer.valueOf(this.f347338f), Integer.valueOf(j0Var.f347338f)) && oy0.f.a(this.f347339g, j0Var.f347339g) && oy0.f.a(Long.valueOf(this.f347340h), Long.valueOf(j0Var.f347340h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f347336d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f347337e);
            aVar.e(3, this.f347338f);
            String str2 = this.f347339g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f347340h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f347336d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f347337e) + gl5.a.e(3, this.f347338f);
            String str4 = this.f347339g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.h(5, this.f347340h);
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
        j0 j0Var = (j0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j0Var.f347336d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j0Var.f347337e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j0Var.f347338f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            j0Var.f347339g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        j0Var.f347340h = aVar3.i(iIntValue);
        return 0;
    }
}
