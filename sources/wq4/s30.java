package wq4;

/* loaded from: classes2.dex */
public class s30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409556d;

    /* renamed from: e */
    public String f409557e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f409558f;

    /* renamed from: g */
    public String f409559g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s30)) {
            return false;
        }
        s30 s30Var = (s30) fVar;
        return oy0.f.a(this.f409556d, s30Var.f409556d) && oy0.f.a(this.f409557e, s30Var.f409557e) && oy0.f.a(this.f409558f, s30Var.f409558f) && oy0.f.a(this.f409559g, s30Var.f409559g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409556d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409557e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f409558f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str3 = this.f409559g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409556d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409557e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409558f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            String str6 = this.f409559g;
            return str6 != null ? iJ + gl5.a.j(4, str6) : iJ;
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
        s30 s30Var = (s30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s30Var.f409556d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s30Var.f409557e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s30Var.f409558f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        s30Var.f409559g = aVar3.k(iIntValue);
        return 0;
    }
}
