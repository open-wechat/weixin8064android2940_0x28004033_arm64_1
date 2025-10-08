package wq4;

/* loaded from: classes2.dex */
public class ex4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398586d;

    /* renamed from: e, reason: collision with root package name */
    public String f398587e;

    /* renamed from: f, reason: collision with root package name */
    public float f398588f;

    /* renamed from: g, reason: collision with root package name */
    public float f398589g;

    /* renamed from: h, reason: collision with root package name */
    public String f398590h;

    /* renamed from: i, reason: collision with root package name */
    public String f398591i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex4)) {
            return false;
        }
        ex4 ex4Var = (ex4) fVar;
        return oy0.f.a(this.f398586d, ex4Var.f398586d) && oy0.f.a(this.f398587e, ex4Var.f398587e) && oy0.f.a(Float.valueOf(this.f398588f), Float.valueOf(ex4Var.f398588f)) && oy0.f.a(Float.valueOf(this.f398589g), Float.valueOf(ex4Var.f398589g)) && oy0.f.a(this.f398590h, ex4Var.f398590h) && oy0.f.a(this.f398591i, ex4Var.f398591i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398586d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398587e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.d(3, this.f398588f);
            aVar.d(4, this.f398589g);
            String str3 = this.f398590h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f398591i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398586d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398587e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iD = iJ + gl5.a.d(3, this.f398588f) + gl5.a.d(4, this.f398589g);
            String str7 = this.f398590h;
            if (str7 != null) {
                iD += gl5.a.j(5, str7);
            }
            String str8 = this.f398591i;
            return str8 != null ? iD + gl5.a.j(6, str8) : iD;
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
        ex4 ex4Var = (ex4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ex4Var.f398586d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ex4Var.f398587e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ex4Var.f398588f = aVar3.f(iIntValue);
                return 0;
            case 4:
                ex4Var.f398589g = aVar3.f(iIntValue);
                return 0;
            case 5:
                ex4Var.f398590h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ex4Var.f398591i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
