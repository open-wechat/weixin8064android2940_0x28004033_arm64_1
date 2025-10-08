package wq4;

/* loaded from: classes4.dex */
public class s35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409570d;

    /* renamed from: e, reason: collision with root package name */
    public String f409571e;

    /* renamed from: f, reason: collision with root package name */
    public int f409572f;

    /* renamed from: g, reason: collision with root package name */
    public int f409573g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s35)) {
            return false;
        }
        s35 s35Var = (s35) fVar;
        return oy0.f.a(this.f409570d, s35Var.f409570d) && oy0.f.a(this.f409571e, s35Var.f409571e) && oy0.f.a(Integer.valueOf(this.f409572f), Integer.valueOf(s35Var.f409572f)) && oy0.f.a(Integer.valueOf(this.f409573g), Integer.valueOf(s35Var.f409573g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409570d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409571e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409572f);
            aVar.e(4, this.f409573g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409570d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f409571e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f409572f) + gl5.a.e(4, this.f409573g);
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
        s35 s35Var = (s35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s35Var.f409570d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s35Var.f409571e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s35Var.f409572f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        s35Var.f409573g = aVar3.g(iIntValue);
        return 0;
    }
}
