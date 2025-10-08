package wq4;

/* loaded from: classes10.dex */
public class u44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f411314d;

    /* renamed from: e, reason: collision with root package name */
    public float f411315e;

    /* renamed from: f, reason: collision with root package name */
    public float f411316f;

    /* renamed from: g, reason: collision with root package name */
    public String f411317g;

    /* renamed from: h, reason: collision with root package name */
    public String f411318h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u44)) {
            return false;
        }
        u44 u44Var = (u44) fVar;
        return oy0.f.a(Float.valueOf(this.f411314d), Float.valueOf(u44Var.f411314d)) && oy0.f.a(Float.valueOf(this.f411315e), Float.valueOf(u44Var.f411315e)) && oy0.f.a(Float.valueOf(this.f411316f), Float.valueOf(u44Var.f411316f)) && oy0.f.a(this.f411317g, u44Var.f411317g) && oy0.f.a(this.f411318h, u44Var.f411318h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f411314d);
            aVar.d(2, this.f411315e);
            aVar.d(3, this.f411316f);
            String str = this.f411317g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f411318h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f411314d) + 0 + gl5.a.d(2, this.f411315e) + gl5.a.d(3, this.f411316f);
            String str3 = this.f411317g;
            if (str3 != null) {
                iD += gl5.a.j(4, str3);
            }
            String str4 = this.f411318h;
            return str4 != null ? iD + gl5.a.j(5, str4) : iD;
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
        u44 u44Var = (u44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u44Var.f411314d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            u44Var.f411315e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            u44Var.f411316f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            u44Var.f411317g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        u44Var.f411318h = aVar3.k(iIntValue);
        return 0;
    }
}
