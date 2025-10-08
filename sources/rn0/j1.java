package rn0;

/* loaded from: classes7.dex */
public class j1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f347341d;

    /* renamed from: e, reason: collision with root package name */
    public String f347342e;

    /* renamed from: f, reason: collision with root package name */
    public String f347343f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) fVar;
        return oy0.f.a(Integer.valueOf(this.f347341d), Integer.valueOf(j1Var.f347341d)) && oy0.f.a(this.f347342e, j1Var.f347342e) && oy0.f.a(this.f347343f, j1Var.f347343f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f347341d);
            String str = this.f347342e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f347343f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f347341d) + 0;
            String str3 = this.f347342e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f347343f;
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
        j1 j1Var = (j1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j1Var.f347341d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j1Var.f347342e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        j1Var.f347343f = aVar3.k(iIntValue);
        return 0;
    }
}
