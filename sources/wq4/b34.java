package wq4;

/* loaded from: classes3.dex */
public class b34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395272d;

    /* renamed from: e, reason: collision with root package name */
    public String f395273e;

    /* renamed from: f, reason: collision with root package name */
    public String f395274f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395275g;

    /* renamed from: h, reason: collision with root package name */
    public String f395276h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b34)) {
            return false;
        }
        b34 b34Var = (b34) fVar;
        return oy0.f.a(this.f395272d, b34Var.f395272d) && oy0.f.a(this.f395273e, b34Var.f395273e) && oy0.f.a(this.f395274f, b34Var.f395274f) && oy0.f.a(this.f395275g, b34Var.f395275g) && oy0.f.a(this.f395276h, b34Var.f395276h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395272d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395273e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395274f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f395275g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str4 = this.f395276h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f395272d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f395273e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f395274f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395275g;
            if (gVar2 != null) {
                iJ += gl5.a.b(4, gVar2);
            }
            String str8 = this.f395276h;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        b34 b34Var = (b34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b34Var.f395272d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b34Var.f395273e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b34Var.f395274f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            b34Var.f395275g = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        b34Var.f395276h = aVar3.k(iIntValue);
        return 0;
    }
}
